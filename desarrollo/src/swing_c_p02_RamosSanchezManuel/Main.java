/*
* Proyecto: swing_c_p02_RamosSanchezManuel
* Paquete: swing_c_p02_RamosSanchezManuel
* Archivo: Main.java
* Autor/a: Manuel Ramos Sánchez
* Fecha: 27 nov 2025 11:06:05
*
* Descripción:
* Clase de entrada que configura el entorno de la aplicación
* (colores de etiquetas y paneles mediante UIManager) y lanza
* la ventana principal de gestión de apartamentos turísticos
*
* Licencia:
* [Condiciones de uso/licencia.]
*/
package swing_c_p02_RamosSanchezManuel;

import java.awt.Color;

import javax.swing.UIManager;

/**
 * Clase principal de la aplicación. Configura el aspecto global (colores) y
 * lanza la ventana principal de gestión de apartamentos turísticos.
 *
 * @author Manuel Ramos Sánchez
 * @version 1.0
 * @since 19 nov 2025
 */
public class Main {

	/**
	 * Punto de entrada de la aplicación. Establece los colores por defecto y crea
	 * la ventana principal.
	 */
	public static void main(String[] args) {
		// Establece el color de texto por defecto para todas las etiquetas (JLabel)
		UIManager.put("Label.foreground", new Color(0x051122));

		// Establece el color de fondo por defecto para todos los paneles (JPanel)
		UIManager.put("Panel.background", new Color(0x7EA1C4));

		// Crea y muestra la ventana principal de la aplicación
		VentanaPrincipal v = new VentanaPrincipal();
	}
}
