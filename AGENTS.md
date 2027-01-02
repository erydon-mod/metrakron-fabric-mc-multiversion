# ERYDON Metrakron project instructions

## Scope

- This is the authoritative standalone ERYDON Metrakron source root.
- Mod id: `metrakron`; outer bundle id: `metrakron_bundle`; package:
  `com.oliver.metrakron`.
- Target: client-side Fabric with exact adapters for Minecraft 1.18.2, 1.19.2,
  1.19.4, 1.20.1, 1.20.4, 1.20.6, 1.21.1, 1.21.4, 1.21.8, 1.21.11, 26.1.2,
  26.2, 26.3, and 26.4.1. Do not advertise or broaden a target until its adapter compiles,
  tests, and passes the universal audit.
- Adapters use Java 17 through 1.20.4, Java 21 from 1.20.6 through 1.21.11,
  and Java 25 for 26.1.2 through 26.4.1. Run Gradle itself on JDK 25.
- Fabric Loader minima follow the selected Fabric API: 0.16.10 through 1.21.4,
  0.16.13 for 1.21.8, 0.17.3 for 1.21.11, 0.18.4 for 26.1.2,
  0.19.3 for 26.2 and 26.3, and 0.20.0 for 26.4.1. The classless outer bundle must
  retain the lowest common minimum, 0.16.10.
- The published artifact is one classless deterministic outer JAR containing
  exact, pairwise-disjoint nested adapters. Never merge their class trees.
- Metrakron must not depend on the ERYDON mod. Its selected ERYDON visual assets
  are local, attributed copies with their own licence records.
- Keep routine development and isolated smoke tests out of the protected
  CurseForge profile. Use the delivery rules below for requested test JARs.

## Timing contract

- Use a monotonic clock owned by Metrakron.
- Never read Minecraft's percentage, progress-bar position, elapsed time,
  estimated time, or time-remaining values.
- Loading lifecycle stages may be observed only to keep the overlay visible and
  decide when Metrakron's own measurement ends.
- An instance or save with no prior measurement shows a learning count-up.
  Later loads count down from the average of up to the latest three completed
  measurements. Once a learned countdown is exceeded, show relearning with live
  overtime.
- Retain only the latest three completed measurements for each key. Never add a
  cancelled or incomplete load to the history.
- On Windows, macOS, and Linux/X11, presentation may use a per-launch child
  process so the visible timer continues when Minecraft's window thread is
  unresponsive. Linux/Wayland and desktops without the required Java AWT window
  support must fall back honestly to the in-game panel. The helper must remain
  presentation-only, use Metrakron's own monotonic clock, exit with Minecraft,
  and never become a service, launcher hook, or pre-launch timer.
- Keep recording the exact mod/resource/settings fingerprint for diagnostics,
  but carry the latest startup runs across profile changes in the same game
  instance. Carry world runs across profile changes only for the same save.

## Working style

- Keep the interface simple, readable, and ERYDON-like: compact upper-left
  placement, original stone colours without a tint or colour wash, and
  dimensional bronze or silver trim. Use the selected font consistently,
  with distinct classical, sans-serif, and monospaced choices and tabular timer digits.
  Keep pale Glacium as the default; do not exclude veined stones. Select light
  or dark text automatically and use a contrasting drop shadow for legibility.
- Keep `en_us`, `de_de`, and `es_es` player text aligned.
- Keep the exact Minecraft, Java, Fabric Loader, and Fabric API matrix
  synchronized across `settings.gradle`, `stonecutter.properties.toml`,
  `stonecutter.gradle`, and `tools/audit_universal.py`. Keep the adapter count
  in `tools/VerifySharedAssets.java` and Mod Menu versions in `build.gradle` aligned.
- Use `gradlew.bat checkAdapters` for routine validation; it must not package
  release or test JARs.
- Do not run `universalJar`, `auditUniversalJar`, adapter packaging tasks, or
  create a test JAR unless Oliver explicitly asks for a JAR, release, or
  universal-package deliverable.
- When packaging is authorised, run `auditUniversalJar` once to build and
  audit the universal JAR. Verify any installed copy against its SHA-256.
- Use the isolated smoke clients for representative runtime checks. They must
  preserve the full production candidate list, replace only the selected
  adapter with its development-mapped equivalent, and run at that adapter's
  declared Loader floor. They do not replace the production-JAR audit.
- Keep build output, run folders, logs, saves, caches, and IntelliJ files out of
  Git.

## Mod versions and test JARs

Use exactly three numeric parts (`n.n.x`) for all mod versions, including tests. Never add a fourth number. Normally increment only the third (patch) number for a new version. Bump the patch once per push of new mod commits unless the owner specifies otherwise. A bump already included in that work counts.

For requested builds on the owner’s PC, use the local Collection guide for paths and checks. Routine validation and CI leave the live profile alone.

1. Check the universal bundle’s ID, version, Minecraft target and dependencies. Archive every verified new JAR in `Erydon Files/JARs/metrakron`. Preserve the outgoing JAR there before replacement. Verify each copy by SHA-256 and never overwrite a different build.
2. Install compatible test builds in CurseForge `1.20.1 v3/mods` by default with Minecraft closed, unless the owner requests a build only or another destination. Preserve other mods, worlds, settings and packs.
3. For installs, confirm exactly one active copy. Verify the archive and any installed copy against the build’s SHA-256. Then remove this task’s staging files and duplicate JARs in `build/libs`. Keep dependencies and unrelated outputs.

Set `mod.version` in `stonecutter.properties.toml`. Deliver only the audited universal bundle containing the 1.20.1 adapter. Never install a loose adapter.
