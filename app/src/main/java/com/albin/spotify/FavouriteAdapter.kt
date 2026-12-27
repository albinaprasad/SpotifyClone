package com.albin.spotify

import android.content.Context
import android.content.Intent
import android.util.Log
import android.view.LayoutInflater
import android.view.ViewGroup
import android.widget.Adapter
import androidx.constraintlayout.widget.ConstraintSet
import androidx.recyclerview.widget.RecyclerView
import com.albin.spotify.Views.Favourites
import com.albin.spotify.Views.player
import com.albin.spotify.databinding.FavouriteViewElementsBinding
import com.bumptech.glide.Glide
import com.bumptech.glide.request.RequestOptions

class FavouriteAdapter(var context: Context, var musicList: List<Music>) :
    RecyclerView.Adapter<FavouriteAdapter.favViewBinder>() {
    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int
    ): favViewBinder {

        val view =
            FavouriteViewElementsBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return favViewBinder(view)
    }

    override fun onBindViewHolder(
        holder: favViewBinder,
        position: Int
    ) {
        val grid = Favourites.isGrid
        val row = holder.favBinding
        val density = row.root.resources.displayMetrics.density
        row.favmain.orientation = if (grid) android.widget.LinearLayout.VERTICAL else android.widget.LinearLayout.HORIZONTAL
        row.favmain.gravity = android.view.Gravity.CENTER_VERTICAL
        row.songImgF.layoutParams = row.songImgF.layoutParams.apply {
            width = if (grid) ViewGroup.LayoutParams.MATCH_PARENT else (52 * density).toInt()
            height = if (grid) ViewGroup.LayoutParams.WRAP_CONTENT else width
        }
        row.songNameF.setPadding(if (grid) 0 else (12 * density).toInt(), 0, 0, 0)
        Glide.with(context).load(
            musicList[position]
                .imageuri
        ).apply(
            RequestOptions()
                .placeholder(musicList[position].fallbackCover)
        )
            .centerCrop()
            .into(holder.favBinding.songImgF)

        holder.favBinding.songNameF.text = musicList[position].title

        holder.favBinding.root.setOnClickListener {

            var favAdapterIntent = Intent(context, player::class.java)
            favAdapterIntent.setAction("FavAdapter")
            favAdapterIntent.putExtra("index", position)
            favAdapterIntent.flags =
                Intent.FLAG_ACTIVITY_CLEAR_TOP or Intent.FLAG_ACTIVITY_SINGLE_TOP
            context.startActivity(favAdapterIntent)

        }


    }

    override fun getItemCount(): Int {
        return musicList.size
    }


    class favViewBinder(val favBinding: FavouriteViewElementsBinding) :
        RecyclerView.ViewHolder(favBinding.root) {

        var root = favBinding.root
    }
}
