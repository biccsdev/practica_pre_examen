package torres.victor.pre_examen

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.navigation.fragment.findNavController
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import torres.victor.pre_examen.R

class MostrarContactosFragment : Fragment() {

    private lateinit var recyclerViewContactos: RecyclerView
    private lateinit var contactoAdapter: ContactoAdapter
    private var listaDeContactosHarcodeada = mutableListOf<Contacto>()

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        val view = inflater.inflate(R.layout.fragment_mostrar_contactos, container, false)

        recyclerViewContactos = view.findViewById(R.id.recyclerViewContactos)
        recyclerViewContactos.layoutManager = LinearLayoutManager(context)

        // Datos hardcodeados
        cargarContactosHarcodeados()

        // Inicializar el adaptador con la lista y el manejador de clics
        contactoAdapter = ContactoAdapter(listaDeContactosHarcodeada) { contactoSeleccionado ->
            // Navegar al fragmento de detalle cuando se hace clic en un item
            val action = MostrarContactosFragmentDirections.actionMostrarContactosFragmentToDetalleContactoFragment(contactoSeleccionado.id)
            // También podrías pasar el objeto Contacto completo si es Parcelable y lo configuras en el nav_graph
            // val action = MostrarContactosFragmentDirections.actionMostrarContactosFragmentToDetalleContactoFragment(contactoSeleccionado)
            findNavController().navigate(action)
        }
        recyclerViewContactos.adapter = contactoAdapter

        return view
    }

    private fun cargarContactosHarcodeados() {
        // Limpiar la lista antes de agregar para evitar duplicados si este método se llama varias veces
        listaDeContactosHarcodeada.clear()
        listaDeContactosHarcodeada.add(Contacto(1, "Ana", "García", "10/05/1990", "555-1111"))
        listaDeContactosHarcodeada.add(Contacto(2, "Luis", "Martinez", "20/08/1985", "555-2222"))
        listaDeContactosHarcodeada.add(Contacto(3, "Laura", "Perez", "15/12/2000", "555-3333"))
        listaDeContactosHarcodeada.add(Contacto(4, "Carlos", "Sanchez", "03/03/1995", "555-4444"))
    }

    // Opcional: Si los datos pueden cambiar y necesitas refrescar la lista
    override fun onResume() {
        super.onResume()
        // Aquí podrías recargar los datos si fuera necesario
        // y luego notificar al adaptador:
        // contactoAdapter.updateContactos(listaDeContactosHarcodeada)
    }
}
