package com.au.myfirebase.viewmodel

import androidx.lifecycle.ViewModel
import com.au.myfirebase.repositori.RepositorySiswa
import com.au.myfirebase.modeldata.DetailSiswa
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.getValue
import androidx.compose.runtime.setValue
import com.au.myfirebase.modeldata.UIStateSiswa
import com.au.myfirebase.modeldata.toDataSiswa

class EntryViewModel(
    private val repositorySiswa: RepositorySiswa
) : ViewModel() {

    var uiStateSiswa by mutableStateOf(UIStateSiswa())
        private set

    private fun validasiInput(
        uiState: DetailSiswa = uiStateSiswa.detailSiswa
    ): Boolean {
        with(uiState) {
            return nama.isNotBlank() &&
                    alamat.isNotBlank() &&
                    telpon.isNotBlank()
        }
    }

    fun updateUiState(detailSiswa: DetailSiswa) {
        uiStateSiswa =
            UIStateSiswa(
                detailSiswa = detailSiswa,
                isEntryValid = validasiInput(detailSiswa)
            )
    }

    suspend fun addSiswa() {
        if (validasiInput()) {
            repositorySiswa.postDataSiswa(
                uiStateSiswa.detailSiswa.toDataSiswa()
            )
        }
    }
}