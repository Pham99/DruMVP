package eu.phamtung.drumvp

import android.app.Application
import androidx.camera.core.ImageProxy
import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.AndroidViewModel
import androidx.compose.runtime.getValue
import androidx.compose.runtime.setValue
import com.google.mediapipe.tasks.components.containers.NormalizedLandmark

class DrumViewModel(application: Application) : AndroidViewModel(application){

    var landmarks by mutableStateOf<List<NormalizedLandmark>>(emptyList())
        private set

    val drumCollection: DrumCollection = DrumCollection();
    val soundManager: SoundManager = SoundManager(application)
    val hitDetector: HitDetector = HitDetector(soundManager::play)
    val configStorage: PoseConfigStorage = PoseConfigStorage(application)

    val poseLandmarker = PoseLandmarkerHelper(application.applicationContext, configStorage.load()) { image, result ->
        landmarks = result.landmarks().firstOrNull() ?: emptyList()
        hitDetector.detectHit(landmarks, drumCollection.drums)
    }

    fun detectPose(imageProxy: ImageProxy) {
        (poseLandmarker::ProcessImage)(
            imageProxy,
            true
        )
    }

    override fun onCleared(){
        poseLandmarker.release()
        soundManager.release()
    }
}