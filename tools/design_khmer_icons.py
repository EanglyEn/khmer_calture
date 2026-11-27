"""Designs a small Khmer-themed icon set on a 24x24 grid.

Each icon is a list of (polygon, op) where op is '+' (fill) or '-' (cut a hole in the '+' shape
just before it). Every '+' shape becomes its own path, so overlapping shapes simply merge.
Outputs: a preview PNG (large + actual size, light & dark) and Kotlin ImageVector source.
Usage (from the project root):
    python3 tools/design_khmer_icons.py <preview_dir> app/src/main/java/com/eangly/khmer_calture/ui/icons/KhmerIcons.kt
"""
import math, os, sys
from PIL import Image, ImageDraw

OUT = sys.argv[1]
KT = sys.argv[2] if len(sys.argv) > 2 else None


# ---------- shape helpers (24x24 grid) ----------
def rect(x0, y0, x1, y1):
    return [(x0, y0), (x1, y0), (x1, y1), (x0, y1)]


def rrect(x0, y0, x1, y1, r, n=5):
    pts = []
    for cx, cy, a0 in ((x1 - r, y0 + r, -90), (x1 - r, y1 - r, 0), (x0 + r, y1 - r, 90), (x0 + r, y0 + r, 180)):
        for i in range(n + 1):
            a = math.radians(a0 + 90 * i / n)
            pts.append((cx + r * math.cos(a), cy + r * math.sin(a)))
    return pts


def circle(cx, cy, r, n=28):
    return [(cx + r * math.cos(2 * math.pi * i / n), cy + r * math.sin(2 * math.pi * i / n)) for i in range(n)]


def ellipse_arc(cx, cy, rx, ry, a0, a1, n=16):
    return [(cx + rx * math.cos(math.radians(a0 + (a1 - a0) * i / n)),
             cy + ry * math.sin(math.radians(a0 + (a1 - a0) * i / n))) for i in range(n + 1)]


def prang(cx, yb, yt, w, tiers=3, base=0.18):
    """Lotus-bud temple tower: straight base, tiered body, thin finial."""
    h = yb - yt
    body_b, body_t = yb - h * base, yt + h * 0.16
    left = [(cx - w / 2 * 0.9, yb), (cx - w / 2 * 0.9, body_b)]
    n = 36
    for i in range(n + 1):
        t = i / n
        y = body_b - (body_b - body_t) * t
        env = (1 - t) ** 0.6
        f = (t * tiers) % 1.0
        notch = 0.82 + 0.18 * math.sin(math.pi * f)
        left.append((cx - max(w / 2 * env * notch, 0.35), y))
    left.append((cx - 0.3, yt))
    right = [(2 * cx - x, y) for x, y in reversed(left)]
    return left + right


def petal(cx, cy, length, width, angle_deg, n=14):
    """Pointed lens shape from (cx,cy) outward at angle."""
    a = math.radians(angle_deg)
    ux, uy = math.sin(a), -math.cos(a)          # along petal
    vx, vy = math.cos(a), math.sin(a)           # across petal
    pts = []
    for side in (1, -1):
        rng = range(n + 1) if side == 1 else range(n, -1, -1)
        for i in rng:
            t = i / n
            w = width / 2 * math.sin(math.pi * t) ** 0.85
            pts.append((cx + ux * length * t + vx * w * side, cy + uy * length * t + vy * w * side))
    return pts


def rotated_rect(cx, cy, length, thick, angle_deg):
    a = math.radians(angle_deg)
    ux, uy = math.cos(a), math.sin(a)
    vx, vy = -uy, ux
    hl, ht = length / 2, thick / 2
    return [(cx - ux * hl - vx * ht, cy - uy * hl - vy * ht), (cx + ux * hl - vx * ht, cy + uy * hl - vy * ht),
            (cx + ux * hl + vx * ht, cy + uy * hl + vy * ht), (cx - ux * hl + vx * ht, cy - uy * hl + vy * ht)]


# ---------- icons ----------
ICONS = {}

# Home tab: Angkor Wat's five-tower silhouette on a terrace (echoes the app logo).
ICONS["Angkor"] = [
    (prang(12, 17.0, 1.8, 7.6, tiers=3), "+"),
    (prang(6.6, 16.8, 6.4, 5.2, tiers=2), "+"),
    (prang(17.4, 16.8, 6.4, 5.2, tiers=2), "+"),
    (prang(2.7, 17.2, 9.6, 3.6, tiers=2), "+"),
    (prang(21.3, 17.2, 9.6, 3.6, tiers=2), "+"),
    (rrect(1.5, 16.6, 22.5, 19.2, 0.6), "+"),
    (rrect(3.5, 19.9, 20.5, 21.6, 0.6), "+"),
]

# Architecture: a single prang over a gateway with an arched door.
door = [(10.3, 21.0), (10.3, 17.4)] + ellipse_arc(12, 17.4, 1.7, 1.9, 180, 360, 10) + [(13.7, 21.0)]
ICONS["Prang"] = [
    (prang(12, 14.5, 1.5, 9.0, tiers=3), "+"),
    (rrect(2.5, 20.2, 21.5, 22.5, 0.7), "+"),
    (rrect(4.5, 13.8, 19.5, 21.0, 0.8), "+"),
    (door, "-"),
]

# Dance: an Apsara dancer - pointed crown, one arm raised with the hand bent back, knee lifted.
def limb(p0, p1, thick):
    (x0, y0), (x1, y1) = p0, p1
    length = math.hypot(x1 - x0, y1 - y0)
    ang = math.degrees(math.atan2(y1 - y0, x1 - x0))
    return rotated_rect((x0 + x1) / 2, (y0 + y1) / 2, length, thick, ang)


def flame(cx, yb, yt, w):
    pts = [(cx - w / 2, yb)]
    n = 18
    for i in range(1, n + 1):
        t = i / n
        y = yb - (yb - yt) * t
        notch = 0.85 + 0.15 * math.sin(math.pi * ((t * 3) % 1))
        pts.append((cx - w / 2 * (1 - t) ** 0.75 * notch, y))
    right = [(2 * cx - x, y) for x, y in reversed(pts)]
    return pts + right


shoulder_l, elbow_l, wrist_l = (10.2, 9.3), (6.6, 8.6), (5.4, 5.0)
shoulder_r, elbow_r, wrist_r = (13.4, 9.3), (16.8, 11.0), (20.0, 9.4)
hip_r, knee_r, ankle_r = (13.4, 16.2), (17.0, 17.4), (15.8, 21.8)
dancer = [
    (circle(11.8, 6.4, 2.1), "+"),                                  # head
    (flame(11.8, 5.0, 0.4, 2.8), "+"),                              # mokot crown
    ([(10.0, 8.6), (13.6, 8.6), (14.0, 13.2), (9.8, 13.2)], "+"),   # torso
    ([(9.4, 12.6), (14.4, 12.6), (15.4, 17.0), (8.8, 17.6)], "+"),  # sampot skirt
    (limb((10.6, 16.8), (10.0, 22.2), 1.9), "+"),                   # standing leg
    (limb(hip_r, knee_r, 1.9), "+"), (limb(knee_r, ankle_r, 1.7), "+"),
    (circle(*knee_r, 0.95, 14), "+"),
    (limb(shoulder_l, elbow_l, 1.5), "+"), (limb(elbow_l, wrist_l, 1.3), "+"),
    (circle(*elbow_l, 0.75, 12), "+"),
    (petal(wrist_l[0], wrist_l[1] + 0.4, 2.8, 1.6, -40), "+"),       # hand bent back
    (limb(shoulder_r, elbow_r, 1.5), "+"), (limb(elbow_r, wrist_r, 1.3), "+"),
    (circle(*elbow_r, 0.75, 12), "+"),
    (petal(wrist_r[0] - 0.3, wrist_r[1] + 0.3, 2.8, 1.6, 40), "+"),
    (limb((9.6, 21.8), (12.4, 22.0), 1.3), "+"),                     # feet
    (limb((15.0, 21.9), (17.6, 21.6), 1.3), "+"),
]
ICONS["Apsara"] = dancer

# Fine arts & crafts: clay water jar (kaam) with a carved band.
jar = []
jar += [(9.2, 2.6), (14.8, 2.6), (14.8, 3.8), (13.6, 4.6), (13.6, 6.2)]
jar += ellipse_arc(12, 13.2, 7.6, 7.2, -78, 78, 18)
jar += [(14.6, 20.4), (15.6, 22.0), (8.4, 22.0), (9.4, 20.4)]
jar += ellipse_arc(12, 13.2, 7.6, 7.2, 102, 258, 18)
jar += [(10.4, 6.2), (10.4, 4.6), (9.2, 3.8)]
ICONS["ClayJar"] = [
    (jar, "+"),
    (rect(4.8, 11.4, 19.2, 12.6), "-"),
    (rect(5.2, 14.4, 18.8, 15.2), "-"),
]

# Clothing: a folded krama, the checkered Khmer scarf, with fringe.
krama = [(rrect(3.0, 3.0, 21.0, 18.0, 1.4), "+")]
for i in range(3):
    for j in range(3):
        if (i + j) % 2 == 0:
            x0, y0 = 4.6 + i * 5.0, 4.6 + j * 4.3
            krama.append((rect(x0, y0, x0 + 4.0, y0 + 3.4), "-"))
for k in range(6):
    x = 4.4 + k * 3.04
    krama.append((rrect(x, 18.6, x + 1.2, 22.0, 0.5), "+"))
ICONS["Krama"] = krama

# Festivals: lotus flower, the offering at every Khmer ceremony.
ICONS["Lotus"] = [
    (petal(12, 17.6, 15.0, 5.6, 0), "+"),
    (petal(11.0, 18.4, 12.0, 5.0, -38), "+"),
    (petal(13.0, 18.4, 12.0, 5.0, 38), "+"),
    (petal(10.4, 19.2, 9.0, 4.0, -72), "+"),
    (petal(13.6, 19.2, 9.0, 4.0, 72), "+"),
    ([(7.4, 16.2), (16.6, 16.2)] + ellipse_arc(12, 16.2, 4.6, 3.6, 0, 180, 14), "+"),
    (rrect(5.0, 19.0, 19.0, 21.6, 1.0), "+"),
]

# Cuisine: rice bowl with chopsticks.
bowl = [(2.5, 11.0), (21.5, 11.0)] + ellipse_arc(12, 11.0, 9.5, 8.2, 0, 180, 20)
ICONS["RiceBowl"] = [
    (rotated_rect(15.4, 6.0, 12.5, 1.3, -32), "+"),
    (rotated_rect(17.2, 7.6, 12.5, 1.3, -18), "+"),
    (ellipse_arc(12, 11.0, 7.5, 3.6, 180, 360, 16), "+"),   # rice mound
    (bowl, "+"),
    (rrect(8.0, 18.4, 16.0, 21.6, 0.8), "+"),
]

# Instruments: roneat ek, the boat-shaped Khmer xylophone.
hull = [(1.2, 8.8)]
for i in range(25):
    t = i / 24
    x = 1.2 + 21.6 * t
    y = 8.8 + 6.6 * math.sin(math.pi * t) ** 0.9
    hull.append((x, y))
hull.append((22.8, 8.8))
for i in range(24, -1, -1):
    t = i / 24
    x = 3.2 + 17.6 * t
    y = 10.2 + 3.0 * math.sin(math.pi * t) ** 0.9
    hull.append((x, y))
roneat = [(hull, "+")]
for k in range(7):
    x = 3.6 + k * 2.55
    roneat.append((rrect(x, 4.2 + abs(k - 3) * 0.55, x + 1.6, 8.0, 0.5), "+"))
roneat.append(([(10.2, 15.2), (13.8, 15.2), (15.4, 21.0), (8.6, 21.0)], "+"))   # pedestal
roneat.append((rrect(6.5, 20.4, 17.5, 22.2, 0.6), "+"))
ICONS["Roneat"] = roneat

# ---------- rendering ----------
def groups(shapes):
    """[(fill_poly, [hole_polys])] - holes belong to the fill shape just before them."""
    out = []
    for poly, op in shapes:
        if op == "+":
            out.append((poly, []))
        else:
            out[-1][1].append(poly)
    return out


def render(shapes, px, fg, bg):
    ss = 8
    big = px * ss
    s = big / 24.0
    img = Image.new("L", (big, big), 0)
    for fill, holes in groups(shapes):
        g = Image.new("L", (big, big), 0)
        gd = ImageDraw.Draw(g)
        gd.polygon([(x * s, y * s) for x, y in fill], fill=255)
        for h in holes:
            gd.polygon([(x * s, y * s) for x, y in h], fill=0)
        img = Image.composite(g, img, g)
    img = img.resize((px, px), Image.LANCZOS)
    out = Image.new("RGB", (px, px), bg)
    out.paste(Image.new("RGB", (px, px), fg), (0, 0), img)
    return out


os.makedirs(OUT, exist_ok=True)
names = list(ICONS)
cell = 150
sheet = Image.new("RGB", (cell * len(names), 330), (255, 248, 243))
d = ImageDraw.Draw(sheet)
for i, n in enumerate(names):
    sheet.paste(render(ICONS[n], 110, (128, 93, 0), (255, 248, 243)), (i * cell + 20, 10))
    sheet.paste(render(ICONS[n], 110, (243, 193, 72), (25, 18, 12)), (i * cell + 20, 130))
    for j, sz in enumerate((24, 36)):
        sheet.paste(render(ICONS[n], sz, (33, 26, 19), (255, 248, 243)), (i * cell + 20 + j * 50, 255))
    d.text((i * cell + 20, 305), n, fill=(60, 50, 40))
sheet.save(os.path.join(OUT, "icons_preview.png"))


# ---------- Kotlin output ----------
def path_d(poly):
    return "M" + " L".join(f"{x:.2f},{y:.2f}" for x, y in poly) + " Z"


if KT:
    lines = []
    for n in names:
        # One path per filled shape; a shape with holes is drawn even-odd so the holes cut through.
        lines.append((n, [(" ".join([path_d(f)] + [path_d(h) for h in hs]), bool(hs)) for f, hs in groups(ICONS[n])]))
    with open(KT, "w") as f:
        f.write(
            "package com.eangly.khmer_calture.ui.icons\n\n"
            "import androidx.compose.ui.graphics.Color\n"
            "import androidx.compose.ui.graphics.PathFillType\n"
            "import androidx.compose.ui.graphics.SolidColor\n"
            "import androidx.compose.ui.graphics.vector.ImageVector\n"
            "import androidx.compose.ui.graphics.vector.addPathNodes\n"
            "import androidx.compose.ui.unit.dp\n\n"
            "/**\n"
            " * Khmer-themed icons drawn for this app (24×24 grid, single colour so `Icon` can tint them).\n"
            " * Generated by tools/design_khmer_icons.py; edit the shapes there and regenerate.\n"
            " */\n"
            "object KhmerIcons {\n"
        )
        for n, paths in lines:
            args = ",\n".join(
                f"        Shape(\"{d}\", evenOdd = {'true' if holes else 'false'})" for d, holes in paths
            )
            f.write(f"    val {n}: ImageVector by lazy {{\n        icon(\n            \"{n}\",\n    {args.replace(chr(10), chr(10) + '    ')},\n        )\n    }}\n\n")
        f.write(
            "    /** One filled shape; [evenOdd] lets holes inside it cut through. */\n"
            "    private class Shape(val pathData: String, val evenOdd: Boolean)\n\n"
            "    private fun icon(name: String, vararg shapes: Shape): ImageVector {\n"
            "        val builder = ImageVector.Builder(\n"
            "            name = \"KhmerIcons.$name\",\n"
            "            defaultWidth = 24.dp,\n"
            "            defaultHeight = 24.dp,\n"
            "            viewportWidth = 24f,\n"
            "            viewportHeight = 24f,\n"
            "        )\n"
            "        shapes.forEach { shape ->\n"
            "            builder.addPath(\n"
            "                pathData = addPathNodes(shape.pathData),\n"
            "                pathFillType = if (shape.evenOdd) PathFillType.EvenOdd else PathFillType.NonZero,\n"
            "                fill = SolidColor(Color.Black),\n"
            "            )\n"
            "        }\n"
            "        return builder.build()\n"
            "    }\n"
            "}\n"
        )
print("ok", names)
