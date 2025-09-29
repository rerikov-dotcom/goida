package com.example.mobilestr

import android.os.Bundle
import android.widget.ListView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.recyclerview.widget.RecyclerView
import com.example.mobilestr.recadapters.FeelRecycler
import com.example.mobilestr.recadapters.MyFeel
import com.example.mobilestr.recadapters.MyState
import com.example.mobilestr.recadapters.StateRecycler


class ZagolBlockiActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_zagol_blocki)


        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
        val recycler: RecyclerView = findViewById(R.id.recyclerView)
        val rec2: RecyclerView = findViewById(R.id.recViw1)

        recycler.adapter = StateRecycler(this, MyState().state_list) // Для State
        rec2.adapter = FeelRecycler(this, MyFeel().list) // Для Feel
    }
}