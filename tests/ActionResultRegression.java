package com.example.automation;

public final class ActionResultRegression {
    private static int cases;

    private static void expect(boolean success, String detail, ActionResult actual) {
        if (actual.success != success || !actual.message.contains(detail)) {
            throw new AssertionError("Unexpected outcome: " + actual.success + " " + actual.message);
        }
        cases++;
    }

    public static void main(String[] args) {
        expect(false, "No usable", ActionResult.location(null, null));
        expect(false, "No usable", ActionResult.location(12.0, null));
        expect(false, "No usable", ActionResult.location(Double.NaN, 0.0));
        expect(false, "No usable", ActionResult.location(91.0, 0.0));
        expect(true, "Last-known", ActionResult.location(0.0, 0.0));
        expect(true, "Last-known", ActionResult.location(-90.0, 180.0));
        expect(false, "timed out", ActionResult.waitForCondition(false, "observed", "timed out"));
        expect(true, "observed", ActionResult.waitForCondition(true, "observed", "timed out"));
        expect(false, "No ambient", ActionResult.light(null));
        expect(false, "No ambient", ActionResult.light(-1f));
        expect(false, "No ambient", ActionResult.light(Float.NaN));
        expect(true, "0.0 lux", ActionResult.light(0f));
        expect(true, "150.0 lux", ActionResult.light(150f));
        expect(false, "No proximity", ActionResult.proximity(null, null));
        expect(false, "No proximity", ActionResult.proximity(-1f, 5f));
        expect(false, "No proximity", ActionResult.proximity(0f, 0f));
        expect(true, "NEAR", ActionResult.proximity(0f, 5f));
        expect(true, "FAR", ActionResult.proximity(5f, 5f));
        System.out.println("ActionResult regression cases passed: " + cases);
    }
}
