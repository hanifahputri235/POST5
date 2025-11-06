package com.example.prak5

import android.app.Activity
import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.ImageView
import androidx.appcompat.app.AppCompatActivity

class AddPostActivity : AppCompatActivity() {

    private lateinit var edtUsername: EditText
    private lateinit var edtCaption: EditText
    private lateinit var imgPreview: ImageView
    private var selectedImageUri: Uri? = null

    companion object {
        const val IMAGE_PICK_CODE = 1000
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_add_post)

        edtUsername = findViewById(R.id.edtUsername)
        edtCaption = findViewById(R.id.edtCaption)
        imgPreview = findViewById(R.id.imgPreview)

        val btnChooseImage = findViewById<Button>(R.id.btnChooseImage)
        val btnSubmit = findViewById<Button>(R.id.btnSubmit)

        btnChooseImage.setOnClickListener {
            // Buka galeri
            val intent = Intent(Intent.ACTION_PICK)
            intent.type = "image/*"
            startActivityForResult(intent, IMAGE_PICK_CODE)
        }

        btnSubmit.setOnClickListener {
            val username = edtUsername.text.toString()
            val caption = edtCaption.text.toString()

            val resultIntent = Intent()
            resultIntent.putExtra("username", username)
            resultIntent.putExtra("caption", caption)

            // Kirim imageUri hanya kalau user memilih gambar
            if (selectedImageUri != null) {
                resultIntent.putExtra("imageUri", selectedImageUri.toString())
            }

            setResult(Activity.RESULT_OK, resultIntent)
            finish()
        }

    }

    override fun onActivityResult(requestCode: Int, resultCode: Int, data: Intent?) {
        super.onActivityResult(requestCode, resultCode, data)
        if (requestCode == IMAGE_PICK_CODE && resultCode == RESULT_OK) {
            selectedImageUri = data?.data
            imgPreview.setImageURI(selectedImageUri)
        }
    }
}
