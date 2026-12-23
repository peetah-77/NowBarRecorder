package com.now.bar.recorder.di

import com.now.bar.recorder.core.audio.AudioRecorder
import com.now.bar.recorder.core.codec.AudioEncoder
import com.now.bar.recorder.core.codec.VideoEncoder
import com.now.bar.recorder.core.projection.ScreenCaptureManager
import com.now.bar.recorder.core.reflection.ReflectionProvider
import com.now.bar.recorder.core.reflection.ReflectionProviderImpl
import com.now.bar.recorder.domain.device.provider.PermissionChecker
import com.now.bar.recorder.domain.recording.provider.RecordingStorageProvider
import com.now.bar.recorder.framework.notification.RecordingNotificationManager
import com.now.bar.recorder.framework.launcher.LauncherIconManager
import com.now.bar.recorder.framework.permission.AndroidPermissionChecker
import com.now.bar.recorder.framework.privileged.core.infrastructure.lifecycle.RecyclerManager
import com.now.bar.recorder.framework.privileged.core.infrastructure.lifecycle.RecordingRootProcessSession
import com.now.bar.recorder.framework.privileged.core.infrastructure.lifecycle.PROCESS_HOOK_RECYCLER_MANAGER_QUALIFIER
import com.now.bar.recorder.framework.privileged.core.infrastructure.process.AppProcessTerminal
import com.now.bar.recorder.framework.privileged.core.infrastructure.recycler.AppProcessRecycler
import com.now.bar.recorder.framework.privileged.core.infrastructure.recycler.ProcessHookRecycler
import com.now.bar.recorder.framework.privileged.core.infrastructure.recycler.ShizukuHookRecycler
import com.now.bar.recorder.framework.privileged.provider.DeviceCapabilityProvider
import com.now.bar.recorder.framework.privileged.provider.DeviceCapabilityProviderImpl
import com.now.bar.recorder.framework.privileged.provider.PrivilegedOperationProvider
import com.now.bar.recorder.framework.storage.SafRecordingStorageProviderImpl
import org.koin.android.ext.koin.androidContext
import org.koin.dsl.module
import org.koin.core.qualifier.named

val coreModule = module {
    single<ReflectionProvider> { ReflectionProviderImpl() }
    single<PermissionChecker> { AndroidPermissionChecker(androidContext()) }
    single { LauncherIconManager(androidContext()) }
    factory { ScreenCaptureManager(androidContext()) }
    factory { RecordingNotificationManager(androidContext(), get()) }
    factory { AudioRecorder() }
    factory { AudioEncoder() }
    factory { params ->
        VideoEncoder(
            width = params[0],
            height = params[1],
            bitrate = params[2],
            frameRate = params[3],
            maxFpsToEncoder = params[4],
            mimeType = params[5],
            isHdrEnabled = params[6]
        )
    }
    single<RecordingStorageProvider> { SafRecordingStorageProviderImpl(androidContext(), get()) }
    single<DeviceCapabilityProvider> { DeviceCapabilityProviderImpl() }
    single {
        RecyclerManager<AppProcessTerminal, AppProcessRecycler> { terminal ->
            AppProcessRecycler(
                terminal
            )
        }
    }
    single(named(PROCESS_HOOK_RECYCLER_MANAGER_QUALIFIER)) {
        RecyclerManager<AppProcessTerminal, ProcessHookRecycler> { terminal ->
            ProcessHookRecycler(
                terminal = terminal,
                context = androidContext(),
                appProcessRecyclerManager = get()
            )
        }
    }
    single {
        RecordingRootProcessSession(get(named(PROCESS_HOOK_RECYCLER_MANAGER_QUALIFIER)))
    }
    single { ShizukuHookRecycler() }
    single { PrivilegedOperationProvider(androidContext(), get(), get(), get()) }
}
