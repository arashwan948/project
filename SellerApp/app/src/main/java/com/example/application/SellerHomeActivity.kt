package com.example.application.seller

import android.content.Intent
import android.os.Bundle
import android.widget.ImageView
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.google.android.material.button.MaterialButton
import com.google.android.material.floatingactionbutton.FloatingActionButton
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.database.FirebaseDatabase

class SellerHomeActivity : AppCompatActivity() {

    private lateinit var auth: FirebaseAuth

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_seller_home)

        auth = FirebaseAuth.getInstance()

        // 🔹 Match all actual IDs from layout
        val ivProfile = findViewById<ImageView>(R.id.ivProfile)
        val btnLogout = findViewById<MaterialButton>(R.id.btnLogout)
        val fabAddProduct = findViewById<FloatingActionButton>(R.id.fabAddProduct)
        val tvWelcomeUser = findViewById<TextView>(R.id.tvWelcomeUser)

        // ✅ Load seller name dynamically
        val uid = auth.currentUser?.uid
        if (uid != null) {
            val ref = FirebaseDatabase.getInstance().getReference("Users").child(uid)
            ref.get().addOnSuccessListener { snapshot ->
                val name = snapshot.child("name").value?.toString() ?: "Seller"
                tvWelcomeUser.text = "Welcome back, $name!"
            }
        }

        // ✅ Profile button (top-right icon)
        ivProfile.setOnClickListener {
            startActivity(Intent(this, ProfileActivity::class.java))
        }

        // ✅ Logout button
        btnLogout.setOnClickListener {
            auth.signOut()
            Toast.makeText(this, "Logged out", Toast.LENGTH_SHORT).show()
            startActivity(Intent(this, LoginActivity::class.java))
            finish()
        }

        // ✅ Floating add product button
        fabAddProduct.setOnClickListener {
            Toast.makeText(this, "Add Product feature coming soon!", Toast.LENGTH_SHORT).show()
        }
    }
}
