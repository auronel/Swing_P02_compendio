/*
* Proyecto: swing_c_p02_RamosSanchezManuel
* Paquete: swing_c_p02_RamosSanchezManuel
* Archivo: CabeceraAltaPisos.java
* Autor/a: Manuel Ramos Sánchez
* Fecha: 27 nov 2025 11:06:06
*
* Descripción:
* Panel decorativo que se coloca en la parte superior del diálogo
* de alta de pisos para mostrar el título o información introductoria.
*
* Licencia:
* [Condiciones de uso/licencia.]
*/
package swing_c_p02_RamosSanchezManuel;

import java.awt.Color;
import java.awt.Font;

import javax.swing.BorderFactory;
import javax.swing.JLabel;
import javax.swing.JPanel;

/**
 * Cabecera decorativa del formulario de alta de pisos. Se utiliza en la parte
 * superior del diálogo principal para mostrar el título o información
 * introductoria.
 * 
 * @author Manuel Ramos Sánchez
 * @version 1.0
 * @since 19 nov 2025
 */
public class CabeceraAltaPisos extends JPanel {

	/** The titulo. */
	JLabel titulo;

	/**
	 * CabeceraAltaPisos.
	 */
	public CabeceraAltaPisos() {

		this.setBorder(BorderFactory.createLineBorder(Color.DARK_GRAY, 2));
		this.setBackground(Color.ORANGE);

		this.iniciarComponentes();
	}

	/**
	 * iniciarComponentes.
	 */
	private void iniciarComponentes() {
		this.titulo = new JLabel("Pisos Indalo");
		this.titulo.setFont(new Font("Arial", Font.BOLD, 32));

		this.add(this.titulo);
	}
}
