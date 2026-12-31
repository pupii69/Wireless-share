# Wireless-share

A native Android phone + Wear OS companion application for device coordination, watch battery monitoring and configurable Wireless PowerShare assistance.

## Scope
- Android phone application (Samsung Galaxy Note20 Ultra target device)
- Wear OS watch application (Galaxy Watch5 target device)
- Phone-to-watch communication using the Wear OS Data Layer
- Watch battery and charging-state reporting while the watch app is open
- Phone-side configurable PowerShare prompt setting

No web dashboard, Flask server, or desktop application.

## Wireless PowerShare limitation
The Galaxy Note20 Ultra supports Samsung Wireless PowerShare and Samsung lists the Galaxy Watch5 as compatible. However, Wireless-share has no verified public API to switch the phone's PowerShare transmitter on directly. The **Force Wireless PowerShare ON** setting therefore prompts the user to enable it from Quick Settings; it does not claim to bypass Samsung's system controls.

## Current implementation
- Phone UI with a persistent Force Wireless PowerShare ON setting.
- Prompt notification when the watch is connected and the setting is enabled.
- Watch battery percentage, charging state and wireless-charging state sent to the phone while the watch app is in the foreground.
- Phone displays the latest received watch battery state.

## Build
Open the project in Android Studio with JDK 17 and Android SDK 35. The GitHub Actions workflow builds both debug APKs with Gradle.

See [docs/ROADMAP.md](docs/ROADMAP.md) and [docs/ARCHITECTURE.md](docs/ARCHITECTURE.md).
