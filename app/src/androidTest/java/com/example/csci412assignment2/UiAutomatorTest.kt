package com.example.csci412assignment2

import androidx.test.ext.junit.runners.AndroidJUnit4
import androidx.test.platform.app.InstrumentationRegistry
import androidx.test.uiautomator.By
import androidx.test.uiautomator.UiDevice
import androidx.test.uiautomator.Until
import org.junit.Assert.assertTrue
import org.junit.Test
import org.junit.runner.RunWith

@RunWith(AndroidJUnit4::class)
class ExampleUiAutomatorTest {
    private val LAUNCH_TIMEOUT: Long = 5000

    private lateinit var device: UiDevice
    @Test
    fun testSecondActivityText() {
        device = UiDevice.getInstance(InstrumentationRegistry.getInstrumentation())
        device.pressHome()

        device.wait(Until.hasObject(By.desc("CSCI412Assignment2")), LAUNCH_TIMEOUT)
        val app = device.findObject(By.desc("CSCI412Assignment2"))
        app.click()

        device.wait(Until.hasObject(By.text("Start Activity Explicitly")), LAUNCH_TIMEOUT)

        val activityStarted = device.findObject(By.text("Start Activity Explicitly"))
        activityStarted.click()

        device.wait(Until.hasObject(By.textContains("Main Activity")), LAUNCH_TIMEOUT)

        val challengeFound = device.findObject(By.textContains("Device Fragmentation"))
        assertTrue(challengeFound != null)
    }
}