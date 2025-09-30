package com.example.latfragment

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.TextView

// TODO: Rename parameter arguments, choose names that match
// the fragment initialization parameters, e.g. ARG_ITEM_NUMBER
private const val ARG_PARAM1 = "param1"
private const val ARG_PARAM2 = "param2"

/**
 * A simple [Fragment] subclass.
 * Use the [DetailFragment.newInstance] factory method to
 * create an instance of this fragment.
 */
class DetailFragment : Fragment(R.layout.fragment_detail) {

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        val tvDetail = view.findViewById<TextView>(R.id.tvDetail)
        val btnBack = view.findViewById<Button>(R.id.btnBack)

        val op = requireArguments().getString("op") ?: "?"
        val a = requireArguments().getDouble("a")
        val b = requireArguments().getDouble("b")

        tvDetail.text = "Operasi Matematika\n$a $op $b"

        btnBack.setOnClickListener {
            parentFragmentManager.popBackStack()
        }
    }

    companion object {
        fun newInstance(op: String, a: Double, b: Double) =
            DetailFragment().apply {
                arguments = Bundle().apply {
                    putString("op", op)
                    putDouble("a", a)
                    putDouble("b", b)
                }
            }
    }
}
