package edu.wgu.d387_sample_code.rest;

import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.time.LocalDateTime;
import java.time.ZoneId;
import java.time.ZonedDateTime;

@CrossOrigin
@RestController
public class TimeZoneController {

    @GetMapping("/presentation")
    public String[] getTimeZoneForPresentation(){
        String[] times = {"","",""};
        LocalDateTime et_time = LocalDateTime.of(2025, 10, 11, 12, 30);
        ZonedDateTime time = ZonedDateTime.of(et_time, ZoneId.of("America/New_York"));
        times[0] = TimeZoneConverter.convertTimeZone(time, "America/New_York");
        times[1] = TimeZoneConverter.convertTimeZone(time, "America/Denver");
        times[2] = TimeZoneConverter.convertTimeZone(time, "UTC");
        return times;
    }
}
