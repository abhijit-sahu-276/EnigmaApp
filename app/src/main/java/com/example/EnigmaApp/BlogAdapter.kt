package com.example.enigmaapp

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.view.animation.AnimationUtils
import android.widget.LinearLayout
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView

class BlogAdapter(
    private val blogs: List<Blog>
) : RecyclerView.Adapter<BlogAdapter.BlogViewHolder>() {

    private var expandedPosition = -1

    inner class BlogViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val title: TextView = itemView.findViewById(R.id.tv_blog_title)
        val shortDesc: TextView = itemView.findViewById(R.id.tv_blog_short)
        val fullLayout: LinearLayout = itemView.findViewById(R.id.layout_blog_full)
        val fullText: TextView = itemView.findViewById(R.id.tv_blog_full)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): BlogViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_blog, parent, false)
        return BlogViewHolder(view)
    }

    override fun onBindViewHolder(holder: BlogViewHolder, position: Int) {
        val blog = blogs[position]
        val isExpanded = position == expandedPosition

        holder.title.text = blog.title
        holder.shortDesc.text = blog.shortDesc
        holder.fullText.text = blog.fullPost

        if (isExpanded) {
            holder.fullLayout.visibility = View.VISIBLE
            holder.fullLayout.startAnimation(
                AnimationUtils.loadAnimation(holder.itemView.context, android.R.anim.slide_in_left)
            )
        } else {
            holder.fullLayout.visibility = View.GONE
        }

        holder.itemView.setOnClickListener {
            val oldPos = expandedPosition
            expandedPosition = if (isExpanded) -1 else position
            notifyItemChanged(oldPos)
            notifyItemChanged(position)
        }
    }

    override fun getItemCount(): Int = blogs.size
}
