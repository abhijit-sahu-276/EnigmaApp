package com.example.enigmaapp

import android.content.Context
import android.content.Intent
import android.net.Uri
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageButton
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView

class TeamAdapter(
    private val context: Context,
    private val members: List<Team>
) : RecyclerView.Adapter<TeamAdapter.TeamViewHolder>() {

    inner class TeamViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val name: TextView = itemView.findViewById(R.id.tv_name)
        val role: TextView = itemView.findViewById(R.id.tv_role)
        val domain: TextView = itemView.findViewById(R.id.tv_domain)
        val profile: ImageView = itemView.findViewById(R.id.img_profile)
        val github: ImageButton = itemView.findViewById(R.id.btn_github)
        val linkedin: ImageButton = itemView.findViewById(R.id.btn_linkedin)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): TeamViewHolder {
        val view = LayoutInflater.from(parent.context).inflate(R.layout.item_team, parent, false)
        return TeamViewHolder(view)
    }

    override fun onBindViewHolder(holder: TeamViewHolder, position: Int) {
        val member = members[position]
        holder.name.text = member.name
        holder.role.text = member.role
        holder.domain.text = member.domain
        holder.profile.setImageResource(member.profileImage)

        holder.github.setOnClickListener {
            val intent = Intent(Intent.ACTION_VIEW, Uri.parse(member.github))
            context.startActivity(intent)
        }
        holder.linkedin.setOnClickListener {
            val intent = Intent(Intent.ACTION_VIEW, Uri.parse(member.linkedin))
            context.startActivity(intent)
        }
    }

    override fun getItemCount(): Int = members.size
}
