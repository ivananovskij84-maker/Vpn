# VOLT VPN

Native Android VPN client starter (Kotlin + Jetpack Compose), designed for provider-supplied WireGuard and Xray profiles.

## Current status
This is the initial Android application scaffold. It includes a dark Compose UI, a VPN service shell, profile-import entry points, and an engine/failover architecture boundary. **It does not establish a VPN connection yet**: real WireGuard/Xray runtime adapters and provider configuration must be integrated and tested before the app can be used as a VPN.

## Requirements
- Android Studio (current stable)
- JDK 17
- Android SDK 35

## Open
Open this repository in Android Studio and let Gradle sync.

## Provider setup needed
To make both engines operational, provide the VPN provider's supported protocol and sample connection profiles:
- WireGuard: a redacted `.conf` file (remove private key and any account identifiers before sharing)
- Xray: a redacted `vless://`, `vmess://`, or provider JSON profile (remove UUID/password/token and personal identifiers)

Do not commit private keys, UUIDs, passwords, subscription URLs, or provider tokens to GitHub. Import them locally or use Android Keystore-backed storage in a later integration.

## Failover design
The connection manager should only switch after tunnel-level health checks fail, not merely because an ICMP ping is blocked. During a switch it must prevent traffic from escaping outside the VPN (fail-closed behavior), then confirm the replacement tunnel before reporting connected.
