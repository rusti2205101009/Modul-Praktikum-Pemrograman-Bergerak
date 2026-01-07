package com.example.modul8.ui

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.example.modul8.R
import com.example.modul8.api.Person

class PersonAdapter(
    private val people: MutableList<Person>,
    private val onEdit: (Person) -> Unit,
    private val onDelete: (Person) -> Unit
) : RecyclerView.Adapter<PersonAdapter.PersonViewHolder>() {

    inner class PersonViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        val tvPerson: TextView = view.findViewById(R.id.tvPerson)
        val btnEdit: Button = view.findViewById(R.id.btnEdit)
        val btnDelete: Button = view.findViewById(R.id.btnDelete)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): PersonViewHolder {
        val view = LayoutInflater.from(parent.context).inflate(R.layout.item_person, parent, false)
        return PersonViewHolder(view)
    }

    override fun onBindViewHolder(holder: PersonViewHolder, position: Int) {
        val person = people[position]

        holder.tvPerson.text = "${person.name}, ${person.age}, ${person.gender}, ${person.job}"

        holder.itemView.setOnClickListener {
            onEdit(person)
        }

        holder.btnDelete.setOnClickListener {
            onDelete(person)
        }

        holder.btnEdit.setOnClickListener {
            onEdit(person)
        }
    }

    override fun getItemCount(): Int = people.size

    fun updateList(newList: List<Person>) {
        people.clear()
        people.addAll(newList)
        notifyDataSetChanged()
    }
}