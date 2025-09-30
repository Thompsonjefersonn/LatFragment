package com.example.latfragment

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.EditText


private const val ARG_PARAM1 = "param1"
private const val ARG_PARAM2 = "param2"

/**
 * A simple [Fragment] subclass.
 * Use the [ChooserFragment.newInstance] factory method to
 * create an instance of this fragment.
 */
class ChooserFragment : Fragment(R.layout.fragment_chooser) {

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val btnMul = view.findViewById<Button>(R.id.btnMul)
        val btnDiv = view.findViewById<Button>(R.id.btnDiv)

        btnMul.setOnClickListener { doOperation("*") }
        btnDiv.setOnClickListener { doOperation("/") }
    }

    private fun doOperation(op: String) {
        val activity = requireActivity() as MainActivity
        val etA = activity.findViewById<EditText>(R.id.etA)
        val etB = activity.findViewById<EditText>(R.id.etB)
        val a = etA.text.toString().toDoubleOrNull() ?: 0.0
        val b = etB.text.toString().toDoubleOrNull() ?: 0.0

        val result = if (op == "*") a * b else if (b != 0.0) a / b else Double.NaN


        val frag = activity.supportFragmentManager.findFragmentById(R.id.rightFragmentContainer) as? ResultFragment
        frag?.setResult(result)


        (parentFragment as? SwitcherFragment)?.showDetail(op, a, b)
    }
}
