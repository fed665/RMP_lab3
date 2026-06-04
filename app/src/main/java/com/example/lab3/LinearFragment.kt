package com.example.lab3

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.EditText
import android.widget.LinearLayout
import android.widget.TextView
import androidx.fragment.app.Fragment

class LinearFragment : Fragment() {

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        return inflater.inflate(R.layout.fragment_linear, container, false)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val editText = view.findViewById<EditText>(R.id.editMessage)
        val buttonSend = view.findViewById<Button>(R.id.buttonSend)
        val messagesContainer = view.findViewById<LinearLayout>(R.id.chatContainer)

        buttonSend.setOnClickListener {
            val message = editText.text.toString()

            if (message.isBlank()) {
                return@setOnClickListener
            }

            val textView = TextView(requireContext())
            textView.text = message
            textView.textSize = 18f

            textView.setPadding(24, 16, 24, 16)

            val params = LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.WRAP_CONTENT,
                LinearLayout.LayoutParams.WRAP_CONTENT
            )
            params.setMargins(0, 0, 0, 24)
            textView.layoutParams = params

            params.gravity = android.view.Gravity.END

            // Если у вас есть drawable message_right, раскомментируйте:
            // textView.setBackgroundResource(R.drawable.message_right)

            messagesContainer.addView(textView)

            editText.text.clear()
        }
    }
}