package com.example.androidlearning.activities

import android.os.Bundle
import android.util.Log
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.lifecycleScope
import androidx.lifecycle.repeatOnLifecycle
import androidx.work.BackoffPolicy
import androidx.work.Constraints
import androidx.work.ExistingWorkPolicy
import androidx.work.NetworkType
import androidx.work.OneTimeWorkRequestBuilder
import androidx.work.WorkInfo
import androidx.work.WorkManager
import androidx.work.WorkRequest
import androidx.work.workDataOf
import com.example.androidlearning.base.BaseActivity
import com.example.androidlearning.databinding.ActivityWorkManagerBinding
import com.example.androidlearning.work_manager.SyncWorker
import kotlinx.coroutines.launch
import java.util.concurrent.TimeUnit

class WorkManagerActivity :
    BaseActivity<ActivityWorkManagerBinding>(ActivityWorkManagerBinding::inflate) {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        scheduleWork()
    }

    private fun scheduleWork() {
        val constraints = Constraints.Builder()
            .setRequiredNetworkType(NetworkType.CONNECTED) // also try UNMETERED, setRequiresCharging(true)
            .build()

        val workRequest = OneTimeWorkRequestBuilder<SyncWorker>()
            .setInputData(workDataOf("TASK_NAME" to "Notes Backup"))
            .setConstraints(constraints)
            .setBackoffCriteria(
                BackoffPolicy.EXPONENTIAL,
                WorkRequest.MIN_BACKOFF_MILLIS,
                TimeUnit.MILLISECONDS
            )
            .build()

        val workManager = WorkManager.getInstance(this)
        workManager.enqueueUniqueWork(
            "notes_backup_work",
            ExistingWorkPolicy.KEEP, // KEEP, REPLACE, or APPEND
            workRequest
        )

        lifecycleScope.launch {
            repeatOnLifecycle(Lifecycle.State.STARTED) {
                workManager.getWorkInfoByIdFlow(workRequest.id).collect { workInfo ->
                    when (workInfo?.state) {
                        WorkInfo.State.ENQUEUED -> Log.d("WM", "Waiting for constraints...")
                        WorkInfo.State.RUNNING -> Log.d("WM", "Running...")
                        WorkInfo.State.SUCCEEDED -> {
                            val msg = workInfo.outputData.getString("RESULT_MSG")
                            binding.tvStatus.text = msg
                        }

                        WorkInfo.State.FAILED -> binding.tvStatus.text = "Failed"
                        else -> Unit
                    }
                }
            }
        }
    }
}