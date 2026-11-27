"""Generates the Khmer Culture launcher icon (Angkor Wat silhouette) as Android vector
drawables plus legacy WebP mipmaps, all from one set of shapes in a 108x108 viewport.

Usage (from the project root):
    python3 tools/generate_launcher_icon.py app/src/main/res <preview_dir>
"""
import math
import os
import sys

from PIL import Image, ImageDraw

RES = sys.argv[1]
PREVIEW = sys.argv[2]

# Palette (from the app theme: Khmer gold, silk red, temple bronze)
BG_TOP = "#9E2A2B"
BG_BOTTOM = "#4A0B10"
SUN = "#F3C148"
SUN_ALPHA = 0.28
TOWER = "#F6C453"
GALLERY = "#E0A43A"
DETAIL = "#7A1A1E"  # tier lines / doorways, same family as the background
REFLECT_ALPHA = 0.55


def tower(cx, yb, yt, w, tiers=4):
    """Lotus-bud prang: straight base, tiered bulging body, thin finial."""
    h = yb - yt
    finial = h * 0.14
    base_h = h * 0.14
    body_b, body_t = yb - base_h, yt + finial
    left = [(cx - w / 2 * 0.86, yb), (cx - w / 2 * 0.86, body_b)]
    n = 60
    for i in range(n + 1):
        t = i / n
        y = body_b - (body_b - body_t) * t
        envelope = (1 - t) ** 0.62
        f = (t * tiers) % 1.0
        notch = 0.86 + 0.14 * math.sin(math.pi * f)
        hw = max(w / 2 * envelope * notch, 0.55)
        left.append((cx - hw, y))
    left.append((cx - 0.35, yt))
    right = [(2 * cx - x, y) for x, y in reversed(left)]
    return left + right


def tier_lines(cx, yb, yt, w, tiers=4):
    """Thin horizontal marks at each notch, for the colour icon only."""
    h = yb - yt
    body_b, body_t = yb - h * 0.14, yt + h * 0.14
    rects = []
    for k in range(1, tiers):
        t = k / tiers
        y = body_b - (body_b - body_t) * t
        hw = w / 2 * (1 - t) ** 0.62 * 0.86
        rects.append(rect(cx - hw + 0.3, y - 0.28, cx + hw - 0.3, y + 0.28))
    return rects


def rect(x0, y0, x1, y1):
    return [(x0, y0), (x1, y0), (x1, y1), (x0, y1)]


def circle(cx, cy, r, n=72):
    return [(cx + r * math.cos(2 * math.pi * i / n), cy + r * math.sin(2 * math.pi * i / n)) for i in range(n)]


def arch(cx, yb, w, h):
    pts = [(cx - w / 2, yb), (cx - w / 2, yb - h + w / 2)]
    for i in range(1, 12):
        a = math.pi - math.pi * i / 12
        pts.append((cx + w / 2 * math.cos(a), yb - h + w / 2 - w / 2 * math.sin(a)))
    pts += [(cx + w / 2, yb - h + w / 2), (cx + w / 2, yb)]
    return pts


# ---- Composition (keep everything inside the 66dp safe circle around 54,54) ----
TOWERS = [  # cx, base y, top y, width
    (33.5, 64.5, 46.0, 7.0),
    (74.5, 64.5, 46.0, 7.0),
    (43.5, 62.0, 38.0, 8.6),
    (64.5, 62.0, 38.0, 8.6),
    (54.0, 59.0, 26.5, 11.5),
]
GALLERIES = [
    rect(28.0, 70.0, 80.0, 74.0),   # outer gallery
    rect(31.0, 64.0, 77.0, 70.2),   # second level
    rect(38.0, 58.5, 70.0, 64.2),   # upper terrace (Bakan)
    [(48.0, 70.0), (54.0, 65.6), (60.0, 70.0)],  # entrance pediment
]
DOORS = [arch(54.0, 74.0, 3.2, 3.4), arch(44.0, 74.0, 2.2, 2.6), arch(64.0, 74.0, 2.2, 2.6),
         arch(54.0, 64.2, 2.6, 3.0)]
REFLECTIONS = [rect(34.0, 77.2, 74.0, 78.4), rect(41.0, 80.0, 67.0, 81.0)]
SUN_DISC = circle(54.0, 45.0, 21.0)

# layers: (polygons, color, alpha, in_monochrome)
LAYERS = [
    ([SUN_DISC], SUN, SUN_ALPHA, False),
    (GALLERIES, GALLERY, 1.0, True),
    ([tower(*t) for t in TOWERS], TOWER, 1.0, True),
    ([r for t in TOWERS for r in tier_lines(*t)], DETAIL, 0.55, False),
    (DOORS, DETAIL, 0.9, False),
    (REFLECTIONS, TOWER, REFLECT_ALPHA, True),
]


def path_data(polys):
    out = []
    for poly in polys:
        x, y = poly[0]
        seg = [f"M{x:.2f},{y:.2f}"] + [f"L{x:.2f},{y:.2f}" for x, y in poly[1:]] + ["Z"]
        out.append("".join(seg))
    return "".join(out)


def write_vector(name, layers, header_extra=""):
    paths = []
    for polys, color, alpha, _ in layers:
        a = f'\n        android:fillAlpha="{alpha:g}"' if alpha < 1 else ""
        paths.append(
            f'    <path\n        android:fillColor="{color}"{a}\n'
            f'        android:pathData="{path_data(polys)}" />'
        )
    xml = (
        '<?xml version="1.0" encoding="utf-8"?>\n'
        f'{header_extra}'
        '<vector xmlns:android="http://schemas.android.com/apk/res/android"\n'
        '    android:width="108dp"\n    android:height="108dp"\n'
        '    android:viewportWidth="108"\n    android:viewportHeight="108">\n'
        + "\n".join(paths) + "\n</vector>\n"
    )
    with open(os.path.join(RES, "drawable", name), "w") as f:
        f.write(xml)


def write_background():
    xml = f'''<?xml version="1.0" encoding="utf-8"?>
<!-- Deep silk-red gradient behind the Angkor Wat logo. -->
<vector xmlns:android="http://schemas.android.com/apk/res/android"
    xmlns:aapt="http://schemas.android.com/aapt"
    android:width="108dp"
    android:height="108dp"
    android:viewportWidth="108"
    android:viewportHeight="108">
    <path android:pathData="M0,0h108v108h-108z">
        <aapt:attr name="android:fillColor">
            <gradient
                android:type="linear"
                android:startX="54"
                android:startY="0"
                android:endX="54"
                android:endY="108"
                android:startColor="{BG_TOP}"
                android:endColor="{BG_BOTTOM}" />
        </aapt:attr>
    </path>
</vector>
'''
    with open(os.path.join(RES, "drawable", "ic_launcher_background.xml"), "w") as f:
        f.write(xml)


# ---- Raster rendering (legacy mipmaps + previews) ----
def hex_rgb(h):
    h = h.lstrip("#")
    return tuple(int(h[i:i + 2], 16) for i in (0, 2, 4))


def render(size, layers=LAYERS, background=True, ss=4):
    """Renders the full 108-unit canvas at size x size pixels."""
    big = size * ss
    s = big / 108.0
    img = Image.new("RGBA", (big, big), (0, 0, 0, 0))
    if background:
        top, bot = hex_rgb(BG_TOP), hex_rgb(BG_BOTTOM)
        grad = ImageDraw.Draw(img)
        for y in range(big):
            t = y / (big - 1)
            grad.line([(0, y), (big, y)], fill=tuple(round(a + (b - a) * t) for a, b in zip(top, bot)) + (255,))
    for polys, color, alpha, _ in layers:
        layer = Image.new("RGBA", (big, big), (0, 0, 0, 0))
        d = ImageDraw.Draw(layer)
        for poly in polys:
            d.polygon([(x * s, y * s) for x, y in poly], fill=hex_rgb(color) + (round(255 * alpha),))
        img = Image.alpha_composite(img, layer)
    return img.resize((size, size), Image.LANCZOS)


def legacy(size, round_icon):
    # Legacy icons show the middle ~76 units of the adaptive canvas.
    full = render(round(size * 108 / 76))
    off = (full.width - size) // 2
    art = full.crop((off, off, off + size, off + size))
    ss = 4
    mask = Image.new("L", (size * ss, size * ss), 0)
    md = ImageDraw.Draw(mask)
    pad = round(size * ss * 0.04)
    if round_icon:
        md.ellipse((pad, pad, size * ss - pad, size * ss - pad), fill=255)
    else:
        md.rounded_rectangle((pad, pad, size * ss - pad, size * ss - pad), radius=size * ss * 0.18, fill=255)
    mask = mask.resize((size, size), Image.LANCZOS)
    out = Image.new("RGBA", (size, size), (0, 0, 0, 0))
    out.paste(art, (0, 0), mask)
    return out


if __name__ == "__main__":
    os.makedirs(PREVIEW, exist_ok=True)
    write_background()
    write_vector("ic_launcher_foreground.xml",
                 LAYERS,
                 "<!-- Khmer Culture logo: Angkor Wat at sunrise. Generated; keep within the 66dp safe zone. -->\n")
    mono = [(p, "#FFFFFFFF", 1.0, True) for p, _, _, m in LAYERS if m]
    write_vector("ic_launcher_monochrome.xml", mono,
                 "<!-- Single-colour silhouette for Android 13+ themed icons. -->\n")

    for folder, px in {"mdpi": 48, "hdpi": 72, "xhdpi": 96, "xxhdpi": 144, "xxxhdpi": 192}.items():
        d = os.path.join(RES, f"mipmap-{folder}")
        legacy(px, False).save(os.path.join(d, "ic_launcher.webp"), "WEBP", lossless=True)
        legacy(px, True).save(os.path.join(d, "ic_launcher_round.webp"), "WEBP", lossless=True)

    # Preview sheet: adaptive circle, squircle, legacy, themed, small size
    W = 1000
    sheet = Image.new("RGBA", (W, 300), (245, 240, 235, 255))
    full = render(240)
    circ = Image.new("L", (240, 240), 0)
    ImageDraw.Draw(circ).ellipse((24, 24, 216, 216), fill=255)  # 72/108 visible area
    sheet.paste(full, (20, 30), circ)
    sq = Image.new("L", (240, 240), 0)
    ImageDraw.Draw(sq).rounded_rectangle((24, 24, 216, 216), radius=50, fill=255)
    sheet.paste(full, (260, 30), sq)
    sheet.paste(legacy(192, False), (510, 54), legacy(192, False))
    themed = render(240, layers=[(p, "#3B2F1E", 1.0, True) for p, _, _, m in LAYERS if m], background=False)
    bgc = Image.new("RGBA", (240, 240), (0, 0, 0, 0))
    ImageDraw.Draw(bgc).ellipse((24, 24, 216, 216), fill=(232, 222, 200, 255))
    bgc = Image.alpha_composite(bgc, themed)
    sheet.paste(bgc, (720, 30), circ)
    small = legacy(48, True)
    sheet.paste(small, (950, 126), small)
    sheet.save(os.path.join(PREVIEW, "icon_preview.png"))
    print("done")
