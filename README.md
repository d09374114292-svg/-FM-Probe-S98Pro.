# FM Probe S98 Pro

A small Android diagnostic app for the Doogee S98 Pro (Android 12).

It reports device identity, public Android FM-related feature flags, visible installed package names containing "fm" or "radio", connected audio devices, and visible USB devices.

**This is a diagnostic probe only.** It does not enable the FM receiver, bypass Android permissions, require root, transmit radio signals, or prove that an internal antenna exists.

## Build

GitHub Actions builds a debug APK on every push to the default branch. Open the repository's **Actions** tab and download the artifact named **FM-Probe-debug** from the latest successful run.
