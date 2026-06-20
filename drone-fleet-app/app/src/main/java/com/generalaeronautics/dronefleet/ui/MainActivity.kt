package com.generalaeronautics.dronefleet.ui

import android.os.Bundle
import android.text.Editable
import android.text.TextWatcher
import android.view.View
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.widget.PopupMenu
import androidx.core.content.ContextCompat
import androidx.lifecycle.lifecycleScope
import androidx.recyclerview.widget.LinearLayoutManager
import com.generalaeronautics.dronefleet.R
import com.generalaeronautics.dronefleet.adapter.DroneAdapter
import com.generalaeronautics.dronefleet.databinding.ActivityMainBinding
import com.generalaeronautics.dronefleet.db.DroneDatabase
import com.generalaeronautics.dronefleet.model.Drone
import com.generalaeronautics.dronefleet.repository.DroneRepository
import com.generalaeronautics.dronefleet.viewmodel.DroneViewModel
import com.generalaeronautics.dronefleet.viewmodel.DroneViewModelFactory
import com.generalaeronautics.dronefleet.viewmodel.SortBy
import kotlinx.coroutines.launch

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding
    private lateinit var droneAdapter: DroneAdapter
    private val viewModel: DroneViewModel by viewModels {
        val database = DroneDatabase.getDatabase(applicationContext)
        val repository = DroneRepository(database.droneDao())
        DroneViewModelFactory(repository)
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        setupUI()
        setupObservers()
    }

    private fun setupUI() {
        // Setup RecyclerView
        droneAdapter = DroneAdapter { drone ->
            navigateToDroneDetail(drone)
        }

        binding.rvDroneList.apply {
            adapter = droneAdapter
            layoutManager = LinearLayoutManager(this@MainActivity)
        }

        // Setup Search
        binding.etSearchDrone.addTextChangedListener(object : TextWatcher {
            override fun beforeTextChanged(s: CharSequence?, start: Int, count: Int, after: Int) {}

            override fun onTextChanged(s: CharSequence?, start: Int, before: Int, count: Int) {
                viewModel.onSearchQueryChanged(s?.toString() ?: "")
            }

            override fun afterTextChanged(s: Editable?) {}
        })

        // Setup Filter Button
        binding.btnFilter.setOnClickListener {
            showFilterMenu()
        }

        // Setup Sort Button
        binding.btnSort.setOnClickListener {
            showSortMenu()
        }

        // Setup Refresh
        binding.swipeRefresh.setOnRefreshListener {
            viewModel.refreshDrones()
        }

        // Setup Clear Filters Button
        binding.btnClearFilters.setOnClickListener {
            binding.etSearchDrone.text.clear()
            viewModel.onStatusFilterChanged(null)
            viewModel.onSortByChanged(SortBy.NONE)
            updateFilterChips()
        }
    }

    private fun setupObservers() {
        lifecycleScope.launch {
            viewModel.filteredDroneList.collect { drones ->
                if (drones.isEmpty() && viewModel.searchQuery.value.isNotEmpty()) {
                    binding.tvEmptyState.text = "No drones found"
                    binding.tvEmptyState.visibility = View.VISIBLE
                    binding.rvDroneList.visibility = View.GONE
                } else if (drones.isEmpty()) {
                    binding.tvEmptyState.text = "No drones available"
                    binding.tvEmptyState.visibility = View.VISIBLE
                    binding.rvDroneList.visibility = View.GONE
                } else {
                    binding.tvEmptyState.visibility = View.GONE
                    binding.rvDroneList.visibility = View.VISIBLE
                    droneAdapter.submitList(drones)
                }
            }
        }

        lifecycleScope.launch {
            viewModel.isLoading.collect { isLoading ->
                binding.swipeRefresh.isRefreshing = isLoading
            }
        }

        lifecycleScope.launch {
            viewModel.errorMessage.collect { error ->
                error?.let {
                    binding.tvEmptyState.text = it
                    binding.tvEmptyState.visibility = View.VISIBLE
                }
            }
        }
    }

    private fun showFilterMenu() {
        val menu = PopupMenu(this, binding.btnFilter)
        menu.menuInflater.inflate(R.menu.menu_filter, menu.menu)

        menu.setOnMenuItemClickListener { menuItem ->
            val status = when (menuItem.itemId) {
                R.id.flying -> "Flying"
                R.id.idle -> "Idle"
                R.id.charging -> "Charging"
                R.id.all -> null
                else -> return@setOnMenuItemClickListener false
            }
            viewModel.onStatusFilterChanged(status)
            updateFilterChips()
            true
        }
        menu.show()
    }

    private fun showSortMenu() {
        val menu = PopupMenu(this, binding.btnSort)
        menu.menuInflater.inflate(R.menu.menu_sort, menu.menu)

        menu.setOnMenuItemClickListener { menuItem ->
            val sortBy = when (menuItem.itemId) {
                R.id.high_to_low -> SortBy.BATTERY_HIGH_TO_LOW
                R.id.low_to_high -> SortBy.BATTERY_LOW_TO_HIGH
                R.id.none -> SortBy.NONE
                else -> return@setOnMenuItemClickListener false
            }
            viewModel.onSortByChanged(sortBy)
            updateFilterChips()
            true
        }
        menu.show()
    }

    private fun updateFilterChips() {
        val filterText = mutableListOf<String>()
        
        viewModel.selectedStatus.value?.let {
            filterText.add("Status: $it")
        }

        val sortText = when (viewModel.sortBy.value) {
            SortBy.BATTERY_HIGH_TO_LOW -> "Sort: High to Low"
            SortBy.BATTERY_LOW_TO_HIGH -> "Sort: Low to High"
            SortBy.NONE -> null
        }
        sortText?.let { filterText.add(it) }

        binding.tvActiveFilters.text = if (filterText.isEmpty()) "No filters" else filterText.joinToString(" | ")
    }

    private fun navigateToDroneDetail(drone: Drone) {
        val intent = android.content.Intent(this, DroneDetailActivity::class.java).apply {
            putExtra("drone_id", drone.droneId)
            putExtra("drone_name", drone.droneName)
            putExtra("battery", drone.battery)
            putExtra("status", drone.status)
            putExtra("location", drone.location)
            putExtra("altitude", drone.altitude)
            putExtra("speed", drone.speed)
            putExtra("last_updated", drone.lastUpdated)
        }
        startActivity(intent)
    }
}
