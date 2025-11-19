package org.techmixer.brian.commons.ui

import android.os.Bundle
import androidx.activity.compose.setContent
import androidx.appcompat.app.AppCompatActivity
import androidx.compose.runtime.Composable
import kotlinx.coroutines.Job
import kotlinx.coroutines.cancel

abstract class BaseActivity<VM : BaseViewModel> : AppCompatActivity() {
    abstract val viewModel: VM

    private lateinit var fetchJob: Job

    @Composable
    abstract fun ActivityScreen()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent { ActivityScreen() }
        initState()
    }

    override fun onDestroy() {
        if (fetchJob.isActive) {
            fetchJob.cancel()
        }

        super.onDestroy()
    }

    open fun initState() {
        fetchJob = viewModel.fetchData()
        observeData()
    }

    open fun observeData() {}
}
