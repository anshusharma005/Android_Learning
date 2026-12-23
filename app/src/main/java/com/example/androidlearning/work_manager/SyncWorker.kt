package com.example.androidlearning.work_manager

import android.content.Context
import android.util.Log
import androidx.work.CoroutineWorker
import androidx.work.WorkerParameters
import androidx.work.workDataOf
import kotlinx.coroutines.delay

class SyncWorker(
    appContext: Context,
    params: WorkerParameters
) : CoroutineWorker(appContext, params) {

    override suspend fun doWork(): Result {
        val taskName = inputData.getString("TASK_NAME") ?: "Sync"
        Log.d("SyncWorker", "Starting $taskName...")

        delay(3_000) // simulate upload/sync work

        val output = workDataOf("RESULT_MSG" to "$taskName completed!")
        return Result.success(output) // or Result.retry() / Result.failure()
    }
}