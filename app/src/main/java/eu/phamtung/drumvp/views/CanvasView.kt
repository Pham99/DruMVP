package eu.phamtung.drumvp.views

import android.util.Log
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Color
import com.google.mediapipe.tasks.components.containers.NormalizedLandmark
import eu.phamtung.drumvp.DrumBase

@Composable
fun CanvasView(landmarks: List<NormalizedLandmark>, drums: List<DrumBase>){
    Canvas(modifier = Modifier.fillMaxSize()) {
        if(landmarks.isEmpty()){
            Log.i("EMPTY", "its empty");
        }

        val leftWrist = landmarks.getOrNull(20)
        val rightWrist = landmarks.getOrNull(19)
        val drum3 = landmarks.getOrNull(23)

        leftWrist?.let {
            val x = it.x() * size.width
            val y = it.y() * size.height
            drawCircle(
                color = Color.Magenta,
                radius = 10f,
                center = Offset(x, y)
            )
        }

        rightWrist?.let {
            val x = it.x() * size.width
            val y = it.y() * size.height
            drawCircle(
                color = Color.Cyan,
                radius = 10f,
                center = Offset(x, y)
            )
        }

        for(drum in drums){
            drum.let{
                val x = it.hitBox.x * size.width
                val y = it.hitBox.y * size.height
                drawRect(
                    color = it.hitBox.color,
                    topLeft = Offset(x, y),
                    size = Size( it.hitBox.width * size.width, it.hitBox.height * size.height)
                )
            }
        }
    }
}