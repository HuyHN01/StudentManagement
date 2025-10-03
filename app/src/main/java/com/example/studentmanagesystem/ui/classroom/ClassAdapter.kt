package com.example.studentmanagesystem.ui.classroom

import android.annotation.SuppressLint
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.appcompat.widget.PopupMenu
import androidx.recyclerview.widget.RecyclerView
import com.example.studentmanagesystem.R
import com.example.studentmanagesystem.data.entity.Classroom
import com.example.studentmanagesystem.databinding.ItemClassBinding

class ClassAdapter(
    private val onEdit: (Classroom) -> Unit,
    private val onDelete: (Classroom) -> Unit
) : RecyclerView.Adapter<ClassAdapter.ClassViewHolder>() {

    private var items: List<Classroom> = emptyList()

    fun submitList(list: List<Classroom>) {
        items = list
        notifyDataSetChanged()
    }

    class ClassViewHolder(val binding: ItemClassBinding) : RecyclerView.ViewHolder(binding.root)

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ClassViewHolder {
        val binding = ItemClassBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return ClassViewHolder(binding)
    }

    @SuppressLint("SetTextI18n")
    override fun onBindViewHolder(holder: ClassViewHolder, position: Int) {
        val classroom = items[position]
        holder.binding.tvClassId.text = classroom.id.toString()
        holder.binding.tvClassName.text = classroom.name
        holder.binding.tvClassSize.text = "Sĩ số: ${classroom.currentSize}/${classroom.maxSize}"

        val currentSize = classroom.currentSize
        val maxSize = classroom.maxSize
        val percentage = ((currentSize.toDouble() / maxSize.toDouble()) * 100).toInt()
        holder.binding.progressBar.progress = percentage
        holder.binding.tvProgressPercentage.text = "${percentage}%"

        holder.itemView.setOnLongClickListener {
            showOptionsMenu(holder.itemView, classroom)
            true
        }
    }

    override fun getItemCount() = items.size

    private fun showOptionsMenu(view: View, classroom: Classroom) {
        val popup = PopupMenu(view.context, view)
        popup.menuInflater.inflate(R.menu.menu_class_options, popup.menu)
        popup.setOnMenuItemClickListener { item ->
            when (item.itemId) {
                R.id.action_edit -> {
                    onEdit(classroom)
                    true
                }
                R.id.action_delete -> {
                    onDelete(classroom)
                    true
                }
                else -> false
            }
        }
        popup.show()
    }
}
