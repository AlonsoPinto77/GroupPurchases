package com.switchcasetech.grouppurchases.ui.adapters

import android.content.Context
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import com.switchcasetech.grouppurchases.R
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide

//todo https://medium.com/@everydayprogrammer/implementing-material-3-carousel-in-android-studio-245435a5cdc5
class ImageAdapter(context: Context, var arrayList: ArrayList<String>) :
    RecyclerView.Adapter<ImageAdapter.ViewHolder?>() {
    var context: Context = context
    var onItemClickListener: OnItemClickListener? = null

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val view: View =
            LayoutInflater.from(context).inflate(R.layout.fragment_article_detail, parent, false)
        return ViewHolder(view)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        Glide.with(context).load(arrayList[position]).into(holder.imageView)
        holder.itemView.setOnClickListener { view: View? ->
            onItemClickListener!!.onClick(
                holder.imageView,
                arrayList[position]
            )
        }
    }

    override fun getItemCount(): Int {
        return arrayList.size
    }

    class ViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        var imageView: ImageView = itemView.findViewById<ImageView>(R.id.carouselImageView)
    }

    /*fun setOnItemClickListener(onItemClickListener: OnItemClickListener?) {
        this.onItemClickListener = onItemClickListener
    }*/

    interface OnItemClickListener {
        fun onClick(imageView: ImageView?, path: String?)
    }
}