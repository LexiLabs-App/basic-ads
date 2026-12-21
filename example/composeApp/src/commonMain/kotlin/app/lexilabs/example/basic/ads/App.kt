@file:Suppress("AssignedValueIsNeverRead")

package app.lexilabs.example.basic.ads

import androidx.compose.material.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.tooling.preview.Preview
import app.lexilabs.basic.ads.BasicAds
import app.lexilabs.basic.ads.DependsOnGoogleMobileAds

@OptIn(DependsOnGoogleMobileAds::class)
@Composable
@Preview
fun App() {
    BasicAds.Initialize()
    MaterialTheme {
        AdScreen()
    }
}