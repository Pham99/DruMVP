package eu.phamtung.drumvp

import android.util.Log
import com.google.mediapipe.tasks.components.containers.NormalizedLandmark
import kotlin.math.abs

class HitDetector(val playSound: (String) -> Unit) {
    fun detectHit(landmarks: List<NormalizedLandmark>){
        if(landmarks.isEmpty()){
            Log.i("EMPTY", "its empty");
            return;
        }

        val leftWristCoords = landmarks[20]
        val rightWristCoords = landmarks[19]

        val hands: Hands = Hands()
        hands.rightWrist.setCoords(rightWristCoords)
        hands.leftWrist.setCoords(leftWristCoords)

        var drum = Drum("drum3", HitBox(0.5f, 0.25f, 0.6f, 0.4f))

        drum.PlayDrums(hands, playSound)

    }
}