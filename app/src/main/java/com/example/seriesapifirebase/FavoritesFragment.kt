package com.example.seriesapifirebase

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.google.firebase.database.ChildEventListener
import com.google.firebase.database.DataSnapshot
import com.google.firebase.database.DatabaseError
import com.google.firebase.database.FirebaseDatabase
import com.google.firebase.database.ValueEventListener


class FavoritesFragment : Fragment() {

    private val database = FirebaseDatabase.getInstance().getReference("favorites")
    private val favoriteShows = ArrayList<TvShow>()
    private lateinit var rvFavorites: RecyclerView
    private lateinit var adapter: TvShowAdapter

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        // Inflate the layout for this fragment
        val view = inflater.inflate(R.layout.fragment_favorites, container, false)
        rvFavorites = view.findViewById(R.id.rvFavorites)
        rvFavorites.layoutManager= LinearLayoutManager(requireContext())

        adapter = TvShowAdapter(favoriteShows)
        {

        }
        rvFavorites.adapter=adapter
        listenToFavorites()

        return view
    }

    private fun listenToFavorites()
    {
        database.addValueEventListener(object : ValueEventListener
        {
            override fun onDataChange(snapshot: DataSnapshot)
            {
                favoriteShows.clear()
                for(snapshot in snapshot.children)
                {
                    val show=snapshot.getValue(TvShow::class.java)
                    if(show!=null)
                    {
                        favoriteShows.add(show)
                    }
                }
                adapter.notifyDataSetChanged()

            }
            override fun onCancelled(error: DatabaseError)
            {

            }
        })
    }
}