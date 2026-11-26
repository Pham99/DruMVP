package eu.phamtung.drumvp

import android.util.Log
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Color
import com.google.mediapipe.tasks.components.containers.NormalizedLandmark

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
                color = Color.Green,
                radius = 35f,
                center = Offset(x, y)
            )
        }

        rightWrist?.let {
            val x = it.x() * size.width
            val y = it.y() * size.height
            drawCircle(
                color = Color.Cyan,
                radius = 35f,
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

        drawLine(
            color = Color.Red,
            start = Offset(0f,0f),
            end = Offset(size.width, size.height)
        )
        drum3?.let {
            val x = it.x() * size.width
            val y = it.y() * size.height
            drawCircle(
                color = Color.Green,
                radius = 5f,
                center = Offset(x, y)
            )
            drawRect(
                color = Color.Yellow,
                topLeft = Offset(x, y - 100f),
                size = Size(200f, 50f)
            )
        }
    }
}