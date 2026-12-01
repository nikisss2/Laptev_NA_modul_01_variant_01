package com.example.laptev_modul01_v1

import android.content.Context
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.appcompat.widget.AppCompatButton
import androidx.fragment.app.Fragment

class WelcomeFragment : Fragment() {

    //создание разметки экрана
    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        return inflater.inflate(R.layout.fragment_welcome, container, false)
    }

    //сохранение входа и переход на второй экран
    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val btnEnter = view.findViewById<AppCompatButton>(R.id.btnEnter)
        btnEnter.setOnClickListener {
            val prefs = requireActivity().getSharedPreferences("app_prefs", Context.MODE_PRIVATE)
            prefs.edit().putBoolean("is_logged_in", true).apply()

            parentFragmentManager.beginTransaction()
                .replace(R.id.fragment_container, ConverterFragment())
                .addToBackStack(null)
                .commit()
        }
    }
}
