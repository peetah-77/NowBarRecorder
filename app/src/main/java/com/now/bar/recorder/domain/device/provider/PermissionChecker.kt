package com.now.bar.recorder.domain.device.provider

import com.now.bar.recorder.domain.device.model.PermissionType

interface PermissionChecker {
    fun hasPermission(type: PermissionType): Boolean
}
