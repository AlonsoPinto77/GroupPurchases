package com.switchcasetech.grouppurchases.ui.adapters

import android.content.Context
import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.switchcasetech.domain.interactors.user.User
import com.switchcasetech.grouppurchases.R
import com.switchcasetech.grouppurchases.databinding.RowResultUsersSearchBinding

class UserSearchAdapter(private val items: ArrayList<User>, private val context : Context):
    RecyclerView.Adapter<UserSearchAdapter.UserRowViewHolder>(){

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): UserRowViewHolder {
        val binding = RowResultUsersSearchBinding.inflate(LayoutInflater.from(parent.context),
            parent, false)
        return UserRowViewHolder(binding)
    }

    override fun getItemCount(): Int {
        return items.size
    }

    override fun onBindViewHolder(holder: UserRowViewHolder, position: Int) {
        with(holder){
            with(items[position]){
                if(!imageUrl.isNullOrEmpty()){
                    Glide.with(holder.itemView.context)
                        .load(imageUrl)
                        .into(binding.imgUserProfilePic)
                }
                binding.userSearchName.text = name
                binding.userSearchId.text = "#$userId"
                binding.imgUserSearchStateIcon.setImageResource(R.drawable.icon_add_user)
                binding.cardUserState.setOnClickListener {
                    binding.imgUserSearchStateIcon.setImageResource(R.drawable.icon_waiting_for_response)
                }
            }
        }
    }

    inner class UserRowViewHolder(val binding: RowResultUsersSearchBinding):
        RecyclerView.ViewHolder(binding.root)
}