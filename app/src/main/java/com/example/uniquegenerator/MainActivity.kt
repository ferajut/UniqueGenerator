package com.example.uniquegenerator

import android.os.Bundle
import android.view.View
import androidx.appcompat.app.AppCompatActivity
import com.example.uniquegenerator.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding

    companion object {
        private const val MIN_COUNT = 1
        private const val MAX_COUNT = 10_000
        private const val PREVIEW_LIMIT = 200
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)
        binding.btnGenerate.setOnClickListener { onGenerateClicked() }
    }

    private fun onGenerateClicked() {
        hideError()
        hideResult()

        val count = parseCount() ?: return
        val min   = parseMin()   ?: return
        val max   = parseMax()   ?: return

        if (min > max) {
            showError("Минимальное значение не может быть больше максимального")
            return
        }

        val rangeSize = max.toLong() - min.toLong() + 1
        if (rangeSize < count) {
            showError("Диапазон содержит $rangeSize чисел, а запрошено $count уникальных")
            return
        }

        val numbers = UniqueNumberGenerator.generate(count, min, max)
        showResult(numbers, count)
    }

    private fun parseCount(): Int? {
        val text = binding.etCount.text.toString().trim()
        if (text.isEmpty()) { showError("Введите количество чисел"); return null }
        val value = text.toIntOrNull()
        if (value == null || value < MIN_COUNT || value > MAX_COUNT) {
            showError("Количество должно быть от $MIN_COUNT до $MAX_COUNT")
            return null
        }
        return value
    }

    private fun parseMin(): Int? {
        val text = binding.etMin.text.toString().trim()
        if (text.isEmpty()) { showError("Введите минимальное значение"); return null }
        return text.toIntOrNull() ?: run { showError("Некорректное минимальное значение"); null }
    }

    private fun parseMax(): Int? {
        val text = binding.etMax.text.toString().trim()
        if (text.isEmpty()) { showError("Введите максимальное значение"); return null }
        return text.toIntOrNull() ?: run { showError("Некорректное максимальное значение"); null }
    }

    private fun showResult(numbers: List<Int>, totalCount: Int) {
        val preview = numbers.take(PREVIEW_LIMIT)
        val text = buildString {
            append("Сгенерировано $totalCount уникальных чисел")
            if (totalCount > PREVIEW_LIMIT) append(" (показаны первые $PREVIEW_LIMIT):")
            else append(":")
            append("\n")
            append(preview.joinToString(", "))
        }
        binding.tvResult.text = text
        binding.tvResult.visibility = View.VISIBLE
    }

    private fun showError(message: String) {
        binding.tvError.text = message
        binding.tvError.visibility = View.VISIBLE
    }

    private fun hideError()  { binding.tvError.visibility  = View.GONE }
    private fun hideResult() { binding.tvResult.visibility = View.GONE }
}