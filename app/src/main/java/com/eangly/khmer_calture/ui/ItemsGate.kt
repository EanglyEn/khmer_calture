package com.eangly.khmer_calture.ui

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.CloudOff
import androidx.compose.material.icons.rounded.Refresh
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.lifecycle.ViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewModelScope
import com.eangly.khmer_calture.R
import com.eangly.khmer_calture.data.repository.KhmerCultureRepository
import com.eangly.khmer_calture.ui.components.KhmerBackground
import com.eangly.khmer_calture.ui.home.HomeSkeleton
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

enum class ItemsLoad { LOADING, READY, FAILED }

/** Loads the items from the API once at startup; [retry] tries again after a failure. */
@HiltViewModel
class ItemsGateViewModel @Inject constructor(
    private val repository: KhmerCultureRepository,
) : ViewModel() {

    private val _state = MutableStateFlow(ItemsLoad.LOADING)
    val state: StateFlow<ItemsLoad> = _state.asStateFlow()

    init {
        retry()
    }

    fun retry() {
        _state.value = ItemsLoad.LOADING
        viewModelScope.launch {
            _state.value = if (repository.load()) ItemsLoad.READY else ItemsLoad.FAILED
        }
    }
}

/**
 * Shows [content] once the items are loaded from the API, a skeleton of the Home screen while
 * they load, and [LoadErrorView] when they can't be loaded. Screens can then assume the items
 * are there.
 */
@Composable
fun ItemsGate(
    viewModel: ItemsGateViewModel = hiltViewModel(),
    content: @Composable () -> Unit,
) {
    val state by viewModel.state.collectAsStateWithLifecycle()
    if (state == ItemsLoad.READY) {
        content()
        return
    }
    Box(Modifier.fillMaxSize()) {
        KhmerBackground()
        when (state) {
            ItemsLoad.FAILED -> LoadErrorView(onRetry = viewModel::retry)
            else -> HomeSkeleton()
        }
    }
}

/** Says the items couldn't be loaded, with a button to try again. */
@Composable
fun LoadErrorView(onRetry: () -> Unit, modifier: Modifier = Modifier) {
    val colors = MaterialTheme.colorScheme
    Column(
        modifier = modifier.fillMaxSize().padding(32.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp, Alignment.CenterVertically),
        horizontalAlignment = Alignment.CenterHorizontally,
    ) {
        Icon(Icons.Outlined.CloudOff, contentDescription = null, tint = colors.primary, modifier = Modifier.size(56.dp))
        Text(
            stringResource(R.string.items_load_error),
            style = MaterialTheme.typography.bodyLarge,
            color = colors.onSurfaceVariant,
            textAlign = TextAlign.Center,
        )
        Button(onClick = onRetry, contentPadding = ButtonDefaults.ButtonWithIconContentPadding) {
            Icon(Icons.Rounded.Refresh, contentDescription = null, modifier = Modifier.size(ButtonDefaults.IconSize))
            Text(stringResource(R.string.items_retry), modifier = Modifier.padding(start = ButtonDefaults.IconSpacing))
        }
    }
}
