# Development roadmap

## Phase 1 — Foundation
- [x] Create native phone and Wear OS modules
- [x] Establish app IDs and manifests
- [x] Align Java and Kotlin compiler targets
- [ ] Add Gradle wrapper
- [ ] Confirm CI build succeeds

## Phase 2 — Device connection
- [x] Query connected Wear OS nodes from the phone
- [x] Receive watch peer connection and disconnection events
- [ ] Show robust paired/connected/disconnected state across process restarts
- [ ] Handle Bluetooth permission denial and adapter state changes
- [ ] Recover cleanly after reconnect/reboot

## Phase 3 — Shared settings
- [x] Add persistent phone-side Force Wireless PowerShare ON setting
- [x] Prompt user to enable PowerShare when watch is connected
- [ ] Sync user settings to the watch
- [ ] Add configurable battery threshold and quiet hours

## Phase 4 — Battery and automation
- [x] Read watch battery level and charging state while app is foregrounded
- [x] Send watch battery/charging state to phone over Wearable Data Layer
- [x] Display latest watch battery/charging state on phone
- [ ] Add reliable background battery reporting
- [ ] Add notifications for charging started, stopped and target reached

## Phase 5 — Reliability and release
- [ ] Add unit and instrumentation tests
- [ ] Test on Galaxy Note20 Ultra and Galaxy Watch5 hardware
- [ ] Review background execution and battery optimisation
- [ ] Add Gradle wrapper and release build documentation
- [ ] Verify signed release APKs
