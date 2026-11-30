package eu.phamtung.drumvp.views

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Slider
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavHostController
import eu.phamtung.drumvp.PoseConfig
import eu.phamtung.drumvp.PoseConfigStorage
import eu.phamtung.drumvp.PoseModel

@Composable
fun ConfigurationView(navController: NavHostController) {
    val context = LocalContext.current
    val storage = remember { PoseConfigStorage(context) }
    var modelMenuExpanded by remember { mutableStateOf(false) }

    // Load saved settings once when opening the screen
    var config by remember { mutableStateOf(storage.load()) }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp),
        verticalArrangement = Arrangement.spacedBy(20.dp)
    ) {
        Text("Pose Landmarker Settings")

        // GPU Toggle
        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Text("Use GPU Delegate")
            Switch(
                checked = config.useGpu,
                onCheckedChange = { config = config.copy(useGpu = it) }
            )
        }
        Column {
            Text("Pose Model")
            Spacer(modifier = Modifier.height(8.dp))

            Box {
                OutlinedButton(
                    onClick = { modelMenuExpanded = true },
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Text(config.modelAsset.label)
                }

                DropdownMenu(
                    expanded = modelMenuExpanded,
                    onDismissRequest = { modelMenuExpanded = false }
                ) {
                    PoseModel.entries.forEach { option ->
                        DropdownMenuItem(
                            text = { Text(option.label) },
                            onClick = {
                                config = config.copy(modelAsset = option)
                                modelMenuExpanded = false
                            }
                        )
                    }
                }
            }
        }

        // Detection Confidence Slider
        Column {
            Text("Min Detection Confidence: ${"%.2f".format(config.minDetectionConfidence)}")
            Slider(
                value = config.minDetectionConfidence,
                onValueChange = { config = config.copy(minDetectionConfidence = it) },
                valueRange = 0.1f..0.9f
            )
        }

        // Presence Confidence Slider
        Column {
            Text("Min Presence Confidence: ${"%.2f".format(config.minPresenceConfidence)}")
            Slider(
                value = config.minPresenceConfidence,
                onValueChange = { config = config.copy(minPresenceConfidence = it) },
                valueRange = 0.1f..0.9f
            )
        }

        // Tracking Confidence Slider
        Column {
            Text("Min Tracking Confidence: ${"%.2f".format(config.minTrackingConfidence)}")
            Slider(
                value = config.minTrackingConfidence,
                onValueChange = { config = config.copy(minTrackingConfidence = it) },
                valueRange = 0.1f..0.9f
            )
        }

        Spacer(modifier = Modifier.weight(1f))

        Button(
            modifier = Modifier.fillMaxWidth(),
            onClick = {
                storage.save(config)
                navController.popBackStack()
            }
        ) {
            Text("Save Settings")
        }
    }
}