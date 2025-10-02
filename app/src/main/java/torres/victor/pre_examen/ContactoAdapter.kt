package torres.victor.pre_examen

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import torres.victor.pre_examen.R

class ContactoAdapter(
    private var contactos: List<Contacto>,
    private val onItemClicked: (Contacto) -> Unit // Lambda para manejar clics
) : RecyclerView.Adapter<ContactoAdapter.ContactoViewHolder>() {

    // ViewHolder: Mantiene las referencias a las vistas de cada item
    inner class ContactoViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val nombreTextView: TextView = itemView.findViewById(R.id.textViewNombreContacto)
        val numeroTextView: TextView = itemView.findViewById(R.id.textViewNumeroContacto)

        fun bind(contacto: Contacto) {
            nombreTextView.text = "${contacto.nombre} ${contacto.apellido}"
            numeroTextView.text = contacto.numero
            itemView.setOnClickListener {
                onItemClicked(contacto) // Llama a la lambda cuando se hace clic
            }
        }
    }

    // Crea nuevas vistas (invocado por el layout manager)
    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ContactoViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_contacto, parent, false)
        return ContactoViewHolder(view)
    }

    // Reemplaza el contenido de una vista (invocado por el layout manager)
    override fun onBindViewHolder(holder: ContactoViewHolder, position: Int) {
        holder.bind(contactos[position])
    }            // Retorna el tamaño de tu dataset (invocado por el layout manager)
    override fun getItemCount() = contactos.size

    // Función para actualizar la lista de contactos en el adaptador
    fun updateContactos(newContactos: List<Contacto>) {
        contactos = newContactos
        notifyDataSetChanged() // Notifica al RecyclerView que los datos cambiaron
    }
}
