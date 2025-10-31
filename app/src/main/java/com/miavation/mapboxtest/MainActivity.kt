package com.miavation.mapboxtest

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.ui.Modifier
import com.mapbox.maps.Style
import com.mapbox.maps.extension.compose.MapboxMap
import com.mapbox.maps.extension.compose.animation.viewport.rememberMapViewportState
import com.mapbox.maps.extension.compose.style.MapStyle

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContent {
            val mapViewportState = rememberMapViewportState {
                setCameraOptions {
                    zoom(16.0)
                    pitch(0.0)
                    bearing(0.0)
                }
            }
            MapboxMap(
                modifier = Modifier.fillMaxSize(),
                mapViewportState = mapViewportState,
                compass = {},
                attribution = {},
                scaleBar = {},
                style = { MapStyle(style = Style.OUTDOORS) }
            ) {

            }
        }
    }
}