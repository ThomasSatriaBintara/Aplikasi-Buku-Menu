package com.example.aplikasibukumenu

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import android.widget.ImageView
import androidx.appcompat.app.AppCompatActivity

class Detail : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_detail_makanan)

        val imageResourceId = intent.getIntExtra("IMAGE_RESOURCE_ID", 0)
        val foodTitle = intent.getStringExtra("FOOD_TITLE")
        val foodDescription = intent.getStringExtra("FOOD_DESCRIPTION")

        findViewById<ImageView>(R.id.detail_image_item).setImageResource(imageResourceId)
        findViewById<TextView>(R.id.detail_title_item).text = foodTitle
        findViewById<TextView>(R.id.detail_description_item).text = foodDescription

        val shareButton = findViewById<Button>(R.id.action_bagikan)

        shareButton.setOnClickListener {
            shareFoodDetails()
        }
    }
    private fun shareFoodDetails() {
        val foodName = "Sushi Sashimi"
        val region = "Daerah Asal: Japan"
        val ingredient = "Bahan Utama: Salmon"
        val description = "Sushi secara harfiah berarti nasi yang dicampur cuka. Jadi, ciri khas sushi adalah adanya nasi yang telah dicampur dengan cuka beras. Nasi ini kemudian bisa dibentuk menjadi berbagai macam, Sashimi adalah irisan tipis daging mentah, biasanya ikan. Jadi, perbedaan utama dengan sushi adalah tidak adanya nasi. Ikan yang sering digunakan untuk sashimi antara lain tuna, salmon, ikan putih, dan cumi-cumi. Sushi Sashimi merupakan perpaduan antara nasi dan ikan mentah yang cara makannya menggunakan sumpit diberi sedikit kecap asin dan wasabi."

        val shareContent = """
        Nama Makanan: $foodName
        Daerah Asal: $region
        Bahan Utama: $ingredient
        Deskripsi: $description
    """.trimIndent()

        val shareIntent = Intent().apply {
            action = Intent.ACTION_SEND
            putExtra(Intent.EXTRA_TEXT, shareContent)
            type = "text/plain"
        }

        startActivity(Intent.createChooser(shareIntent, "Share food details via"))
    }
}