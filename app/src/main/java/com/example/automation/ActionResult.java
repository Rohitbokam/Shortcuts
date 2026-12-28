package com.example.automation;

/** A result used by both Android actions and the platform-independent checks. */
public final class ActionResult {
    public final boolean success;
    public final String message;

    public ActionResult(boolean success, String message) {
        this.success = success;
        this.message = message;
    }

    public static ActionResult location(Double latitude, Double longitude) {
        if (latitude == null || longitude == null || !Double.isFinite(latitude)
                || !Double.isFinite(longitude) || Math.abs(latitude) > 90 || Math.abs(longitude) > 180) {
            return new ActionResult(false, "No usable last-known location. Check permissions or acquire a location first.");
        }
        return new ActionResult(true, "Last-known coordinates: Lat " + latitude + ", Lng " + longitude);
    }

    public static ActionResult waitForCondition(boolean observed, String detail, String timeoutDetail) {
        return observed ? new ActionResult(true, detail) : new ActionResult(false, timeoutDetail);
    }

    public static ActionResult light(Float lux) {
        if (lux == null || !Float.isFinite(lux) || lux < 0) {
            return new ActionResult(false, "No ambient light reading available.");
        }
        return new ActionResult(true, "Ambient light level is " + lux + " lux");
    }

    public static ActionResult proximity(Float distance, Float maxRange) {
        if (distance == null || maxRange == null || !Float.isFinite(distance)
                || !Float.isFinite(maxRange) || distance < 0 || maxRange <= 0) {
            return new ActionResult(false, "No proximity reading available.");
        }
        boolean isNear = distance < maxRange && distance < 5f;
        return new ActionResult(true, "Proximity sensor: " + (isNear ? "NEAR" : "FAR"));
    }
}
