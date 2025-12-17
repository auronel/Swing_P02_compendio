/*
* Proyecto: swing_c_p02_RamosSanchezManuel
* Paquete: swing_c_p02_RamosSanchezManuel
* Archivo: JdialogPisos.java
* Autor/a: Manuel Ramos Sánchez
* Fecha: 27 nov 2025 11:06:05
*
* Descripción:
* Diálogo modal de alta de pisos. Contiene formularios para
* datos del arrendador e inmueble, botones de acción (imprimir,
* nuevo, guardar) y un panel de resumen con pestañas. Valida
* campos obligatorios antes de guardar.
*
* Licencia:
* [Condiciones de uso/licencia.]
*/
package swing_c_p02_RamosSanchezManuel;

import java.awt.BorderLayout;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.Image;
import java.awt.Insets;
import java.awt.Toolkit;

import javax.swing.BoxLayout;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JDialog;
import javax.swing.JFrame;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.SwingUtilities;

/**
 * Diálogo modal para dar de alta pisos. Contiene los formularios de datos del
 * arrendador y del inmueble, así como un panel de resumen e iconos para
 * imprimir, crear un nuevo registro y guardar.
 * 
 * @author Manuel Ramos Sánchez
 * @version 1.0
 * @since 19 nov 2025
 */
public class JdialogPisos extends JDialog {

	// Botones de acción del diálogo (imprimir resumen, limpiar formulario y
	/** The boton guardar. */
	// guardar)
	private JButton botonImprimir, botonNuevo, botonGuardar;
	// Panel con los datos del arrendador; se guarda como atributo para poder
	// acceder a sus campos (por ejemplo, para dar foco o limpiar) desde otros
	/** The arrendador. */
	// métodos.
	private PanelArrendador arrendador;

	/**
	 * JdialogPisos.
	 *
	 * @param parent the parent
	 * @param titulo the titulo
	 * @param modal  the modal
	 */
	public JdialogPisos(JFrame parent, String titulo, boolean modal) {
		// JDialog modal asociado a la ventana principal
		super(parent, titulo, modal);
		this.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

		// Calcula el tamaño útil de la pantalla, excluyendo barras del sistema
		Dimension screenSize = Toolkit.getDefaultToolkit().getScreenSize();
		Insets screenInsets = Toolkit.getDefaultToolkit().getScreenInsets(getGraphicsConfiguration());
		int width = screenSize.width - screenInsets.left - screenInsets.right;
		int height = screenSize.height - screenInsets.top - screenInsets.bottom;

		// El diálogo ocupa toda el área útil disponible
		setSize(width, height);
		setLocation(screenInsets.left, screenInsets.top);

		iniciarComponentes();
	}

	/**
	 * iniciarComponentes.
	 */
	private void iniciarComponentes() {
		// Cabecera decorativa con el título del formulario
		CabeceraAltaPisos cabecera = new CabeceraAltaPisos();
		// Panel de datos personales del arrendador
		this.arrendador = new PanelArrendador();
		// Panel con los datos del inmueble (dirección, fechas, spinners, etc.)
		PanelInmueble inmueble = new PanelInmueble();
		// Panel que muestra un resumen de todos los datos introducidos
		PanelResumenPisos resumen = new PanelResumenPisos();
		// Panel de datos adicionales para niños, gestionado desde PanelInmueble
		PanelNinios ninios = inmueble.getPanelNinios();

		// Botón para generar el resumen en el panel inferior
		this.botonImprimir = new JButton();
		ImageIcon iconoImprimir = new ImageIcon(getClass().getResource("/recursos/imprimir.png"));
		Image imprimir = iconoImprimir.getImage().getScaledInstance(50, 50, Image.SCALE_SMOOTH);
		this.botonImprimir = new JButton(new ImageIcon(imprimir));
		this.botonImprimir.setContentAreaFilled(false);
		this.botonImprimir.setFocusPainted(false);
		this.botonImprimir.setToolTipText("Imprimir datos");

		// Botón para limpiar el formulario y empezar un nuevo registro
		this.botonNuevo = new JButton();
		ImageIcon iconoNuevo = new ImageIcon(getClass().getResource("/recursos/altaPiso.png"));
		Image nuevo = iconoNuevo.getImage().getScaledInstance(50, 50, Image.SCALE_SMOOTH);
		this.botonNuevo = new JButton(new ImageIcon(nuevo));
		this.botonNuevo.setContentAreaFilled(false);
		this.botonNuevo.setFocusPainted(false);
		this.botonNuevo.setToolTipText("Añadir nuevo cliente");

		// Botón para validar los datos y “guardar” el registro
		this.botonGuardar = new JButton();
		ImageIcon iconoGuardar = new ImageIcon(getClass().getResource("/recursos/guardar.png"));
		Image guardar = iconoGuardar.getImage().getScaledInstance(50, 50, Image.SCALE_SMOOTH);
		this.botonGuardar = new JButton(new ImageIcon(guardar));
		this.botonGuardar.setContentAreaFilled(false);
		this.botonGuardar.setFocusPainted(false);
		this.botonGuardar.setToolTipText("Guardar el registro");

		this.botonGuardar.addActionListener(e -> {
			// Antes de guardar se valida el panel del inmueble
			boolean okInmueble = inmueble.validarCamposObligatorios();

			if (okInmueble) {
				JOptionPane.showMessageDialog(this, "Registro guardado.", "Registro exitoso",
						JOptionPane.INFORMATION_MESSAGE);
			} else {
				JOptionPane.showMessageDialog(this, "Revisa los campos marcados en rojo antes de guardar.",
						"Error de validación", JOptionPane.ERROR_MESSAGE);
			}
		});

		// Panel central con los dos formularios en horizontal
		JPanel formularios = new JPanel();
		formularios.setLayout(new BoxLayout(formularios, BoxLayout.X_AXIS));
		formularios.add(arrendador);
		formularios.add(inmueble);

		// Panel inferior con los botones de acción (imprimir, nuevo, guardar)
		JPanel accionesDialog = new JPanel();
		accionesDialog.setLayout(new FlowLayout());
		accionesDialog.add(this.botonImprimir);
		accionesDialog.add(this.botonNuevo);
		accionesDialog.add(this.botonGuardar);

		// Al pulsar imprimir se actualiza el panel de resumen con todos los datos
		// actuales
		this.botonImprimir.addActionListener(e -> {
			resumen.setResumenArrendador(arrendador.getTextNombre().getText(), arrendador.getTextApellidos().getText(),
					arrendador.getTextDni().getText(), arrendador.getTextTelefono().getText());

			resumen.setResumenInmueble(inmueble.getTextfieldDireccion(), inmueble.getComboProvincias(),
					inmueble.getSpinnerFechaAlta(), inmueble.getSpinnerFechaFinal(), inmueble.getSpinnerHuespedes(),
					inmueble.getSpinnerDormitorios(), inmueble.getSpinnerBanios(), inmueble.getSpinnerCamas(),
					inmueble.getNiniosCheck());

			resumen.setResumenNinios(ninios.getSpinnerEdad(), ninios.getTextfieldExtras());
		});

		// Botón nuevo: limpia ambos formularios para introducir un registro desde cero
		this.botonNuevo.addActionListener(e -> {
			arrendador.limpiarCampos();
			inmueble.limpiarCampos();
			resumen.limpiarResumen();
		});

		JPanel zonaInferior = new JPanel(new BorderLayout());
		zonaInferior.add(accionesDialog, BorderLayout.NORTH);
		zonaInferior.add(resumen, BorderLayout.CENTER);

		getContentPane().add(cabecera, BorderLayout.NORTH);
		getContentPane().add(formularios, BorderLayout.CENTER);
		getContentPane().add(zonaInferior, BorderLayout.SOUTH);

		// Al abrir el diálogo, el foco se coloca en el nombre del arrendador
		SwingUtilities.invokeLater(() -> arrendador.getTextNombre().requestFocusInWindow());

		// Permite activar el botón Guardar pulsando Enter
		getRootPane().setDefaultButton(this.botonGuardar);
	}
}
