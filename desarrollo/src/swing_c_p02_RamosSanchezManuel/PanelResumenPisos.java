/*
* Proyecto: swing_c_p02_RamosSanchezManuel
* Paquete: swing_c_p02_RamosSanchezManuel
* Archivo: PanelResumenPisos.java
* Autor/a: Manuel Ramos Sánchez
* Fecha: 27 nov 2025 11:06:06
*
* Descripción:
* Panel que muestra un resumen de todos los datos introducidos en
* el formulario de alta de pisos. Organiza la información en dos
* pestañas: datos del arrendador y datos del inmueble/niños.
*
* Licencia:
* [Condiciones de uso/licencia.]
*/
package swing_c_p02_RamosSanchezManuel;

import java.awt.BorderLayout;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;

import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JTabbedPane;

/**
 * Panel que muestra un resumen de los datos introducidos en el formulario de
 * alta de pisos. Organiza la información en dos pestañas: datos del arrendador
 * y datos del inmueble/niños.
 * 
 * @author Manuel Ramos Sánchez
 * @version 1.0
 * @since 19 nov 2025
 */
public class PanelResumenPisos extends JPanel {

	/** The pestanas. */
	// Contenedor de pestañas para separar resumen del arrendador e inmueble
	private JTabbedPane pestanas;

	/** The label extras. */
	// Etiquetas que muestran el resumen de todos los campos del formulario
	private JLabel labelNombre, labelApellidos, labelDni, labelTelefono, labelDireccion, labelProvincia, labelFechaAlta,
			labelFechaFinal, labelHuespedes, labelDormitorios, labelBanios, labelCamas, labelNinios, labelPrecio,
			labelEdad, labelExtras;

	/**
	 * PanelResumenPisos.
	 */
	public PanelResumenPisos() {
		// Un único BorderLayout, las pestañas se colocan en el centro
		this.setLayout(new BorderLayout());
		this.pestanas = new JTabbedPane();

		iniciarComponentes();
	}

	/**
	 * iniciarComponentes.
	 */
	private void iniciarComponentes() {
		// Pestaña con el resumen de los datos del arrendador
		JPanel pestanaArrendador = new JPanel();
		pestanaArrendador.setLayout(new GridBagLayout());
		GridBagConstraints gbcArrendador = new GridBagConstraints();
		gbcArrendador.gridx = 0;
		gbcArrendador.fill = GridBagConstraints.HORIZONTAL;
		gbcArrendador.anchor = GridBagConstraints.CENTER;

		this.labelNombre = new JLabel();
		this.labelApellidos = new JLabel();
		this.labelDni = new JLabel();
		this.labelTelefono = new JLabel();

		JLabel[] arrLabels = { labelNombre, labelApellidos, labelDni, labelTelefono };

		// Coloca las etiquetas de arrendador una debajo de otra
		for (int i = 0; i < arrLabels.length; i++) {
			gbcArrendador.gridy = i;
			pestanaArrendador.add(arrLabels[i], gbcArrendador);
		}

		// Pestaña con el resumen de inmueble, precio y datos de niños
		JPanel pestanaInmueble = new JPanel();
		pestanaInmueble.setLayout(new GridBagLayout());
		GridBagConstraints gbcInmueble = new GridBagConstraints();
		gbcInmueble.gridx = 0;
		gbcInmueble.fill = GridBagConstraints.HORIZONTAL;
		gbcInmueble.anchor = GridBagConstraints.CENTER;

		this.labelDireccion = new JLabel();
		this.labelProvincia = new JLabel();
		this.labelFechaAlta = new JLabel();
		this.labelFechaFinal = new JLabel();
		this.labelHuespedes = new JLabel();
		this.labelDormitorios = new JLabel();
		this.labelBanios = new JLabel();
		this.labelCamas = new JLabel();
		this.labelNinios = new JLabel();
		this.labelPrecio = new JLabel();
		this.labelEdad = new JLabel();
		this.labelExtras = new JLabel();

		JLabel[] labels = { labelDireccion, labelProvincia, labelFechaAlta, labelFechaFinal, labelHuespedes,
				labelDormitorios, labelBanios, labelCamas, labelNinios, labelPrecio, labelEdad, labelExtras };

		for (int i = 0; i < labels.length; i++) {
			// Coloca las etiquetas de inmueble y niños en una columna
			gbcInmueble.gridy = i;
			pestanaInmueble.add(labels[i], gbcInmueble);
		}

		// Añade las dos pestañas al JTabbedPane
		this.pestanas.addTab("Arrendador", pestanaArrendador);
		this.pestanas.addTab("Inmueble", pestanaInmueble);

		// El contenedor de pestañas ocupa todo el panel
		this.add(this.pestanas, BorderLayout.CENTER);
	}

	// Actualiza el resumen de la pestaña “Arrendador” con los datos introducidos en
	/**
	 * setResumenArrendador.
	 *
	 * @param nombre    the nombre
	 * @param apellidos the apellidos
	 * @param dni       the dni
	 * @param telefono  the telefono
	 */
	// el formulario
	public void setResumenArrendador(String nombre, String apellidos, String dni, String telefono) {
		this.labelNombre.setText("Nombre: " + nombre);
		this.labelApellidos.setText("Apellidos: " + apellidos);
		this.labelDni.setText("DNI: " + dni);
		this.labelTelefono.setText("Teléfono: " + telefono);
	}

	// Actualiza los datos de la pestaña “Inmueble” con la información del
	/**
	 * setResumenInmueble.
	 *
	 * @param direccion   the direccion
	 * @param provincia   the provincia
	 * @param fechaAlta   the fecha alta
	 * @param fechaFinal  the fecha final
	 * @param huespedes   the huespedes
	 * @param dormitorios the dormitorios
	 * @param banios      the banios
	 * @param camas       the camas
	 * @param ninios      the ninios
	 */
	// formulario
	public void setResumenInmueble(String direccion, String provincia, String fechaAlta, String fechaFinal,
			String huespedes, String dormitorios, String banios, String camas, String ninios) {
		this.labelDireccion.setText("Dirección: " + direccion);
		this.labelProvincia.setText("Provincia: " + provincia);
		this.labelFechaAlta.setText("Fecha de alta: " + fechaAlta);
		this.labelFechaFinal.setText("Fecha final: " + fechaFinal);
		this.labelHuespedes.setText("Huéspedes: " + huespedes);
		this.labelDormitorios.setText("Dormitorios: " + dormitorios);
		this.labelBanios.setText("Baños: " + banios);
		this.labelCamas.setText("Camas: " + camas);
		this.labelNinios.setText("Niños: " + ninios);
	}

	/**
	 * setResumenNinios.
	 *
	 * @param edad   the edad
	 * @param extras the extras
	 */
	// Actualiza los datos de niños dentro del resumen de inmueble
	public void setResumenNinios(String edad, String extras) {
		this.labelEdad.setText("Edad: " + edad);
		this.labelExtras.setText("Extras: " + extras);
	}

	/**
	 * Se utiliza para borrar cualquier dato mostrado del arrendador, inmueble y
	 * niños.
	 */
	public void limpiarResumen() {
		// Arrendador
		this.labelNombre.setText("");
		this.labelApellidos.setText("");
		this.labelDni.setText("");
		this.labelTelefono.setText("");

		// Inmueble + niños
		this.labelDireccion.setText("");
		this.labelProvincia.setText("");
		this.labelFechaAlta.setText("");
		this.labelFechaFinal.setText("");
		this.labelHuespedes.setText("");
		this.labelDormitorios.setText("");
		this.labelBanios.setText("");
		this.labelCamas.setText("");
		this.labelNinios.setText("");
		this.labelPrecio.setText("");
		this.labelEdad.setText("");
		this.labelExtras.setText("");
	}

}
