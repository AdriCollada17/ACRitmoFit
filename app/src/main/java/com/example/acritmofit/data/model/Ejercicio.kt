package com.example.acritmofit.data.model

import com.google.firebase.firestore.DocumentId
import com.google.firebase.firestore.PropertyName

data class Ejercicio(
    @DocumentId val nombre: String = "",
    val descripcion: String,
    val musculo: String,
    val repeticiones: String
){
    constructor() : this(nombre = "", descripcion = "", musculo = "", repeticiones = "")
}
