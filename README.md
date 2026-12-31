# Wireless-share

A native Android phone + Wear OS companion application for proximity detection, device coordination, battery monitoring and configurable automation.

## Scope
- Android phone application
- Wear OS watch application
- Bluetooth Low Energy (BLE) proximity / connection awareness
- Phone-to-watch and watch-to-phone communication using Wearable Data Layer
- User-configurable automation rules and battery/charging status

No web dashboard, Flask server, or desktop application.

## Important charging behaviour
An app cannot make a watch begin wireless charging through Bluetooth. Charging requires a compatible physical charging puck/dock. Wireless-share can observe charging state and run software actions when charging starts or stops.

## Planned milestones
1. Establish phone and watch app modules.
2. Pairing, capability discovery and device connection status.
3. Reliable phone/watch messaging and settings sync.
4. Watch battery and charging-state monitoring.
5. User-configurable proximity and charging automation.
6. Permissions, background behaviour, tests and release builds.

## Requirements
- Android Studio with a recent Android SDK
- Android phone
- Wear OS smartwatch
- Google Play services / Wearable Data Layer for supported phone-watch messaging

See [docs/ROADMAP.md](docs/ROADMAP.md) and [docs/ARCHITECTURE.md](docs/ARCHITECTURE.md).
