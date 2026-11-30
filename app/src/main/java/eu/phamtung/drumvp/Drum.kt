package eu.phamtung.drumvp

import androidx.compose.ui.graphics.Color
import com.google.mediapipe.tasks.components.containers.NormalizedLandmark
import kotlin.math.abs

class Appendage(var id: Int, _x: Float, _y: Float){
    var x: Float = _x
        private set
    var y: Float = _y
        private set
    fun setCoords(coord: NormalizedLandmark){
        x = coord.x()
        y = coord.y()
    }
}

class Hands(){
    val leftWrist: Appendage = Appendage(1,0f, 0f)
    val rightWrist: Appendage = Appendage(2,0f, 0f)
}

class HitBox(var x: Float, var width: Float, var y: Float, var height: Float, var color: Color){
    var x2: Float = 0f
    var y2: Float = 0f;
    init{
        x2 = x + width
        y2 = y + height
    }
}

abstract class DrumBase(var sound: String, var hitBox: HitBox){
    abstract fun PlayDrums(hands: Hands, playSound: (String) -> Unit)
}

class Drum(sound: String, hitBox: HitBox) : DrumBase(sound, hitBox) {
    private var activeAppendages = 0

    fun PlayDrum(ap: Appendage, playSound: (String) -> Unit) {
        val isInside = ap.x > hitBox.x && ap.x < hitBox.x2 &&
                ap.y > hitBox.y && ap.y < hitBox.y2

        if (isInside) {
            if (activeAppendages and ap.id == 0) {
                playSound(sound)
            }
            activeAppendages = activeAppendages or ap.id
        } else {
            activeAppendages = activeAppendages and ap.id.inv()
        }
    }
    override fun PlayDrums(hands: Hands, playSound: (String) -> Unit){
        PlayDrum(hands.leftWrist, playSound)
        PlayDrum(hands.rightWrist, playSound)
    }
}

class Sticks(sound: String, hitBox: HitBox) : DrumBase(sound, hitBox) {
    var canBePressed: Boolean = true

    override fun PlayDrums(hands: Hands, playSound: (String) -> Unit) {
        val x1 = hands.leftWrist.x
        val y1 = hands.leftWrist.y
        val x2 = hands.rightWrist.x
        val y2 = hands.rightWrist.y
        if(abs(x1 - x2) < 0.05f && abs(y1 - y2) < 0.05f){
            if(canBePressed){
                playSound(sound);
            }
            canBePressed = false;
        }
        else{
            canBePressed = true
        }
    }
}

class DrumCollection(){
    val drums = mutableListOf<DrumBase>()

    init {
        drums.add(Sticks("drum0", HitBox(0f, 0f, 0f, 0f, Color(255f,255f,0f,0.5f))))
        drums.add(Drum("drum1", HitBox(0f, 0.25f, 0.6f, 0.2f, Color(0f,255f,0f,0.5f))))
        drums.add(Drum("drum2", HitBox(0.25f, 0.25f, 0.6f, 0.2f, Color(255f,0f,0f,0.5f))))
        drums.add(Drum("drum3", HitBox(0.5f, 0.25f, 0.6f, 0.2f, Color(0f,0f,255f,0.5f))))
        drums.add(Drum("drum4", HitBox(0.75f, 0.25f, 0.6f, 0.2f, Color(122f,122f,122f,0.5f))))
        drums.add(Drum("side1", HitBox(0f, 0.05f, 0.4f, 0.2f, Color(255f,255f,0f,0.5f))))
        drums.add(Drum("side2", HitBox(0.95f, 0.05f, 0.4f, 0.2f, Color(0f,255f,255f,0.5f))))
    }
}
