package com.cengza.menjin.model;

import java.time.Instant;

public record DeviceEvent(Long deviceId, String action, Instant ts, String userId, String extra) { }

