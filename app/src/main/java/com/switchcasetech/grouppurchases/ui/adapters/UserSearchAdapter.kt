package com.switchcasetech.grouppurchases.ui.adapters

import android.content.Context
import android.os.Handler
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.switchcasetech.domain.interactors.user.User
import com.switchcasetech.grouppurchases.R
import com.switchcasetech.grouppurchases.databinding.RowResultUsersSearchBinding
import com.switchcasetech.grouppurchases.utils.SharedUtils

class UserSearchAdapter(private var items: ArrayList<User>, private val context : Context, private val userType : String = "S",
                        private val isAutoMatch : Boolean = false, private val sharedUtils : SharedUtils? = null):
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
                binding.ratingUserStars.rating = rate.toFloat()
                when(userType){
                    "G" -> {
                        if(isAutoMatch){
                            Handler().postDelayed({
                                binding.txtPrInvConfirm.visibility = View.VISIBLE
                            },2000)
                            binding.cardUserState.visibility = View.GONE
                        } else{
                            /*binding.userSearchId.setTextColor(context.getColor(R.color.soft_white))
                            binding.userSearchName.setTextColor(context.getColor(R.color.soft_white))
                            binding.txtPrInvConfirm.setTextColor(context.getColor(R.color.soft_white))*/
                        }
                        binding.imgUserSearchStateIcon.setImageResource(R.drawable.icon_send)
                        binding.cardUserState.background.setTint(context.resources.getColor(R.color.blue_ready))
                        binding.imgUserSearchStateIcon.drawable.setTint(context.resources.getColor(R.color.white))
                    }
                    else -> binding.imgUserSearchStateIcon.setImageResource(R.drawable.icon_add_user)
                }
                if(!imageUrl.isNullOrEmpty()){
                    Glide.with(holder.itemView.context)
                        .load(imageUrl)
                        .into(binding.imgUserProfilePic)
                }
                binding.userSearchName.text = name
                binding.userSearchId.text = "#$userId"
                binding.cardUserState.setOnClickListener {
                    when(userType){
                        "G" -> {
                            binding.imgUserSearchStateIcon.setImageResource(R.drawable.icon_waiting_for_response)
                            if(!isAutoMatch){
                                binding.imgUserSearchStateIcon.drawable.setTint(context.resources.getColor(R.color.white))
                                Handler().postDelayed({
                                    binding.txtPrInvConfirm.visibility = View.VISIBLE
                                    binding.imgUserSearchStateIcon.setImageResource(R.drawable.icon_invitation_accepted)
                                    binding.imgUserSearchStateIcon.drawable.setTint(context.resources.getColor(R.color.white))
                                    binding.imgUserSearchStateIcon.isEnabled = false
                                },5000)
                            }
                            if(sharedUtils != null && binding.cardUserState.isEnabled){
                                var count = sharedUtils.getUserCount(context)
                                count++
                                sharedUtils.setUserCount(context, count)
                                binding.cardUserState.isEnabled = false
                            }
                            binding.imgUserSearchStateIcon.setImageResource(R.drawable.icon_waiting_for_response)
                            binding.imgUserSearchStateIcon.drawable.setTint(context.resources.getColor(R.color.white))
                        }
                        else -> {
                            binding.imgUserSearchStateIcon.setImageResource(R.drawable.icon_waiting_for_response)
                        }
                    }
                }
            }
        }
    }

    inner class UserRowViewHolder(val binding: RowResultUsersSearchBinding):
        RecyclerView.ViewHolder(binding.root)
}