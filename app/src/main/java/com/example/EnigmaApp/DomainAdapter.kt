package com.example.enigmaapp

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.view.animation.AnimationUtils
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView

class DomainAdapter(
    private val domains: List<Domain>
) : RecyclerView.Adapter<DomainAdapter.DomainViewHolder>() {

    private var expandedPosition = -1  // Track which domain is open

    inner class DomainViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val name: TextView = itemView.findViewById(R.id.tv_domain_name)
        val desc: TextView = itemView.findViewById(R.id.tv_domain_desc)
        val image: ImageView = itemView.findViewById(R.id.img_domain)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): DomainViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_domain, parent, false)
        return DomainViewHolder(view)
    }

    override fun onBindViewHolder(holder: DomainViewHolder, position: Int) {
        val domain = domains[position]
        val isExpanded = position == expandedPosition

        holder.name.text = domain.name
        holder.image.setImageResource(domain.imageRes)
        holder.desc.text = domain.description
        holder.desc.visibility = if (isExpanded) View.VISIBLE else View.GONE

        // 🔹 Add smooth animation for expand/collapse
        if (isExpanded) {
            val slideDown = AnimationUtils.loadAnimation(holder.itemView.context, android.R.anim.fade_in)
            holder.desc.startAnimation(slideDown)
        }

        holder.itemView.setOnClickListener {
            expandedPosition = if (isExpanded) -1 else position
            notifyDataSetChanged() // Refresh list to collapse others
        }
    }

    override fun getItemCount(): Int = domains.size
}
