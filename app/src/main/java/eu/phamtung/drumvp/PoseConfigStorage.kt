package eu.phamtung.drumvp

import android.content.Context
import androidx.core.content.edit

class PoseConfigStorage(context: Context) {

    private val prefs = context.getSharedPreferences("pose_config", Context.MODE_PRIVATE)

    fun load(): PoseConfig {
        val savedModelName = prefs.getString("model_name", PoseModel.LITE.name)
        val model = PoseModel.entries.firstOrNull { it.name == savedModelName } ?: PoseModel.LITE
        return PoseConfig(
            modelAsset = model,
            useGpu = prefs.getBoolean("use_gpu", false),
            minDetectionConfidence = prefs.getFloat("min_detection", 0.5f),
            minPresenceConfidence = prefs.getFloat("min_presence", 0.5f),
            minTrackingConfidence = prefs.getFloat("min_tracking", 0.5f)
        )
    }

    fun save(config: PoseConfig) {
        prefs.edit {
            putString("model_name", config.modelAsset.name)
                .putBoolean("use_gpu", config.useGpu)
                .putFloat("min_detection", config.minDetectionConfidence)
                .putFloat("min_presence", config.minPresenceConfidence)
                .putFloat("min_tracking", config.minTrackingConfidence)
        }
    }
}