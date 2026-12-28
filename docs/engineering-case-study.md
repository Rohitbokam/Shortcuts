# Engineering case study: honest automation results

## Product and baseline

Shortcuts is an Android workflow builder using Kotlin, Compose, Room and a
foreground automation service. The baseline inspected for this maintenance
pass was commit `d032c87`.

The executor stops a shortcut and writes a failed log if an action returns
`success = false`. But several hardware handlers returned success for missing
data or timeouts. A location action could report a fixed coordinate unrelated
to the device; missing light and proximity sensors returned invented defaults.
A shake/idle wait that timed out could allow the next step to run.

## Change

- The Android-independent `ActionResult` policy now rejects missing and invalid
  readings and unmet wait conditions. The existing action executor uses these
  decisions to stop and log failed chains.
- Real last-known coordinates (including 0,0) are still accepted and explicitly
  described as last-known. A genuine zero-lux reading is not treated as missing.
- Camera-preview UI and log copy explicitly identify a simulated image. This
  is not a new camera implementation. A failed JPEG save returns failure.
- A clean debug build uses Android's standard debug signing rather than requiring
  an untracked local debug keystore. The release signing configuration is unchanged.
- CI runs the platform-independent policy tests separately from the Android build
  and local tests. On success it uploads a debug APK and reports.

## Reproducibility

`bash tests/run.sh` exercises 18 cases against the same result-policy code the
Android executor calls: missing/invalid/location boundary values, observed and
timed-out events, missing/negative/NaN and valid light readings, and proximity
thresholds. These cases are deterministic; they do not emulate real sensors.
The CI workflow and its logs are the authoritative record of test outcomes.
At development time the available local runtime lacked `javac`, and the
Gradle distribution download was blocked by network access. No local Android
build is claimed. A successful hosted workflow, if present, establishes the
reported build/test stage only.

## Further work and ownership

This maintenance pass was produced with AI assistance; it is evidence of the
specific reviewed repository changes and reproducible checks, not a claim of
unaided development or prior deployment. No real-user counts are asserted.
Physical-device checks for sensor registration, service lifecycle, permission
denial, widget actions and persisted execution history remain outstanding.
The user can reproduce the safe walkthrough in the README before describing
it as device-tested. The synthetic camera preview and permission-dependent
audio/call/SMS features are not appropriate for an unattended demo.
