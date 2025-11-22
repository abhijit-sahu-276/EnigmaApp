package com.example.enigmaapp

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.view.animation.AnimationUtils
import android.widget.LinearLayout
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView

class TechTuesdayAdapter(
    private val posts: List<TechTuesday>
) : RecyclerView.Adapter<TechTuesdayAdapter.TechViewHolder>() {

    private var expandedPosition = -1

    inner class TechViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val title: TextView = itemView.findViewById(R.id.tv_tech_title)
        val shortDesc: TextView = itemView.findViewById(R.id.tv_tech_short)
        val fullLayout: LinearLayout = itemView.findViewById(R.id.layout_full_post)
        val fullText: TextView = itemView.findViewById(R.id.tv_tech_full)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): TechViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_tech_tuesday, parent, false)
        return TechViewHolder(view)
    }

    override fun onBindViewHolder(holder: TechViewHolder, position: Int) {
        val post = posts[position]
        val isExpanded = position == expandedPosition

        holder.title.text = post.title
        holder.shortDesc.text = post.shortDesc
        holder.fullText.text = post.fullPost

        // Slide animation for expand/collapse
        if (isExpanded) {
            holder.fullLayout.visibility = View.VISIBLE
            holder.fullLayout.startAnimation(
                AnimationUtils.loadAnimation(holder.itemView.context, android.R.anim.slide_in_left)
            )
        } else {
            holder.fullLayout.visibility = View.GONE
        }

        // Toggle expansion
        holder.itemView.setOnClickListener {
            val oldPos = expandedPosition
            expandedPosition = if (isExpanded) -1 else position
            notifyItemChanged(oldPos)
            notifyItemChanged(position)
        }
    }

    override fun getItemCount(): Int = posts.size
}
