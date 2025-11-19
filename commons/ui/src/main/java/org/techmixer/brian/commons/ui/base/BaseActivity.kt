package org.techmixer.brian.commons.ui.base

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.runtime.Composable
import kotlinx.coroutines.Job

abstract class BaseActivity<VM : BaseViewModel> : ComponentActivity() {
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
