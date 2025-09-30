package com.example.latfragment

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView

private const val ARG_RESULT = "arg_result"

class ResultFragment : Fragment() {

    private var tvHasil: TextView? = null
    private var lastResultText: String? = null  // simpan sementara jika dipanggil sebelum view siap

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        lastResultText = arguments?.getString(ARG_RESULT)
    }


    fun setResult(value: Double) {
        val text = if (value.isNaN()) {
            "Pembagian dengan nol tidak valid!"
        } else {
            "HASIL: " + String.format("%.2f", value)
        }
        setResultText(text)
    }


    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        return inflater.inflate(R.layout.fragment_result, container, false)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        tvHasil = view.findViewById(R.id.tvHasil)
        lastResultText?.let { tvHasil?.text = it }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        tvHasil = null
    }

    /** Panggil ini dari Activity untuk mengubah teks hasil */
    fun setResultText(text: String) {
        lastResultText = text
        tvHasil?.text = text
    }

    companion object {
        @JvmStatic
        fun newInstance(initialText: String = "HASIL: 0") =
            ResultFragment().apply {
                arguments = Bundle().apply {
                    putString(ARG_RESULT, initialText)
                }
            }
    }
}
