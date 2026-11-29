package com.eangly.khmer_calture.ui.map

import android.content.Context
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.ChevronRight
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.clipToBounds
import androidx.compose.ui.graphics.toArgb
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.viewinterop.AndroidView
import androidx.core.content.ContextCompat
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.LifecycleEventObserver
import androidx.lifecycle.compose.LocalLifecycleOwner
import com.eangly.khmer_calture.R
import com.eangly.khmer_calture.data.model.CulturalItem
import com.eangly.khmer_calture.ui.components.ItemPhoto
import com.eangly.khmer_calture.ui.components.ScreenTopBar
import com.eangly.khmer_calture.ui.components.bottomListPadding
import com.eangly.khmer_calture.ui.components.cardBorder
import com.eangly.khmer_calture.ui.components.cardColor
import com.eangly.khmer_calture.ui.language.localShortDescription
import com.eangly.khmer_calture.ui.language.localTitle
import com.eangly.khmer_calture.ui.language.otherTitle
import org.osmdroid.tileprovider.tilesource.TileSourceFactory
import org.osmdroid.util.BoundingBox
import org.osmdroid.util.GeoPoint
import org.osmdroid.views.MapView
import org.osmdroid.views.overlay.Marker

/** Middle of Cambodia, and a zoom that shows the whole country on a phone. */
private val CambodiaCenter = GeoPoint(12.7, 104.9)
private const val COUNTRY_ZOOM = 7.0

/**
 * Every item with a known place, as pins on an OpenStreetMap map of Cambodia. Tapping a pin shows
 * a small card for that item; tapping the card opens it.
 */
@Composable
fun MapScreen(items: List<CulturalItem>, onItemClick: (CulturalItem) -> Unit, onBack: () -> Unit, modifier: Modifier = Modifier) {
    val placed = remember(items) { items.filter { it.location != null } }
    var selectedId by rememberSaveable { mutableStateOf<String?>(null) }
    val selected = placed.firstOrNull { it.id == selectedId }
    val pinColor = MaterialTheme.colorScheme.primary.toArgb()

    Column(modifier.fillMaxSize()) {
        ScreenTopBar(
            title = stringResource(R.string.map_title),
            subtitle = stringResource(R.string.map_subtitle, placed.size),
            onBack = onBack,
        )
        Box(Modifier.fillMaxSize().clipToBounds()) {
            OsmMap(placed, pinColor, onPinClick = { selectedId = it.id }, onMapClick = { selectedId = null })
            // Map data credit, required by OpenStreetMap's licence.
            Text(
                stringResource(R.string.map_data_credit),
                style = MaterialTheme.typography.labelSmall,
                modifier = Modifier
                    .align(Alignment.TopEnd)
                    .padding(6.dp)
                    .clip(MaterialTheme.shapes.small)
                    .background(MaterialTheme.colorScheme.surface.copy(alpha = 0.85f))
                    .padding(horizontal = 6.dp, vertical = 2.dp),
            )
            if (selected != null) {
                SelectedPlace(
                    item = selected,
                    onClick = { onItemClick(selected) },
                    modifier = Modifier
                        .align(Alignment.BottomCenter)
                        .padding(start = 16.dp, end = 16.dp, bottom = bottomListPadding(16.dp)),
                )
            }
        }
    }
}

@Composable
private fun OsmMap(
    items: List<CulturalItem>,
    pinColor: Int,
    onPinClick: (CulturalItem) -> Unit,
    onMapClick: () -> Unit,
) {
    val context = LocalContext.current
    val mapView = remember { createMap(context) }

    // The map view needs to know when the screen is paused and resumed, and to be released at the end.
    val lifecycleOwner = LocalLifecycleOwner.current
    DisposableEffect(lifecycleOwner) {
        val observer = LifecycleEventObserver { _, event ->
            when (event) {
                Lifecycle.Event.ON_RESUME -> mapView.onResume()
                Lifecycle.Event.ON_PAUSE -> mapView.onPause()
                else -> Unit
            }
        }
        lifecycleOwner.lifecycle.addObserver(observer)
        onDispose {
            lifecycleOwner.lifecycle.removeObserver(observer)
            mapView.onDetach()
        }
    }

    AndroidView(
        factory = { mapView },
        update = { map ->
            map.overlays.removeAll { it is Marker }
            val icon = ContextCompat.getDrawable(context, R.drawable.ic_map_pin)?.mutate()?.apply { setTint(pinColor) }
            items.forEach { item ->
                val place = item.location ?: return@forEach
                map.overlays.add(
                    Marker(map).apply {
                        position = GeoPoint(place.latitude, place.longitude)
                        title = item.title
                        if (icon != null) setIcon(icon)
                        setAnchor(Marker.ANCHOR_CENTER, Marker.ANCHOR_BOTTOM)
                        setOnMarkerClickListener { _, _ ->
                            onPinClick(item)
                            true
                        }
                    }
                )
            }
            map.overlays.add(0, TapCatcher(onMapClick))
            // Fit all the pins on screen once the map knows its size.
            val points = items.mapNotNull { it.location }.map { GeoPoint(it.latitude, it.longitude) }
            if (points.isNotEmpty()) {
                map.addOnFirstLayoutListener { _, _, _, _, _ ->
                    map.zoomToBoundingBox(BoundingBox.fromGeoPoints(points).increaseByScale(1.3f), false)
                }
            }
            map.invalidate()
        },
        // The map view draws its tiles outside its own area unless it is clipped.
        modifier = Modifier
            .fillMaxSize()
            .clipToBounds(),
    )
}

private fun createMap(context: Context): MapView = MapView(context).apply {
    setTileSource(TileSourceFactory.MAPNIK)
    setMultiTouchControls(true)
    zoomController.setVisibility(org.osmdroid.views.CustomZoomButtonsController.Visibility.NEVER)
    minZoomLevel = 5.0
    controller.setZoom(COUNTRY_ZOOM)
    controller.setCenter(CambodiaCenter)
}

/** Closes the place card when the map itself (not a pin) is tapped. */
private class TapCatcher(private val onTap: () -> Unit) : org.osmdroid.views.overlay.Overlay() {
    override fun onSingleTapConfirmed(e: android.view.MotionEvent?, mapView: MapView?): Boolean {
        onTap()
        return false
    }
}

@Composable
private fun SelectedPlace(item: CulturalItem, onClick: () -> Unit, modifier: Modifier = Modifier) {
    Card(
        onClick = onClick,
        shape = MaterialTheme.shapes.large,
        colors = CardDefaults.cardColors(containerColor = cardColor().copy(alpha = 1f)),
        border = cardBorder(),
        modifier = modifier.fillMaxWidth(),
    ) {
        Row(Modifier.padding(12.dp), verticalAlignment = Alignment.CenterVertically) {
            ItemPhoto(
                item = item,
                fallbackIconSize = 40.dp,
                modifier = Modifier
                    .size(72.dp)
                    .clip(MaterialTheme.shapes.medium),
            )
            Spacer(Modifier.width(12.dp))
            Column(Modifier.weight(1f)) {
                Text(item.localTitle(), style = MaterialTheme.typography.titleMedium, maxLines = 1, overflow = TextOverflow.Ellipsis)
                Text(item.otherTitle(), style = MaterialTheme.typography.labelLarge, color = MaterialTheme.colorScheme.primary, maxLines = 1)
                Text(
                    item.localShortDescription(),
                    style = MaterialTheme.typography.bodySmall,
                    maxLines = 2,
                    overflow = TextOverflow.Ellipsis,
                )
            }
            Icon(Icons.Rounded.ChevronRight, contentDescription = stringResource(R.string.open))
        }
    }
}
