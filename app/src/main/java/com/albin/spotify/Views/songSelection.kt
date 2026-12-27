package com.albin.spotify.Views

import android.os.Bundle
import androidx.activity.SystemBarStyle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.widget.SearchView
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.recyclerview.widget.LinearLayoutManager
import com.albin.spotify.MainActivity
import com.albin.spotify.Music
import com.albin.spotify.R
import com.albin.spotify.SongSelectionAdapter
import com.albin.spotify.databinding.ActivitySongSelectionBinding

class songSelection : AppCompatActivity() {

    lateinit var selectBinding: ActivitySongSelectionBinding
    lateinit var selectAdapter: SongSelectionAdapter



    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge(statusBarStyle = SystemBarStyle.dark(android.graphics.Color.TRANSPARENT))
        selectBinding = ActivitySongSelectionBinding.inflate(layoutInflater)
        setContentView(selectBinding.root)

        //adapter setUP
        selectAdapter = SongSelectionAdapter(this@songSelection, ArrayList(MainActivity.musicList))
        selectBinding.recyclerViewS.setItemViewCacheSize(10)
        selectBinding.recyclerViewS.layoutManager = LinearLayoutManager(this)
        selectBinding.recyclerViewS.adapter = selectAdapter



        //searchview set up

        selectBinding.searchViewS.setOnQueryTextListener(object : SearchView.OnQueryTextListener {
            override fun onQueryTextSubmit(query: String?): Boolean {
                return false
            }

            override fun onQueryTextChange(newText: String?): Boolean {

                val query = newText.orEmpty().trim()
                selectAdapter.musicList.clear()
                MainActivity.musicList.filterTo(selectAdapter.musicList) { song ->
                    song.title.contains(query, ignoreCase = true) ||
                        song.artistLabel.contains(query, ignoreCase = true)
                }
                selectAdapter.notifyDataSetChanged()

                return true
            }


        })


    }
}
