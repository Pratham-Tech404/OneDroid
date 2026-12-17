package com.fahadali.oneos.core.model

import org.junit.Assert.assertEquals
import org.junit.Assert.assertNotNull
import org.junit.Assert.assertTrue
import org.junit.Test

class OneDroidPlatformsTest {
    @Test
    fun listsRequestedOperatingSystemFamilies() {
        val names = OneDroidPlatforms.all.map { it.displayName }.toSet()
        assertTrue(names.containsAll(setOf(
            "iOS",
            "Nothing OS",
            "OxygenOS",
            "HyperOS",
            "Stock Android / Pixel",
            "OriginOS",
            "ColorOS",
        )))
    }

    @Test
    fun routesIpswOnlyToIosBackend() {
        val ipswPlatforms = OneDroidPlatforms.forFirmware(OneDroidFirmwareFormat.IPSW)
        assertEquals(listOf("ios"), ipswPlatforms.map { it.id })
        assertEquals(OneDroidBackend.IOS_XNU_COMPAT, ipswPlatforms.single().backend)
    }

    @Test
    fun routesAndroidPackagesToAndroidGuestBackend() {
        val androidPlatforms = OneDroidPlatforms.forFirmware(OneDroidFirmwareFormat.ANDROID_OTA)
        assertTrue(androidPlatforms.isNotEmpty())
        assertTrue(androidPlatforms.all { it.backend == OneDroidBackend.ANDROID_GUEST })
        assertNotNull(OneDroidPlatforms.find("coloros"))
    }
}
