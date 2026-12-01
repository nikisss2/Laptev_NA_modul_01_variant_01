package com.example.laptev_modul01_v1

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.appcompat.widget.AppCompatButton
import androidx.appcompat.widget.AppCompatTextView
import androidx.fragment.app.Fragment

class ResultFragment : Fragment() {

    companion object {
        private const val ARG_TEXT = "arg_text"

        //передача текста результата
        fun newInstance(text: String): ResultFragment {
            val fragment = ResultFragment()
            val args = Bundle()
            args.putString(ARG_TEXT, text)
            fragment.arguments = args
            return fragment
        }
    }

    //создание разметки экрана
    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        return inflater.inflate(R.layout.fragment_result, container, false)
    }

    //вывод текста и кнопка назад
    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val tvResultLabel = view.findViewById<AppCompatTextView>(R.id.tvResultLabel)
        val btnBack = view.findViewById<AppCompatButton>(R.id.btnBack)

        tvResultLabel.text = arguments?.getString(ARG_TEXT) ?: ""

        btnBack.setOnClickListener {
            parentFragmentManager.popBackStack()
        }
    }
}
