package com.now.bar.recorder.domain.recording.provider

import com.now.bar.recorder.domain.recording.model.RecordingOutput

interface RecordingStorageProvider {
    suspend fun createRecordingOutput(): RecordingOutput

    suspend fun finalize(output: RecordingOutput) = Unit

    suspend fun delete(output: RecordingOutput)
}
