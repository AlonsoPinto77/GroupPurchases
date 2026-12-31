package com.switchcasetech.grouppurchases.ui.adapters


import android.content.Context
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import androidx.appcompat.widget.AppCompatImageView
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.switchcasetech.grouppurchases.R
import com.switchcasetech.grouppurchases.databinding.ViewCarouselImageRowBinding


class ImagesCarouselAdapter(private val arrayList: List<String>, private val context: Context) :
    RecyclerView.Adapter<ImagesCarouselAdapter.CarouselImageViewHolder>() {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): CarouselImageViewHolder {
        return CarouselImageViewHolder(
            LayoutInflater.from(parent.context).inflate(
                R.layout.view_carousel_image_row, parent, false
            )
        )
    }

    override fun onBindViewHolder(holder: CarouselImageViewHolder, position: Int) {
        holder.bind(arrayList[position])

    }
    override fun getItemCount(): Int {
        return arrayList.size
    }

    inner class CarouselImageViewHolder(view : View) : RecyclerView.ViewHolder(view){
        private val carouselImageView : AppCompatImageView = view.findViewById(R.id.carouselImageView)

        fun bind(imageUrl: String){
            Glide.with(context)
                .load(imageUrl)
                .into(carouselImageView)

        }
    }
}