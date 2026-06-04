package com.example.lab3

import android.content.Context
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import androidx.fragment.app.Fragment

class MainFragment : Fragment() {

    private var listener: OnNavigationListener? = null

    interface OnNavigationListener {
        fun openLinearFragment()
        fun openConstraintFragment()
        fun openFrameFragment()
    }

    override fun onAttach(context: Context) {
        super.onAttach(context)
        if (context is OnNavigationListener) {
            listener = context
        } else {
            throw RuntimeException("$context must implement OnNavigationListener")
        }
    }

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        return inflater.inflate(R.layout.fragment_main, container, false)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val buttonLinear = view.findViewById<Button>(R.id.buttonLinear)
        val buttonConstraint = view.findViewById<Button>(R.id.buttonConstraint)
        val buttonFrame = view.findViewById<Button>(R.id.buttonFrame)

        buttonLinear.setOnClickListener {
            listener?.openLinearFragment()
        }

        buttonConstraint.setOnClickListener {
            listener?.openConstraintFragment()
        }

        buttonFrame.setOnClickListener {
            listener?.openFrameFragment()
        }
    }

    override fun onDetach() {
        super.onDetach()
        listener = null
    }
}