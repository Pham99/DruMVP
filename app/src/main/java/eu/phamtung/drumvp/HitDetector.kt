package eu.phamtung.drumvp

import android.util.Log
import com.google.mediapipe.tasks.components.containers.NormalizedLandmark
import kotlin.math.abs

class HitDetector(val playSound: (String) -> Unit) {
    val hands: Hands = Hands()
    fun detectHit(landmarks: List<NormalizedLandmark>, drums: List<DrumBase>){
        if(landmarks.isEmpty()){
            Log.i("EMPTY", "its empty");
            return;
        }

        val leftWristCoords = landmarks[20]
        val rightWristCoords = landmarks[19]

        hands.rightWrist.setCoords(rightWristCoords)
        hands.leftWrist.setCoords(leftWristCoords)

        for(drum in drums){
            drum.PlayDrums(hands, playSound)
        }
    }
}