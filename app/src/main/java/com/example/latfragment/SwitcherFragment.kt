package com.example.latfragment

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.View

// TODO: Rename parameter arguments, choose names that match
// the fragment initialization parameters, e.g. ARG_ITEM_NUMBER
private const val ARG_PARAM1 = "param1"
private const val ARG_PARAM2 = "param2"

/**
 * A simple [Fragment] subclass.
 * Use the [SwitcherFragment.newInstance] factory method to
 * create an instance of this fragment.
 */
class SwitcherFragment : Fragment(R.layout.fragment_switcher) {

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        if (childFragmentManager.findFragmentById(R.id.switcherChildContainer) == null) {
            childFragmentManager.beginTransaction()
                .replace(R.id.switcherChildContainer, ChooserFragment())
                .commit()
        }
    }


    fun showDetail(op: String, a: Double, b: Double) {
        val detail = DetailFragment.newInstance(op, a, b)
        childFragmentManager.beginTransaction()
            .replace(R.id.switcherChildContainer, detail)
            .addToBackStack(null)
            .commit()
    }
}
