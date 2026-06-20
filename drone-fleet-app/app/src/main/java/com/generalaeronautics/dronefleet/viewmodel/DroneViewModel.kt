package com.generalaeronautics.dronefleet.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.asLiveData
import androidx.lifecycle.viewModelScope
import com.generalaeronautics.dronefleet.model.Drone
import com.generalaeronautics.dronefleet.repository.DroneRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class DroneViewModel(private val repository: DroneRepository) : ViewModel() {

    private val _droneList = MutableStateFlow<List<Drone>>(emptyList())
    val droneList: StateFlow<List<Drone>> = _droneList.asStateFlow()

    private val _filteredDroneList = MutableStateFlow<List<Drone>>(emptyList())
    val filteredDroneList: StateFlow<List<Drone>> = _filteredDroneList.asStateFlow()

    private val _searchQuery = MutableStateFlow("")
    val searchQuery: StateFlow<String> = _searchQuery.asStateFlow()

    private val _selectedStatus = MutableStateFlow<String?>(null)
    val selectedStatus: StateFlow<String?> = _selectedStatus.asStateFlow()

    private val _sortBy = MutableStateFlow<SortBy>(SortBy.NONE)
    val sortBy: StateFlow<SortBy> = _sortBy.asStateFlow()

    private val _isLoading = MutableStateFlow(false)
    val isLoading: StateFlow<Boolean> = _isLoading.asStateFlow()

    private val _errorMessage = MutableStateFlow<String?>(null)
    val errorMessage: StateFlow<String?> = _errorMessage.asStateFlow()

    init {
        loadDrones()
    }

    private fun loadDrones() {
        viewModelScope.launch {
            _isLoading.value = true
            try {
                repository.getInitialDroneList().collect { drones ->
                    _droneList.value = drones
                    applyFiltersAndSort()
                    _errorMessage.value = null
                }
            } catch (e: Exception) {
                _errorMessage.value = "Failed to load drones: ${e.message}"
            } finally {
                _isLoading.value = false
            }
        }
    }

    fun onSearchQueryChanged(query: String) {
        _searchQuery.value = query
        if (query.isEmpty()) {
            applyFiltersAndSort()
        } else {
            viewModelScope.launch {
                repository.searchDrones(query).collect { results ->
                    _filteredDroneList.value = results
                    applyFiltersAndSort()
                }
            }
        }
    }

    fun onStatusFilterChanged(status: String?) {
        _selectedStatus.value = status
        applyFiltersAndSort()
    }

    fun onSortByChanged(sortBy: SortBy) {
        _sortBy.value = sortBy
        applyFiltersAndSort()
    }

    fun refreshDrones() {
        loadDrones()
    }

    private fun applyFiltersAndSort() {
        var drones = if (_searchQuery.value.isEmpty()) {
            _droneList.value
        } else {
            _filteredDroneList.value
        }

        // Apply status filter
        if (_selectedStatus.value != null) {
            drones = drones.filter { it.status.equals(_selectedStatus.value, ignoreCase = true) }
        }

        // Apply sorting
        drones = when (_sortBy.value) {
            SortBy.BATTERY_HIGH_TO_LOW -> drones.sortedByDescending { it.battery }
            SortBy.BATTERY_LOW_TO_HIGH -> drones.sortedBy { it.battery }
            SortBy.NONE -> drones
        }

        _filteredDroneList.value = drones
    }
}

enum class SortBy {
    NONE, BATTERY_HIGH_TO_LOW, BATTERY_LOW_TO_HIGH
}

class DroneViewModelFactory(private val repository: DroneRepository) : ViewModelProvider.Factory {
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        if (modelClass.isAssignableFrom(DroneViewModel::class.java)) {
            @Suppress("UNCHECKED_CAST")
            return DroneViewModel(repository) as T
        }
        throw IllegalArgumentException("Unknown ViewModel class")
    }
}
