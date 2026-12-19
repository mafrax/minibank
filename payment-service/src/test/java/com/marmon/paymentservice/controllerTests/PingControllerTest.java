package com.marmon.paymentservice.controllerTests;

import com.marmon.paymentservice.controller.PingController;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.Mockito;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.boot.SpringBootVersion;

import java.util.Map;

import static org.junit.jupiter.api.Assertions.assertEquals;

@ExtendWith(MockitoExtension.class)
public class PingControllerTest {

    @Mock
    private PingController pingController;

    @Test
    void PingTest() {
        Mockito.when(pingController.ping()).thenReturn(Map.of(
                "service", "account-service",
                "status", "UP",
                "java", Runtime.version().toString(),
                "springBoot", SpringBootVersion.getVersion()
        ));
        var answerBody = pingController.ping();
        assertEquals("UP", answerBody.get("status"));
    }

}
