package com.fahadali.oneos.core.model

/**
 * OneDroid's platform catalogue. A platform describes an OS family; a firmware
 * image/build is a separate, device-specific selection.
 *
 * This registry deliberately does not claim that every listed image boots on
 * every Android device. Device/image compatibility remains the responsibility
 * of the existing OneOS profile and iDroid's firmware/device checks.
 */
enum class OneDroidBackend {
    /** Android guest system hosted by the OneOS container/switcher pipeline. */
    ANDROID_GUEST,
    /** iOS user space hosted by iDroid's ikernel compatibility layer. */
    IOS_XNU_COMPAT,
}

enum class OneDroidFirmwareFormat {
    IPSW,
    ANDROID_OTA,
    ANDROID_FACTORY_IMAGE,
    ANDROID_GSI,
}

enum class PlatformIntegrationState {
    /** Existing OneOS image pipeline has entries for this family. */
    EXISTING_ANDROID_PIPELINE,
    /** iDroid source is available; app-level wiring is still being integrated. */
    IOS_BACKEND_TO_INTEGRATE,
}

data class OneDroidPlatform(
    val id: String,
    val displayName: String,
    val backend: OneDroidBackend,
    val acceptedFirmware: Set<OneDroidFirmwareFormat>,
    val integrationState: PlatformIntegrationState,
    val notes: String,
)

/**
 * Families exposed by the OneDroid app. Keep this list independent of
 * individual build IDs: the same family can have multiple regional builds,
 * Android releases, and device-specific variants.
 */
object OneDroidPlatforms {
    val all: List<OneDroidPlatform> = listOf(
        OneDroidPlatform(
            id = "ios",
            displayName = "iOS",
            backend = OneDroidBackend.IOS_XNU_COMPAT,
            acceptedFirmware = setOf(OneDroidFirmwareFormat.IPSW),
            integrationState = PlatformIntegrationState.IOS_BACKEND_TO_INTEGRATE,
            notes = "Uses iDroid's ikernel and fwprep path; requires a supported arm64 device and matching IPSW.",
        ),
        OneDroidPlatform(
            id = "nothing-os",
            displayName = "Nothing OS",
            backend = OneDroidBackend.ANDROID_GUEST,
            acceptedFirmware = setOf(OneDroidFirmwareFormat.ANDROID_OTA, OneDroidFirmwareFormat.ANDROID_FACTORY_IMAGE),
            integrationState = PlatformIntegrationState.EXISTING_ANDROID_PIPELINE,
            notes = "Device/build support is determined by the OneOS compatibility profiles.",
        ),
        OneDroidPlatform(
            id = "oxygenos",
            displayName = "OxygenOS",
            backend = OneDroidBackend.ANDROID_GUEST,
            acceptedFirmware = setOf(OneDroidFirmwareFormat.ANDROID_OTA, OneDroidFirmwareFormat.ANDROID_FACTORY_IMAGE),
            integrationState = PlatformIntegrationState.EXISTING_ANDROID_PIPELINE,
            notes = "Includes the existing OxygenOS 16 guest profiles; other releases need matching profiles.",
        ),
        OneDroidPlatform(
            id = "hyperos",
            displayName = "HyperOS",
            backend = OneDroidBackend.ANDROID_GUEST,
            acceptedFirmware = setOf(OneDroidFirmwareFormat.ANDROID_OTA, OneDroidFirmwareFormat.ANDROID_FACTORY_IMAGE),
            integrationState = PlatformIntegrationState.EXISTING_ANDROID_PIPELINE,
            notes = "Includes the existing HyperOS guest profiles; regional packages are not interchangeable.",
        ),
        OneDroidPlatform(
            id = "pixel",
            displayName = "Stock Android / Pixel",
            backend = OneDroidBackend.ANDROID_GUEST,
            acceptedFirmware = setOf(OneDroidFirmwareFormat.ANDROID_FACTORY_IMAGE, OneDroidFirmwareFormat.ANDROID_OTA, OneDroidFirmwareFormat.ANDROID_GSI),
            integrationState = PlatformIntegrationState.EXISTING_ANDROID_PIPELINE,
            notes = "Uses device/build-specific Pixel guest images already represented in OneOS.",
        ),
        OneDroidPlatform(
            id = "originos",
            displayName = "OriginOS",
            backend = OneDroidBackend.ANDROID_GUEST,
            acceptedFirmware = setOf(OneDroidFirmwareFormat.ANDROID_OTA, OneDroidFirmwareFormat.ANDROID_FACTORY_IMAGE),
            integrationState = PlatformIntegrationState.EXISTING_ANDROID_PIPELINE,
            notes = "Includes the existing OriginOS 7 guest profile.",
        ),
        OneDroidPlatform(
            id = "coloros",
            displayName = "ColorOS",
            backend = OneDroidBackend.ANDROID_GUEST,
            acceptedFirmware = setOf(OneDroidFirmwareFormat.ANDROID_OTA, OneDroidFirmwareFormat.ANDROID_FACTORY_IMAGE),
            integrationState = PlatformIntegrationState.EXISTING_ANDROID_PIPELINE,
            notes = "Includes existing ColorOS 17 profiles and their device-specific variants.",
        ),
    )

    private val byId = all.associateBy(OneDroidPlatform::id)

    fun find(id: String): OneDroidPlatform? = byId[id]

    fun forFirmware(format: OneDroidFirmwareFormat): List<OneDroidPlatform> =
        all.filter { format in it.acceptedFirmware }
}
