package torres.victor.pre_examen

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.fragment.app.Fragment
import androidx.navigation.fragment.navArgs
import torres.victor.pre_examen.R

class DetalleContactoFragment : Fragment() {

    // Argumentos pasados desde el fragmento anterior (definidos en mobile_navigation.xml)
    private val args: DetalleContactoFragmentArgs by navArgs()

    private lateinit var valueNombre: TextView
    private lateinit var valueApellido: TextView
    private lateinit var valueFechaNacimiento: TextView
    private lateinit var valueNumero: TextView

    // Datos hardcodeados para el ejemplo (simulando una base de datos o repositorio)
    private val contactosHarcodeados = listOf(
        Contacto(1, "Ana", "García", "10/05/1990", "555-1111"),
        Contacto(2, "Luis", "Martinez", "20/08/1985", "555-2222"),
        Contacto(3, "Laura", "Perez", "15/12/2000", "555-3333"),
        Contacto(4, "Carlos", "Sanchez", "03/03/1995", "555-4444")
    )

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        val view = inflater.inflate(R.layout.fragment_detalle_contacto, container, false)

        valueNombre = view.findViewById(R.id.valueDetalleNombre)
        valueApellido = view.findViewById(R.id.valueDetalleApellido)
        valueFechaNacimiento = view.findViewById(R.id.valueDetalleFechaNacimiento)
        valueNumero = view.findViewById(R.id.valueDetalleNumero)

        val contactoId = args.contactoId
        val contactoSeleccionado = contactosHarcodeados.find { it.id == contactoId }

        contactoSeleccionado?.let {
            valueNombre.text = it.nombre
            valueApellido.text = it.apellido
            valueFechaNacimiento.text = it.fechaNacimiento
            valueNumero.text = it.numero
            // Actualizar el título del AppBar si tienes uno
            // (activity as? AppCompatActivity)?.supportActionBar?.title = "${it.nombre} ${it.apellido}"
        } ?: run {
            // Manejar el caso donde el contacto no se encuentra (opcional)
            valueNombre.text = "Contacto no encontrado"
            valueApellido.text = ""
            valueFechaNacimiento.text = ""
            valueNumero.text = ""
        }

        return view
    }
}
