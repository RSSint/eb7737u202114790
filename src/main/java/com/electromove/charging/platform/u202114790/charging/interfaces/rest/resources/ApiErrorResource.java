package com.electromove.charging.platform.u202114790.charging.interfaces.rest.resources;

import java.time.Instant;

/**
 * Stable error response exposed by the REST API.
 *
 * @author RSSint
 */
public record ApiErrorResource(Instant timestamp, int status, String error, String message, String path) {
}
