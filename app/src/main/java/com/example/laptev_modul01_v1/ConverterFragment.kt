package com.example.laptev_modul01_v1

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ArrayAdapter
import android.widget.Toast
import androidx.appcompat.widget.AppCompatButton
import androidx.appcompat.widget.AppCompatEditText
import androidx.appcompat.widget.AppCompatSpinner
import androidx.fragment.app.Fragment
import kotlin.math.pow

class ConverterFragment : Fragment() {

    private lateinit var etInput: AppCompatEditText
    private lateinit var etResult: AppCompatEditText
    private lateinit var spFrom: AppCompatSpinner
    private lateinit var spTo: AppCompatSpinner
    private lateinit var btnCalculate: AppCompatButton
    private lateinit var btnNextScreen: AppCompatButton
    private var lastSummary: String = ""

    //создание разметки экрана
    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        return inflater.inflate(R.layout.fragment_converter, container, false)
    }

    //инициализация элементов и кликов
    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        etInput = view.findViewById(R.id.etInput)
        etResult = view.findViewById(R.id.etResult)
        spFrom = view.findViewById(R.id.spFrom)
        spTo = view.findViewById(R.id.spTo)
        btnCalculate = view.findViewById(R.id.btnCalculate)
        btnNextScreen = view.findViewById(R.id.btnNextScreen)

        setupSpinners()

        btnCalculate.setOnClickListener {
            calculateUnits()
        }

        btnNextScreen.setOnClickListener {
            openResultScreen()
        }
    }

    //настройка выпадающих списков
    private fun setupSpinners() {
        val adapter = ArrayAdapter.createFromResource(
            requireContext(),
            R.array.info_units,
            android.R.layout.simple_spinner_item
        )
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item)
        spFrom.adapter = adapter
        spTo.adapter = adapter
        spTo.setSelection(1)
    }

    //конвертация единиц информации
    private fun calculateUnits() {
        val raw = etInput.text.toString().trim()
        val value = raw.toDoubleOrNull()
        if (value == null) {
            Toast.makeText(requireContext(), getString(R.string.error_empty), Toast.LENGTH_SHORT).show()
            return
        }

        val fromIndex = spFrom.selectedItemPosition
        val toIndex = spTo.selectedItemPosition
        val bytes = value * 1024.0.pow(fromIndex)
        val result = bytes / 1024.0.pow(toIndex)

        val formatted = if (result % 1.0 == 0.0) {
            result.toLong().toString()
        } else {
            String.format("%.4f", result).trimEnd('0').trimEnd('.')
        }

        val fromName = spFrom.selectedItem.toString()
        val toName = spTo.selectedItem.toString()
        etResult.setText(formatted)
        lastSummary = "$raw $fromName = $formatted $toName"
        btnNextScreen.visibility = View.VISIBLE
    }

    //переход на третий экран
    private fun openResultScreen() {
        val fragment = ResultFragment.newInstance(lastSummary)
        parentFragmentManager.beginTransaction().replace(R.id.fragment_container, fragment).addToBackStack(null).commit()
    }
}
