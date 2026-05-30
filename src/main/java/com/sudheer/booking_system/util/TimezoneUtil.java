package com.sudheer.booking_system.util;

import java.time.ZoneId;
import java.time.ZonedDateTime;

public class TimezoneUtil {

    // convert UTC time to user timezone
    public static ZonedDateTime toUserTimeZone(ZonedDateTime time, String zone) {
        if (time == null) return null;
        return time.withZoneSameInstant(ZoneId.of(zone));
    }

    // convert any time to UTC (optional use)
    public static ZonedDateTime toUTC(ZonedDateTime time) {
        if (time == null) return null;
        return time.withZoneSameInstant(ZoneId.of("UTC"));
    }
}