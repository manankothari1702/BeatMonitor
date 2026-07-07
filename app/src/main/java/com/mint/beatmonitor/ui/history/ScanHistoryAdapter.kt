package com.mint.beatmonitor.ui.history

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.core.content.ContextCompat
import androidx.recyclerview.widget.RecyclerView
import com.mint.beatmonitor.databinding.ItemScanLogBinding

class ScanHistoryAdapter(private var items: List<ScanLogItem>) :
    RecyclerView.Adapter<ScanHistoryAdapter.ViewHolder>() {

    class ViewHolder(val binding: ItemScanLogBinding) : RecyclerView.ViewHolder(binding.root)

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val binding = ItemScanLogBinding.inflate(
            LayoutInflater.from(parent.context), parent, false
        )
        return ViewHolder(binding)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        val item = items[position]
        holder.binding.apply {
            tvCheckpointName.text = item.checkpointName
            tvTime.text = item.time
            tvZone.text = item.zone
            tvDistance.text = item.distance
            tvValidStatus.text = if (item.isValid) "✅ Valid" else "❌ Invalid"
            tvValidStatus.setTextColor(
                ContextCompat.getColor(
                    root.context,
                    if (item.isValid) android.R.color.holo_green_light
                    else android.R.color.holo_red_light
                )
            )
        }
    }

    override fun getItemCount() = items.size

    fun updateData(newItems: List<ScanLogItem>) {
        items = newItems
        notifyDataSetChanged()
    }
}
