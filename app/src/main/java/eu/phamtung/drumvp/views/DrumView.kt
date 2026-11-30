package eu.phamtung.drumvp.views

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.wrapContentSize
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavHostController
import eu.phamtung.drumvp.DrumViewModel

@Composable
fun DrumView(navController: NavHostController) {
    val viewModel: DrumViewModel = viewModel()
    Box(modifier = Modifier.background(Color.Black)
        .wrapContentSize(Alignment.Center)) {
        Box(
            modifier = Modifier.fillMaxSize()
                .aspectRatio(3f / 4f)
        ) {
            CameraView(
                analysePose = viewModel::detectPose
            )
            CanvasView(
                landmarks = viewModel.landmarks,
                drums = viewModel.drumCollection.drums
            )
        }
    }
}