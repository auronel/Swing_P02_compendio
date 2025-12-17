/*
* Proyecto: swing_c_p02_RamosSanchezManuel
* Paquete: swing_c_p02_RamosSanchezManuel
* Archivo: ImagenesPisos.java
* Autor/a: Manuel Ramos Sánchez
* Fecha: 27 nov 2025 11:06:06
*
* Descripción:
* Panel que muestra una pequeña galería de imágenes de pisos
* cargadas desde los recursos del proyecto, escaladas y presentadas
* en forma de fila horizontal mediante JLabel.
*
* Licencia:
* [Condiciones de uso/licencia.]
*/
package swing_c_p02_RamosSanchezManuel;

import java.awt.FlowLayout;
import java.awt.Image;

import javax.swing.ImageIcon;
import javax.swing.JLabel;
import javax.swing.JPanel;

/**
 * Panel que muestra una pequeña galería de imágenes de pisos utilizando varios
 * JLabel con iconos escalados.
 * 
 * @author Manuel Ramos Sánchez
 * @version 1.0
 * @since 19 nov 2025
 */
public class ImagenesPisos extends JPanel {

	/**
	 * ImagenesPisos.
	 */
	public ImagenesPisos() {
		iniciarComponentes();
	}

	/**
	 * iniciarComponentes.
	 */
	private void iniciarComponentes() {

		// Panel interno con FlowLayout para colocar las imágenes en fila
		JPanel panelImagenes = new JPanel(new FlowLayout());
		// Rutas de las imágenes que se van a mostrar (deben existir en /recursos)
		String[] archivos = { "/recursos/piso1.jpg", "/recursos/piso2.jpg", "/recursos/piso3.jpg" };
		ImageIcon[] imagenes = new ImageIcon[archivos.length];

		// Carga cada imagen, la escala y la añade como JLabel al panel
		for (String archivo : archivos) {
			ImageIcon icono = new ImageIcon(getClass().getResource(archivo));
			Image img = icono.getImage().getScaledInstance(100, 70, Image.SCALE_SMOOTH);

			JLabel label = new JLabel(new ImageIcon(img));
			label.setHorizontalAlignment(JLabel.CENTER);

			panelImagenes.add(label);
			// Añade el panel de imágenes al panel principal
			this.add(panelImagenes);
		}

	}
}
