package com.example.prak5

import android.net.Uri
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.PopupMenu
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView

class PostAdapter(
    private val posts: MutableList<Post>,
    private val onDelete: (Int) -> Unit
) : RecyclerView.Adapter<PostAdapter.PostViewHolder>() {

    inner class PostViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        val imgPost: ImageView = view.findViewById(R.id.imgPost)
        val txtUsername: TextView = view.findViewById(R.id.txtUsername)
        val txtCaption: TextView = view.findViewById(R.id.txtCaption)
        val btnMore: ImageView = view.findViewById(R.id.btnMore)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): PostViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_post, parent, false)
        return PostViewHolder(view)
    }

    override fun onBindViewHolder(holder: PostViewHolder, position: Int) {
        val post = posts[position]
        holder.txtUsername.text = post.username
        holder.txtCaption.text = post.caption

        // Tampilkan gambar (dari URI atau otomatis berdasarkan caption)
        if (!post.imageUri.isNullOrEmpty()) {
            try {
                val uri = Uri.parse(post.imageUri)
                holder.imgPost.setImageURI(uri)
            } catch (e: Exception) {
                // fallback ke gambar default sesuai caption
                val imageRes = when {
                    post.caption.contains("pantai", ignoreCase = true) -> R.drawable.sample_pantai
                    post.caption.contains("kucing", ignoreCase = true) -> R.drawable.sample_kucing
                    post.caption.contains("menyenangkan", ignoreCase = true) ||
                            post.caption.contains("cerah", ignoreCase = true) -> R.drawable.sample_cerah
                    else -> R.drawable.sample1
                }
                holder.imgPost.setImageResource(imageRes)
            }
        } else {
            // Kalau tidak ada URI, tentukan gambar berdasarkan caption
            val imageRes = when {
                post.caption.contains("pantai", ignoreCase = true) -> R.drawable.sample_pantai
                post.caption.contains("kucing", ignoreCase = true) -> R.drawable.sample_kucing
                post.caption.contains("menyenangkan", ignoreCase = true) ||
                        post.caption.contains("cerah", ignoreCase = true) -> R.drawable.sample_cerah
                else -> R.drawable.sample1
            }
            holder.imgPost.setImageResource(imageRes)
        }

        // Tombol titik tiga (hapus)
        holder.btnMore.setOnClickListener {
            val popup = PopupMenu(holder.itemView.context, holder.btnMore)
            popup.menuInflater.inflate(R.menu.menu_post, popup.menu)
            popup.setOnMenuItemClickListener { item ->
                when (item.itemId) {
                    R.id.action_delete -> {
                        onDelete(position)
                        true
                    }
                    else -> false
                }
            }
            popup.show()
        }
    }


    override fun getItemCount(): Int = posts.size
}
