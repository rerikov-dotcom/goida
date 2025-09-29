package com.example.mobilestr.recadapters

import android.content.Context
import android.media.Image
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.example.mobilestr.R

data class Feel(val image: Int, val name_feel: String)

data class State(val title: String, val text_state: String, val image_state: Int)

class MyFeel {
    val list = arrayListOf(
        Feel(R.drawable.group_2, "Круг"),
        Feel(R.drawable.group_1, "Закруг"),
        Feel(R.drawable.group_3, "Сосред"),
        Feel(R.drawable.group_5, "Сосред")
    )
}

class MyState {
    val state_list = arrayListOf(
        State("Заголовок статьи", "Краткое описание", R.drawable.group_6),
        State("Заголовок статьи", "Краткое описание", R.drawable.group_6),
        State("Заголовок статьи", "Краткое описание", R.drawable.group_6)
    )
}

class FeelRecycler(val context: Context, val list: ArrayList<Feel>):
    RecyclerView.Adapter<FeelRecycler.MyVH>() {
    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): MyVH {
        val root = LayoutInflater.from(context).inflate(R.layout.feel_adapter,parent,false)
        return MyVH(root)
    }
    class MyVH(itemView: View): RecyclerView.ViewHolder(itemView){
        val image: ImageView=itemView.findViewById(R.id.img_feel)
        val textView: TextView = itemView.findViewById(R.id.text_feel)
    }
    override fun onBindViewHolder(holder: MyVH, position: Int) {
        holder.image.setImageResource(list[position].image)
        holder.textView.setText(list[position].name_feel)
    }

    override fun getItemCount(): Int {
        return list.size
    }
}

class StateRecycler(val context: Context, val list: ArrayList<State>):
    RecyclerView.Adapter<StateRecycler.StateVH>() {
    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): StateVH {
        val root = LayoutInflater.from(context).inflate(R.layout.state_adapter, parent, false)
        return StateVH(root)
    }

    class StateVH(itemView: View): RecyclerView.ViewHolder(itemView){
        val image: ImageView = itemView.findViewById(R.id.img_state)
        val title: TextView = itemView.findViewById(R.id.title_state)
        val textState: TextView = itemView.findViewById(R.id.text_state)
    }

    override fun onBindViewHolder(holder: StateVH, position: Int) {
        holder.image.setImageResource(list[position].image_state)
        holder.title.setText(list[position].title)
        holder.textState.setText(list[position].text_state)
    }

    override fun getItemCount(): Int {
        return list.size
    }
}