package com.example.spatialtennis.spatial.input

import org.junit.Assert.assertEquals
import org.junit.Test

class ControllerStatusTest {
    @Test
    fun `both hands are required for ready status`() {
        assertEquals(
            "Both controllers ready · Swing to hit",
            controllerStatusText("SUPPORTED", leftConnected = true, rightConnected = true),
        )
        assertEquals(
            "Right only · Stick: move / click: pause",
            controllerStatusText("SUPPORTED", leftConnected = false, rightConnected = true),
        )
        assertEquals(
            "Left only · Trigger: safe shot",
            controllerStatusText("SUPPORTED", leftConnected = true, rightConnected = false),
        )
    }
}
