package com.mint.beatmonitor.ui.history

import android.os.Bundle
import android.view.View
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.ViewModelProvider
import androidx.recyclerview.widget.LinearLayoutManager
import com.mint.beatmonitor.databinding.ActivityHistoryBinding

class HistoryActivity : AppCompatActivity() {

    private lateinit var binding: ActivityHistoryBinding
    private lateinit var viewModel: HistoryViewModel

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityHistoryBinding.inflate(layoutInflater)
        setContentView(binding.root)

        viewModel = ViewModelProvider(this)[HistoryViewModel::class.java]

        setupToolbar()
        setupRecyclerView()
        setupObservers()
        setupSwipeRefresh()
    }

    private fun setupToolbar() {
        binding.btnBack.setOnClickListener { finish() }
    }

    private fun setupRecyclerView() {
        binding.rvScans.layoutManager = LinearLayoutManager(this)
        binding.rvScans.adapter = ScanHistoryAdapter(emptyList())
    }

    private fun setupObservers() {
        viewModel.todaySummary.observe(this) { summary ->
            binding.tvTotalScans.text = "Total: ${summary.total}"
            binding.tvValidScans.text = "Valid: ${summary.valid}"
            binding.tvInvalidScans.text = "Invalid: ${summary.invalid}"
        }

        viewModel.scanLogs.observe(this) { logs ->
            (binding.rvScans.adapter as ScanHistoryAdapter).updateData(logs)
            binding.swipeRefresh.isRefreshing = false

            // Show empty state when list has no items
            binding.tvEmpty.visibility = if (logs.isEmpty()) View.VISIBLE else View.GONE
            binding.rvScans.visibility = if (logs.isEmpty()) View.GONE else View.VISIBLE
        }

        viewModel.isLoading.observe(this) { loading ->
            binding.swipeRefresh.isRefreshing = loading
        }
    }

    private fun setupSwipeRefresh() {
        binding.swipeRefresh.setOnRefreshListener {
            viewModel.loadTodayLogs()
        }
    }
}
