package eu.phamtung.drumvp

import android.content.Context
import android.graphics.Bitmap
import android.graphics.Matrix
import android.os.SystemClock
import androidx.camera.core.ImageProxy
import com.google.mediapipe.framework.image.BitmapImageBuilder
import com.google.mediapipe.tasks.core.BaseOptions
import com.google.mediapipe.tasks.core.Delegate
import com.google.mediapipe.tasks.vision.core.RunningMode
import com.google.mediapipe.tasks.vision.poselandmarker.PoseLandmarker
import kotlin.use
import androidx.core.graphics.createBitmap
import com.google.mediapipe.framework.image.MPImage
import com.google.mediapipe.tasks.vision.poselandmarker.PoseLandmarkerResult

class PoseLandmarkerHelper(
    var context: Context,
    val config: PoseConfig,
    val onProcessedFrame: (MPImage, PoseLandmarkerResult) -> Unit
){
    var poseLandmarker: PoseLandmarker? = null

    fun Init() {
        val delegate = if (config.useGpu) Delegate.GPU else Delegate.CPU

        val baseOptions = BaseOptions.builder()
            .setDelegate(delegate)
            .setModelAssetPath(config.modelAsset.assetPath)
            .build()
        val options = PoseLandmarker.PoseLandmarkerOptions.builder()
            .setBaseOptions(baseOptions)
            .setRunningMode(RunningMode.LIVE_STREAM)
            .setMinPoseDetectionConfidence(config.minDetectionConfidence)
            .setMinPosePresenceConfidence(config.minPresenceConfidence)
            .setMinTrackingConfidence(config.minTrackingConfidence)
            .setResultListener { result, imageProxy ->
                onProcessedFrame(imageProxy, result)
            }.build()
        poseLandmarker = PoseLandmarker.createFromOptions(context, options)
    }

    fun ProcessImage(imageProxy: ImageProxy, isFrontCamera: Boolean) {
        if(poseLandmarker == null){
            Init()
        }

        val frameTime = SystemClock.uptimeMillis()

        // Copy out RGB bits from the frame to a bitmap buffer
        val bitmapBuffer = createBitmap(imageProxy.width, imageProxy.height)

        imageProxy.use { bitmapBuffer.copyPixelsFromBuffer(imageProxy.planes[0].buffer) }

        val matrix = Matrix().apply {
            // Rotate the frame received from the camera to be in the same direction as it'll be shown
            postRotate(imageProxy.imageInfo.rotationDegrees.toFloat())

            // flip image if user use front camera
            if (true) {
                postScale(
                    -1f,
                    1f,
                    imageProxy.width.toFloat(),
                    imageProxy.height.toFloat()
                )
            }
        }
        val rotatedBitmap = Bitmap.createBitmap(
            bitmapBuffer, 0, 0, bitmapBuffer.width, bitmapBuffer.height,
            matrix, true
        )

        // Convert the input Bitmap object to an MPImage object to run inference
        val mpImage = BitmapImageBuilder(rotatedBitmap).build()
        poseLandmarker?.detectAsync(mpImage, frameTime)
    }

    fun release(){
        poseLandmarker?.close()
    }
}