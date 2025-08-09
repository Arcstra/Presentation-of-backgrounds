package com.example.presentationofbackgrounds.viewmodels

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.presentationofbackgrounds.backgrounds.Backgrounds
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

class ViewerViewModel : ViewModel() {
    private val _variants = MutableStateFlow(List(Backgrounds.all.size) { 0 })
    private val _bgIndex  = MutableStateFlow(0)

    val variants: StateFlow<List<Int>> = _variants
    val bgIndex: StateFlow<Int>        = _bgIndex

    fun getVariants(): List<Int> = _variants.value

    fun setVariant(index: Int, newVariant: Int) {
        _variants.update { variants ->
            variants.mapIndexed { ind, i ->
                if (index == ind)
                    newVariant
                else
                    i
            }
        }
    }

    fun setBackground(bgIndex: Int) = viewModelScope.launch {
        _bgIndex.value  = bgIndex
    }
}