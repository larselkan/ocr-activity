package com.example.mdt_mobile_app

import android.os.Bundle
import android.view.View
import android.widget.Button
import android.widget.FrameLayout
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import android.view.animation.AnimationUtils

class MainActivity2 : AppCompatActivity() {

    private lateinit var overlay: FrameLayout
    private lateinit var overlay2 : FrameLayout
    private lateinit var termsButton: Button
    private lateinit var privacyButton : Button

    private lateinit var closeButton: Button

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main2)


        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main2)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(
                systemBars.left,
                systemBars.top,
                systemBars.right,
                systemBars.bottom
            )
            insets
        }
        overlay = findViewById(R.id.overlay_terms)
        termsButton = findViewById(R.id.terms)
        closeButton = overlay.findViewById(R.id.back)

        termsButton.setOnClickListener {
            overlay.bringToFront()
            overlay.visibility = View.VISIBLE

            val popupAnim = AnimationUtils.loadAnimation(this, R.anim.pop_in)
            overlay.startAnimation(popupAnim)
        }

        closeButton.setOnClickListener {
            val fadeOut = AnimationUtils.loadAnimation(this, R.anim.pop_out)
            overlay.startAnimation(fadeOut)
            overlay.visibility = View.GONE
        }

        overlay2 = findViewById(R.id.overlay_privacy)
        privacyButton = findViewById(R.id.privacy)
        closeButton =  findViewById(R.id.back)

        privacyButton.setOnClickListener {
            overlay2.bringToFront()
            overlay2.visibility=View.VISIBLE

            val popupAnim = AnimationUtils.loadAnimation(this,R.anim.pop_in)
            overlay2.startAnimation(popupAnim)
        }
        closeButton.setOnClickListener {
            val fadeOut = AnimationUtils.loadAnimation(this, R.anim.pop_out)
            overlay2.startAnimation(fadeOut)
            overlay2.visibility = View.GONE
        }
    }
}