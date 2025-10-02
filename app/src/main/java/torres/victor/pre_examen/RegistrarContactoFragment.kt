package torres.victor.pre_examen

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.fragment.app.Fragment
import torres.victor.pre_examen.R

class RegistrarContactoFragment : Fragment() {

    private lateinit var editTextNombre: EditText
    private lateinit var editTextApellido: EditText
    private lateinit var editTextFechaNacimiento: EditText
    private lateinit var editTextNumero: EditText
    private lateinit var buttonRegistrar: Button

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        // Inflar el layout para este fragmento
        val view = inflater.inflate(R.layout.fragment_registrar_contacto, container, false)

        editTextNombre = view.findViewById(R.id.editTextNombre)
        editTextApellido = view.findViewById(R.id.editTextApellido)
        editTextFechaNacimiento = view.findViewById(R.id.editTextFechaNacimiento)
        editTextNumero = view.findViewById(R.id.editTextNumero)
        buttonRegistrar = view.findViewById(R.id.buttonRegistrar)

        buttonRegistrar.setOnClickListener {
            // Por ahora, solo mostramos un mensaje.
            // Aquí iría la lógica para guardar el contacto.
            val nombre = editTextNombre.text.toString()
            val apellido = editTextApellido.text.toString()

            if (nombre.isNotEmpty() && apellido.isNotEmpty()) {
                Toast.makeText(context, "Contacto $nombre $apellido (simulación de registro)", Toast.LENGTH_SHORT).show()
                // Limpiar campos (opcional)
                editTextNombre.text.clear()
                editTextApellido.text.clear()
                editTextFechaNacimiento.text.clear()
                editTextNumero.text.clear()
            } else {
                Toast.makeText(context, "Nombre y Apellido son requeridos", Toast.LENGTH_SHORT).show()
            }
        }

        return view
    }}
