package edu.wgu.d387_sample_code.rest;

import java.time.LocalDateTime;
import java.time.ZoneId;
import java.time.ZonedDateTime;
import java.time.format.DateTimeFormatter;

public class TimeZoneConverter {
    public static String convertTimeZone(ZonedDateTime time, String timeZone){
        ZoneId zoneId = ZoneId.of(timeZone);
        return time.withZoneSameInstant(zoneId).format(DateTimeFormatter.ofPattern("hh:mm a v"));
    }
}
