package org.techmixer.brian.presentation.sample.screen.main.activity

import androidx.activity.viewModels
import androidx.compose.runtime.Composable
import dagger.hilt.android.AndroidEntryPoint
import org.techmixer.brian.commons.ui.base.BaseActivity
import org.techmixer.brian.presentation.sample.screen.main.screen.Main2ActivityScreen
import org.techmixer.brian.presentation.sample.screen.main.viewModel.MainViewModel
import org.techmixer.brian.commons.ui.theme.FeatureDeliverySeminarTheme

@AndroidEntryPoint
class MainActivity: BaseActivity<MainViewModel>() {
    override val viewModel: MainViewModel by viewModels()

    @Composable
    override fun ActivityScreen() {
        FeatureDeliverySeminarTheme {
            Main2ActivityScreen()
        }
    }
}
