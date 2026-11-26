package eu.phamtung.drumvp

import android.content.Context
import android.media.AudioAttributes
import android.media.SoundPool

class SoundManager(context: Context) {
    private var soundPool: SoundPool
    private var soundMap = HashMap<String,Int>()

    init {
        val audioAttributes: AudioAttributes = AudioAttributes.Builder()
            .setUsage(AudioAttributes.USAGE_GAME)
            .setContentType(AudioAttributes.CONTENT_TYPE_SONIFICATION)
            .build()
        soundPool = SoundPool.Builder()
            .setMaxStreams(1)
            .setAudioAttributes(audioAttributes)
            .build()

        soundMap["drum0"] = soundPool.load(context, R.raw.stick, 0)
        soundMap["drum1"] = soundPool.load(context, R.raw.snare2, 0)
        soundMap["drum2"] = soundPool.load(context, R.raw.tomhigh, 0)
        soundMap["drum3"] = soundPool.load(context, R.raw.normal, 0)
        soundMap["drum4"] = soundPool.load(context, R.raw.tomlow, 0)
        soundMap["side1"] = soundPool.load(context, R.raw.bell, 0)
        soundMap["side2"] = soundPool.load(context, R.raw.gong, 0)

    }
    fun play(key: String){
        soundMap[key]?.let{
            soundPool.play(it, 1.0f, 1.0f, 1, 0, 1.0f)
        }
    }
    fun release(){
        soundPool.release()
    }
}