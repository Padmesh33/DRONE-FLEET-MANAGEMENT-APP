package com.generalaeronautics.dronefleet.adapter

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.core.content.ContextCompat
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.generalaeronautics.dronefleet.R
import com.generalaeronautics.dronefleet.databinding.ItemDroneBinding
import com.generalaeronautics.dronefleet.model.BatteryStatus
import com.generalaeronautics.dronefleet.model.Drone

class DroneAdapter(private val onDroneClick: (Drone) -> Unit) :
    ListAdapter<Drone, DroneAdapter.DroneViewHolder>(DroneDiffCallback()) {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): DroneViewHolder {
        val binding = ItemDroneBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return DroneViewHolder(binding, onDroneClick)
    }

    override fun onBindViewHolder(holder: DroneViewHolder, position: Int) {
        holder.bind(getItem(position))
    }

    class DroneViewHolder(
        private val binding: ItemDroneBinding,
        private val onDroneClick: (Drone) -> Unit
    ) : RecyclerView.ViewHolder(binding.root) {
        fun bind(drone: Drone) {
            binding.apply {
                tvDroneId.text = "ID: ${drone.droneId}"
                tvDroneName.text = drone.droneName
                tvStatus.text = "Status: ${drone.status}"
                tvLocation.text = "Location: ${drone.location}"
                tvBattery.text = "${drone.battery}%"

                // Set battery progress
                pbBattery.progress = drone.battery

                // Set battery status color
                val batteryStatus = drone.getBatteryStatus()
                val (color, label) = when (batteryStatus) {
                    BatteryStatus.HEALTHY -> {
                        Pair(
                            ContextCompat.getColor(root.context, R.color.battery_healthy),
                            "Healthy"
                        )
                    }
                    BatteryStatus.WARNING -> {
                        Pair(
                            ContextCompat.getColor(root.context, R.color.battery_warning),
                            "Warning"
                        )
                    }
                    BatteryStatus.CRITICAL -> {
                        Pair(
                            ContextCompat.getColor(root.context, R.color.battery_critical),
                            "Critical"
                        )
                    }
                }

                tvBatteryStatus.text = label
                tvBatteryStatus.setTextColor(color)
                pbBattery.progressDrawable.setTint(color)

                root.setOnClickListener {
                    onDroneClick(drone)
                }
            }
        }
    }
}

class DroneDiffCallback : DiffUtil.ItemCallback<Drone>() {
    override fun areItemsTheSame(oldItem: Drone, newItem: Drone): Boolean {
        return oldItem.droneId == newItem.droneId
    }

    override fun areContentsTheSame(oldItem: Drone, newItem: Drone): Boolean {
        return oldItem == newItem
    }
}