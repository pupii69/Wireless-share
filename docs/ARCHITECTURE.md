# Architecture

Wireless-share consists of two installed Android applications:

- **phone** — settings, automation configuration, connection overview and notifications.
- **watch** — watch-side connection handling, battery/charging observation and watch actions.

## Communication
Use the Wear OS Data Layer API for phone/watch messages and synchronized data. Use connected-node state for companion availability. BLE scanning is not a reliable substitute for Wear OS pairing and should only be introduced for a clearly defined proximity feature, with runtime permissions and background restrictions respected.

## Charging
The watch app can observe its own battery/charging state using Android battery APIs. It cannot command a standard watch charging coil or dock to start charging. Any physical charging automation requires compatible charger hardware and a supported control interface.

## Safety and user control
Automation must be opt-in, visible, reversible and configurable on the phone. Never silently change system settings that require user confirmation or bypass Android permissions.
