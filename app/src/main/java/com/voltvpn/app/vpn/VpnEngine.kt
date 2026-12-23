package com.voltvpn.app.vpn

enum class EngineType { WIREGUARD, XRAY }

data class ProviderProfile(
    val id: String,
    val name: String,
    val engine: EngineType,
    val endpointLabel: String,
    val configReference: String
)

interface VpnEngine {
    val type: EngineType
    suspend fun validate(profile: ProviderProfile): Result<Unit>
    suspend fun connect(profile: ProviderProfile): Result<Unit>
    suspend fun disconnect(): Result<Unit>
    suspend fun isHealthy(): Boolean
}

/**
 * Runtime adapters must be backed by the provider-compatible WireGuard/Xray core.
 * Do not report a tunnel as connected until the engine confirms it is active.
 */
class EngineNotIntegrated(override val type: EngineType) : VpnEngine {
    override suspend fun validate(profile: ProviderProfile) =
        Result.failure<Unit>(UnsupportedOperationException("$type runtime is not integrated"))

    override suspend fun connect(profile: ProviderProfile) =
        Result.failure<Unit>(UnsupportedOperationException("$type runtime is not integrated"))

    override suspend fun disconnect() = Result.success(Unit)
    override suspend fun isHealthy() = false
}
