package com.example.disasterapp

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.example.disasterapp.databinding.ItemDisasterBinding

typealias OnClickDisaster = (Disaster) -> Unit
class DisasterAdapter(private val listDisaster: List<Disaster>, private val onClickDisaster: OnClickDisaster): RecyclerView.Adapter<DisasterAdapter.ItemDisasterViewHolder>() {
    inner class ItemDisasterViewHolder(private val binding: ItemDisasterBinding) :
        RecyclerView.ViewHolder(binding.root) {
            fun bind(data: Disaster) {
                with(binding) {
                    txtDisasterName.setText(data.Disastername)
                    txtDisasterType.setText(data.type)
                    itemView.setOnClickListener {
                        onClickDisaster(data)
                    }
                }
            }

    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ItemDisasterViewHolder {
        //bikin biding dari context parent
        val binding = ItemDisasterBinding.inflate(
            LayoutInflater.from(parent.context),
            parent, false)
        return ItemDisasterViewHolder(binding)
    }
    override fun onBindViewHolder(holder: ItemDisasterViewHolder, position: Int) {
        holder.bind(this.listDisaster[position])
    }

    override fun getItemCount(): Int {
        return listDisaster.count()
    }

}