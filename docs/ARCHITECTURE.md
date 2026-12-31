# Architecture

Wireless-share consists of two native Android applications:

- **phone** — settings, connection overview, PowerShare prompts and latest watch status.
- **watch** — watch battery/charging observation and status reporting.

## Communication
Use the Wear OS Data Layer API. The watch sends a message at `/wireless-share/battery` containing three comma-separated values: battery percentage, charging boolean and wireless-charging boolean. The phone listener stores the latest status in private app preferences and broadcasts an in-app status update to the visible activity.

The first implementation reports battery changes while the watch app is in the foreground. A later milestone will add resilient background reporting and reconnection handling.

## Samsung Wireless PowerShare
The target combination is Samsung Galaxy Note20 Ultra + Galaxy Watch5. Samsung documents PowerShare compatibility for this hardware. No public third-party API has been verified for enabling or disabling the Note20 Ultra's PowerShare transmitter. The phone app's **Force Wireless PowerShare ON** setting therefore means automatic user prompting, not direct hardware activation.

The app must never report that PowerShare is enabled or charging unless the watch's battery broadcast confirms charging. A connected watch is not proof that wireless charging has started.

## Safety and user control
Automation is opt-in, visible and reversible. Do not silently change system settings, bypass Android permissions, or use undocumented privileged Samsung interfaces.
