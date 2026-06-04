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

class ConstraintFragment : Fragment() {

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        return inflater.inflate(R.layout.fragment_constraint, container, false)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val editText = view.findViewById<EditText>(R.id.editTextMessage)
        val buttonSend = view.findViewById<Button>(R.id.buttonSend)
        val messagesContainer = view.findViewById<LinearLayout>(R.id.messagesContainer)

        buttonSend.setOnClickListener {
            val message = editText.text.toString()
            if (message.isNotBlank()) {
                // Создаём сообщение справа
                val messageLayout = LinearLayout(requireContext())
                messageLayout.orientation = LinearLayout.VERTICAL
                messageLayout.setPadding(12, 12, 12, 12)
                messageLayout.setBackgroundResource(R.drawable.message_right)

                val textView = TextView(requireContext())
                textView.text = message
                textView.textSize = 16f
                textView.setTextColor(0xFFFFFFFF.toInt())

                messageLayout.addView(textView)

                val params = LinearLayout.LayoutParams(
                    LinearLayout.LayoutParams.WRAP_CONTENT,
                    LinearLayout.LayoutParams.WRAP_CONTENT
                )
                params.setMargins(0, 0, 0, 8)
                messageLayout.layoutParams = params

                messagesContainer.addView(messageLayout)

                editText.text.clear()
            }
        }
    }
}