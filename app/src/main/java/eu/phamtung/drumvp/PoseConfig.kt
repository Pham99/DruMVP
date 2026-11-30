package eu.phamtung.drumvp

enum class PoseModel(val label: String, val assetPath: String) {
    LITE("Lite (Fastest)", "pose_landmarker_lite.task"),
    FULL("Full (Balanced)", "pose_landmarker_full.task"),
    HEAVY("Heavy (Most Accurate)", "pose_landmarker_heavy.task")
}
data class PoseConfig(
    val modelAsset: PoseModel = PoseModel.LITE,
    val useGpu: Boolean = false,
    val minDetectionConfidence: Float = 0.5f,
    val minPresenceConfidence: Float = 0.5f,
    val minTrackingConfidence: Float = 0.5f
)