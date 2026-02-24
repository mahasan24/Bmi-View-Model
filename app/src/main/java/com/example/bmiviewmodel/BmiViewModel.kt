package com.example.bmiviewmodel

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel

class BmiViewModel : ViewModel() {
    var height by mutableStateOf("")
    var weight by mutableStateOf("")

    val bmi: String
        get() {
            val heightValue = height.toFloatOrNull()
            val weightValue = weight.toFloatOrNull()

            return if (heightValue != null && weightValue != null && heightValue > 0) {
                val bmiValue = weightValue / (heightValue * heightValue)
                "%.1f".format(bmiValue)
            } else {
                ""
            }
        }
}