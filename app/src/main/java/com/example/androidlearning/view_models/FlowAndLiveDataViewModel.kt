package com.example.androidlearning.view_models

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.liveData
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.FlowPreview
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharedFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asSharedFlow
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.flow.debounce
import kotlinx.coroutines.flow.distinctUntilChanged
import kotlinx.coroutines.flow.flatMapLatest
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.flow.flowOn
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

class FlowAndLiveDataViewModel : ViewModel() {
    private val _liveDataCount: MutableLiveData<Int> = MutableLiveData(0)
    val getLiveData: LiveData<Int> = _liveDataCount
    private val _searchQuery: MutableStateFlow<String> = MutableStateFlow("")
    private val _events = MutableSharedFlow<String>()
    val events: SharedFlow<String> = _events.asSharedFlow()

    @OptIn(FlowPreview::class, ExperimentalCoroutinesApi::class)
    val searchResult: StateFlow<String> = _searchQuery
        .debounce(300)
        .distinctUntilChanged()
        .flatMapLatest { query ->
            flow {
                if (query.isBlank()) {
                    emit("StateFlow : Type to search...")
                } else {
                    emit("Searching '$query'...")
                    delay(500)
                    emit("Result for '$query'")
                }
            }.flowOn(Dispatchers.IO)
        }
        .catch { emit("Error: ${it.message}") }
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5_000),
            initialValue = "StateFlow : Type to search..."
        )

    fun onSearchChanged(query: String) {
        _searchQuery.value = query
    }

    fun incrementLiveDataCount() {
        val next = (_liveDataCount.value ?: 0) + 1
        _liveDataCount.value = next
        viewModelScope.launch {
            _events.emit("Incremented to $next")
        }
    }
}