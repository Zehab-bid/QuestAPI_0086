package com.example.mydatasiswa.uicontroller.route

import com.example.myapplication.uicontroller.route.DestinasiNavigasi
import com.example.mydatasiswa.R

object DestinasiDetail: DestinasiNavigasi {
    override val route = "detail_siswa"
    override val titleRes = R.string.detail_siswa
    const val itemIdArg = "idSiswa"
    val routeWithArgs = "$route/{$itemIdArg}"
}