# Development roadmap

## Phase 1 — Foundation
- [x] Create native phone and Wear OS modules
- [x] Establish app IDs and manifests
- [ ] Add Gradle wrapper and CI build
- [ ] Add automated unit/build checks

## Phase 2 — Device connection
- [ ] Discover connected Wear OS nodes
- [ ] Show paired/connected/disconnected state
- [ ] Handle permissions and Bluetooth state changes
- [ ] Recover cleanly after reconnect/reboot

## Phase 3 — Shared settings
- [ ] Define versioned settings model
- [ ] Sync settings with Wearable Data Layer
- [ ] Resolve conflicts and offline changes

## Phase 4 — Battery and automation
- [ ] Read watch battery level and charging state on watch
- [ ] Sync battery/charging state to phone
- [ ] Add configurable rules for connect/disconnect and charging events
- [ ] Add notifications and user-controlled actions

## Phase 5 — Reliability
- [ ] Background execution and battery optimisation review
- [ ] Tests on real phone/watch hardware
- [ ] Accessibility and UI polish
- [ ] Release signing and build documentation
