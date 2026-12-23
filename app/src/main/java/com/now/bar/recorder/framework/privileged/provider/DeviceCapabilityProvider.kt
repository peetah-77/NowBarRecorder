package com.now.bar.recorder.framework.privileged.provider

import com.now.bar.recorder.framework.privileged.DeviceCapability
import com.now.bar.recorder.framework.privileged.Authorizer
import com.now.bar.recorder.framework.privileged.RootMode
import com.now.bar.recorder.framework.privileged.ShizukuMode
import kotlinx.coroutines.flow.StateFlow
import rikka.shizuku.Shizuku

interface DeviceCapabilityProvider {
    val rootModeFlow: StateFlow<RootMode>
    val shizukuModeFlow: StateFlow<ShizukuMode>
    val capabilityFlow: StateFlow<DeviceCapability>

    fun current(): DeviceCapability
    fun refreshPrivilegeStatus()
    suspend fun refreshAuthorizerStatus(authorizer: Authorizer): Boolean
    fun requestShizukuPermission(requestCode: Int)
    fun addShizukuPermissionResultListener(listener: Shizuku.OnRequestPermissionResultListener)
    fun removeShizukuPermissionResultListener(listener: Shizuku.OnRequestPermissionResultListener)
}
