package eu.phamtung.drumvp

import com.google.mediapipe.tasks.components.containers.NormalizedLandmark
import kotlin.math.abs

class Appendage(_x: Float, _y: Float){
    var x: Float = _x
        private set
    var y: Float = _y
        private set
    var canBePressed: Boolean = true
    fun setCoords(coord: NormalizedLandmark){
        x = coord.x()
        y = coord.y()
    }
}

class Hands(){
    val leftWrist: Appendage = Appendage(0f, 0f)
    val rightWrist: Appendage = Appendage(0f, 0f)
}

class HitBox(var x: Float, private var width: Float, var y: Float, private var height: Float){
    var x2: Float = 0f
    var y2: Float = 0f;
    init{
        x2 = x + width
        y2 = y + height
    }
}

interface IDrums{
    fun PlayDrums(hands: Hands, playSound: (String) -> Unit)
}

class Drum(var sound: String, var hitBox: HitBox) : IDrums{
    fun PlayDrum(ap: Appendage, playSound: (String) -> Unit){
        if(ap.x > hitBox.x && ap.x < hitBox.x2){
            if(ap.y > hitBox.y && ap.canBePressed){
                playSound(sound);
                ap.canBePressed = false
            }
            if(ap.y < hitBox.y2){
                ap.canBePressed = true;
            }
        }
        else{
            ap.canBePressed = true;
        }
    }
    override fun PlayDrums(hands: Hands, playSound: (String) -> Unit){
        PlayDrum(hands.leftWrist, playSound)
        PlayDrum(hands.rightWrist, playSound)
    }
}

class Sticks(var sound: String, var hitBox: HitBox) : IDrums{
    override fun PlayDrums(hands: Hands, playSound: (String) -> Unit) {
        val x1 = hands.leftWrist.x
        val y1 = hands.leftWrist.y
        val x2 = hands.rightWrist.x
        val y2 = hands.rightWrist.y
        if(abs(x1 - x2) < 0.2f && abs(y1 - y2) < 0.2f){
            if(hands.leftWrist.canBePressed){
                playSound(sound);
            }
            hands.leftWrist.canBePressed = false;
        }
        else{
            hands.leftWrist.canBePressed = true
        }
    }
}

class DrumCollection(){
    val drums = mutableListOf<IDrums>()

    init {
        drums.add(Sticks("drum0", HitBox(0f, 0f, 0f, 0f)))
        drums.add(Drum("drum1", HitBox(0f, 0.25f, 0.6f, 0.2f)))
        drums.add(Drum("drum2", HitBox(0.25f, 0.5f, 0.6f, 0.2f)))
        drums.add(Drum("drum3", HitBox(0.5f, 0.75f, 0.6f, 0.2f)))
        drums.add(Drum("drum4", HitBox(0.75f, 1f, 0.6f, 0.2f)))
    }
}
