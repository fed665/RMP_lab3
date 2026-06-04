package com.example.lab3

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageButton
import android.widget.ImageView
import androidx.fragment.app.Fragment

class FrameFragment : Fragment() {

    private val images = listOf(
        R.drawable.background_1,
        R.drawable.background_2,
        R.drawable.background_3
    )

    private var currentIndex = 0

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        return inflater.inflate(R.layout.fragment_frame, container, false)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val imageView = view.findViewById<ImageView>(R.id.imageView)
        val button = view.findViewById<ImageButton>(R.id.buttonNext)

        button.setOnClickListener {
            currentIndex++
            if (currentIndex >= images.size) {
                currentIndex = 0
            }
            imageView.setImageResource(images[currentIndex])
        }
    }
}