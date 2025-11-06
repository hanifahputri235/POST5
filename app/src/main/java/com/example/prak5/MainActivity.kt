package com.example.prak5

import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.google.android.material.floatingactionbutton.FloatingActionButton

class MainActivity : AppCompatActivity() {

    private lateinit var postAdapter: PostAdapter
    private lateinit var storyAdapter: StoryAdapter

    private val posts = mutableListOf<Post>()
    private val stories = mutableListOf<Story>()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main) // HARUS di atas semua findViewById

        // Ambil semua view setelah layout diatur
        val rvStories = findViewById<RecyclerView>(R.id.rvStories)
        val rvPosts = findViewById<RecyclerView>(R.id.rvPosts)
        val btnAdd = findViewById<FloatingActionButton>(R.id.btnAddPost)

        // ====== Data Story Dummy ======
        stories.apply {
            add(Story("intan", R.drawable.sample1))
            add(Story("minda", R.drawable.sample2))
            add(Story("alia", R.drawable.sample3))
            add(Story("putri", R.drawable.sample4))
            add(Story("mawar", R.drawable.sample5))
            add(Story("hanifah", R.drawable.sample6))
        }

        // RecyclerView Story
        storyAdapter = StoryAdapter(stories)
        rvStories.layoutManager = LinearLayoutManager(this, LinearLayoutManager.HORIZONTAL, false)
        rvStories.adapter = storyAdapter

        // ====== Data Post Dummy ======
        posts.apply {
            add(Post("alia", "Liburan ke pantai 🌊", R.drawable.sample_pantai))
            add(Post("putri", "Hari yang menyenangkan ☀️", R.drawable.sample_cerah))
            add(Post("hanifah", "Ini Kucing saya bernama Cimo", R.drawable.sample_kucing))
        }

        // RecyclerView Post
        postAdapter = PostAdapter(posts) { position ->
            posts.removeAt(position)
            postAdapter.notifyItemRemoved(position)
        }

        rvPosts.layoutManager = LinearLayoutManager(this)
        rvPosts.adapter = postAdapter

        // Tombol tambah post
        btnAdd.setOnClickListener {
            val intent = Intent(this, AddPostActivity::class.java)
            startActivityForResult(intent, 100)
        }
    }

    override fun onActivityResult(requestCode: Int, resultCode: Int, data: Intent?) {
        super.onActivityResult(requestCode, resultCode, data)
        if (requestCode == 100 && resultCode == RESULT_OK) {
            val username = data?.getStringExtra("username") ?: ""
            val caption = data?.getStringExtra("caption") ?: ""
            val imageUri = data?.getStringExtra("imageUri")

            val newPost = if (!imageUri.isNullOrEmpty()) {
                Post(username = username, caption = caption, imageUri = imageUri)
            } else {
                Post(username = username, caption = caption, imageResId = R.drawable.sample1)
            }

            posts.add(0, newPost)
            postAdapter.notifyItemInserted(0)
        }
    }
}
