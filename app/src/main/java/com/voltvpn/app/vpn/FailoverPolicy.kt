package com.voltvpn.app.vpn

/**
 * Selects the next provider profile after the active tunnel fails health checks.
 * A production implementation must keep the VPN lockdown/fail-closed while switching.
 */
class FailoverPolicy {
    fun nextProfile(profiles: List<ProviderProfile>, failedProfileId: String): ProviderProfile? {
        if (profiles.isEmpty()) return null
        val start = profiles.indexOfFirst { it.id == failedProfileId }.let { if (it < 0) 0 else it }
        return (1..profiles.size).asSequence()
            .map { profiles[(start + it) % profiles.size] }
            .firstOrNull { it.id != failedProfileId }
    }
}
