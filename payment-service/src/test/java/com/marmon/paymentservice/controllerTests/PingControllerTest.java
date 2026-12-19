package com.marmon.paymentservice.controllerTests;

import com.marmon.paymentservice.controller.PingController;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class PingControllerTest {

    @Test
    void pingReportsUp() {
        var body = new PingController().ping();

        assertEquals("UP", body.get("status"));
        assertEquals("account-service", body.get("service"));
        assertEquals(Runtime.version().toString(), body.get("java"));
    }
}
