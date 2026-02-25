package com.safeway.websocket;

import com.safeway.dto.LocationDTO;
import org.springframework.messaging.handler.annotation.MessageMapping;
import org.springframework.messaging.handler.annotation.SendTo;
import org.springframework.stereotype.Controller;

@Controller
public class LocationSocketController {

    // Driver sends location to backend
    // Frontend subscribes to /topic/location
    @MessageMapping("/location")
    @SendTo("/topic/location")
    public LocationDTO broadcastLocation(LocationDTO locationDTO) {
        return locationDTO;
    }
}
