package torres.victor.pre_examen

import android.os.Parcelable

data class Contacto(
    val id: Int, // Un ID único para cada contacto
    val nombre: String,
    val apellido: String,
    val fechaNacimiento: String,
    val numero: String
);