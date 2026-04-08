package com.example.seriesapifirebase

import android.os.Bundle
import android.util.Log.e
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ProgressBar
import android.widget.Toast
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.google.firebase.database.FirebaseDatabase
import com.google.gson.Gson
import com.google.gson.reflect.TypeToken
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import java.net.URL
import kotlin.toString

class BrowseFragment : Fragment()
{
    private val database = FirebaseDatabase.getInstance().getReference("favorites")
    private lateinit var rvBrowse: RecyclerView
    private lateinit var progressBar : ProgressBar
    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View?
    {
        // Inflate the layout for this fragment
        val view = inflater.inflate(R.layout.fragment_browse, container, false)
        //find our UI elements using the inflated view
        rvBrowse=view.findViewById(R.id.rvBrowse)
        progressBar=view.findViewById(R.id.progressBar)

        rvBrowse.layoutManager = LinearLayoutManager(requireContext())
        fetchTvShowsFromAPI()
        return view
    }

    private fun fetchTvShowsFromAPI() {
        progressBar.visibility= View.VISIBLE

        CoroutineScope(Dispatchers.IO).launch {
            try {

                val apiResponse = URL("https://api.tvmaze.com/shows").readText()
                val listType = object : TypeToken<List<TvShow>>() {}.type
                val shows: List<TvShow> = Gson().fromJson(apiResponse, listType)

                // Switch back to Main thread to touch the UI
                withContext(Dispatchers.Main) {
                    progressBar.visibility = View.GONE
                    setupRecyclerView(shows)
                    Toast.makeText(context, "Should be showing:" + shows.size, Toast.LENGTH_SHORT)
                        .show()

                }
            }catch (e: Exception)
            {
                Toast.makeText(context,e.printStackTrace().toString(), Toast.LENGTH_LONG).show()
            }

        }

    }
    private fun setupRecyclerView(shows: List<TvShow>) {
        // Create the adapter and pass in a click listener for the Save button
        val adapter = TvShowAdapter(shows) { selectedShow ->
            saveToFirebase(selectedShow)
        }
        rvBrowse.adapter = adapter
        Toast.makeText(context,  adapter.itemCount.toString() +" Count of adapter", Toast.LENGTH_SHORT).show()
    }

    private fun saveToFirebase(show: TvShow) {
        database.child(show.id.toString()).setValue(show)
            .addOnSuccessListener {
                Toast.makeText(context, "${show.name} saved to Favorites!", Toast.LENGTH_SHORT).show()
            }
    }


}