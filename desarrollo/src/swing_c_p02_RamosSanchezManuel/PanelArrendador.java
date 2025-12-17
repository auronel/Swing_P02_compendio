/*
* Proyecto: swing_c_p02_RamosSanchezManuel
* Paquete: swing_c_p02_RamosSanchezManuel
* Archivo: PanelArrendador.java
* Autor/a: Manuel Ramos Sánchez
* Fecha: 27 nov 2025 11:06:06
*
* Descripción:
* Panel de formulario para recoger los datos personales del arrendador:
* nombre, apellidos, DNI y teléfono. Incluye validación mediante
* InputVerifier, máscaras de formato y mnemónicos de teclado.
*
* Licencia:
* [Condiciones de uso/licencia.]
*/
package swing_c_p02_RamosSanchezManuel;

import java.awt.Color;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;
import java.awt.event.KeyEvent;

import javax.swing.BorderFactory;
import javax.swing.InputVerifier;
import javax.swing.JComponent;
import javax.swing.JFormattedTextField;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JTextField;
import javax.swing.SwingConstants;
import javax.swing.UIManager;
import javax.swing.text.MaskFormatter;

/**
 * Panel de formulario con los datos personales del arrendador: nombre,
 * apellidos, DNI y teléfono. Incluye validación de campos mediante máscaras e
 * InputVerifier.
 * 
 * @author Manuel Ramos Sánchez
 * @version 1.0
 * @since 19 nov 2025
 */
public class PanelArrendador extends JPanel {

	/** The label telefono. */
	// Etiquetas y campos de texto para los datos personales del arrendador
	JLabel labelNombre, labelApellidos, labelDni, labelTelefono;

	/** The text apellidos. */
	JTextField textNombre, textApellidos;

	/** The text dni. */
	JFormattedTextField textTelefono, textDni;

	/**
	 * PanelArrendador.
	 */
	public PanelArrendador() {
		// Se usa GridBagLayout para tener un formulario alineado en filas y columnas
		this.setLayout(new GridBagLayout());
		this.iniciarComponentes();
	}

	/**
	 * iniciarComponentes.
	 */
	private void iniciarComponentes() {

		// Crea los campos formateados (máscaras de teléfono y DNI)
		ValidarCampos();

		GridBagConstraints gbc = new GridBagConstraints();
		gbc.insets = new Insets(5, 5, 5, 5);
		gbc.fill = GridBagConstraints.HORIZONTAL;

		// Campo Nombre con mnemónico (Alt+N) y verificador de texto no vacío
		this.labelNombre = new JLabel("Nombre:", SwingConstants.RIGHT);
		this.textNombre = new JTextField(15);
		this.labelNombre.setDisplayedMnemonic(KeyEvent.VK_N);
		this.labelNombre.setLabelFor(textNombre);
		this.textNombre.setToolTipText("Introduce tu nombre");
		this.textNombre.setInputVerifier(campoRelleno);
		// Aplica verificadores de formato a los campos formateados
		this.textTelefono.setInputVerifier(formatoCompleto);
		this.textDni.setInputVerifier(formatoCompleto);

		gbc.gridx = 0;
		gbc.gridy = 0;
		this.add(this.labelNombre, gbc);
		gbc.gridx = 1;
		gbc.gridy = 0;
		this.add(this.textNombre, gbc);

		// Campo Apellidos, también obligatorio con el mismo InputVerifier de texto
		this.labelApellidos = new JLabel("Apellidos:", SwingConstants.RIGHT);
		this.textApellidos = new JTextField(15);
		this.labelApellidos.setDisplayedMnemonic(KeyEvent.VK_A);
		this.labelApellidos.setLabelFor(textApellidos);
		this.textApellidos.setToolTipText("Introduce tus apellidos");
		this.textApellidos.setInputVerifier(campoRelleno);

		gbc.gridx = 0;
		gbc.gridy = 1;
		this.add(this.labelApellidos, gbc);
		gbc.gridx = 1;
		gbc.gridy = 1;
		this.add(this.textApellidos, gbc);

		// Campo DNI con máscara (########U) y verificación de formato completo
		this.labelDni = new JLabel("DNI:", SwingConstants.RIGHT);
		this.labelDni.setDisplayedMnemonic(KeyEvent.VK_D);
		this.labelDni.setLabelFor(textDni);
		gbc.gridx = 0;
		gbc.gridy = 2;
		this.add(this.labelDni, gbc);
		gbc.gridx = 1;
		gbc.gridy = 2;
		this.add(this.textDni, gbc);

		// Campo Teléfono con máscara de 9 dígitos
		this.labelTelefono = new JLabel("Teléfono:", SwingConstants.RIGHT);
		this.labelTelefono.setDisplayedMnemonic(KeyEvent.VK_T);
		this.labelTelefono.setLabelFor(this.textTelefono);
		gbc.gridx = 0;
		gbc.gridy = 3;
		this.add(this.labelTelefono, gbc);
		gbc.gridx = 1;
		gbc.gridy = 3;
		this.add(this.textTelefono, gbc);

	}

	/**
	 * ValidarCampos.
	 */
	private void ValidarCampos() {
		// Campo formateado para teléfono: exactamente 9 dígitos
		try {
			MaskFormatter formatter = new MaskFormatter("#########");
			this.textTelefono = new JFormattedTextField(formatter);
			this.textTelefono.setToolTipText("9 dígitos");
		} catch (java.text.ParseException e) {
			e.printStackTrace();
		}

		// Campo formateado para DNI: 8 números + 1 letra
		try {
			MaskFormatter formatter = new MaskFormatter("########U");
			this.textDni = new JFormattedTextField(formatter);
			this.textDni.setToolTipText("8 números + 1 letra");
		} catch (java.text.ParseException e) {
			e.printStackTrace();
		}
	}

	/** The campo relleno. */
	// Verificador genérico para campos de texto obligatorios (nombre, apellidos)
	InputVerifier campoRelleno = new InputVerifier() {
		@Override
		public boolean verify(JComponent input) {
			JTextField campo = (JTextField) input;
			if (!campo.getText().matches("^[a-zA-Z0-9 áéíóúÁÉÍÓÚñÑ-]+$")) {
				// Marca el campo en rojo y muestra un mensaje de error
				campo.setBorder(BorderFactory.createLineBorder(Color.RED, 2));
				JOptionPane.showMessageDialog(null, "El campo no tiene un valor erroneo.", "Error",
						JOptionPane.ERROR_MESSAGE);
				return false;
			}
			// Restaura el borde por defecto si el valor es válido
			campo.setBorder(UIManager.getLookAndFeel().getDefaults().getBorder("TextField.border"));
			return true;
		}
	};

	/** The formato completo. */
	// Verificador para los campos con máscara (teléfono y DNI)
	InputVerifier formatoCompleto = new InputVerifier() {
		@Override
		public boolean verify(JComponent input) {
			JFormattedTextField campo = (JFormattedTextField) input;
			// isEditValid comprueba que se ha completado toda la máscara
			if (!campo.isEditValid() || campo.getText().contains(" ")) {
				campo.setBorder(BorderFactory.createLineBorder(Color.RED, 2));
				JOptionPane.showMessageDialog(null, "El campo no cumple el formato.", "Error",
						JOptionPane.ERROR_MESSAGE);
				return false;
			}
			campo.setBorder(UIManager.getLookAndFeel().getDefaults().getBorder("TextField.border"));
			return true;
		}
	};

	/**
	 * limpiarCampos.
	 */
	public void limpiarCampos() {
		this.textNombre.setText("");
		this.textApellidos.setText("");
		this.textTelefono.setValue("");
		this.textDni.setValue("");
	}

	// Getters para que otros paneles (como el resumen o el diálogo) accedan a los
	// campos

	/**
	 * getTextNombre.
	 *
	 * @return the textNombre
	 */
	public JTextField getTextNombre() {
		return textNombre;
	}

	/**
	 * getTextApellidos.
	 *
	 * @return the textApellidos
	 */
	public JTextField getTextApellidos() {
		return textApellidos;
	}

	/**
	 * getTextTelefono.
	 *
	 * @return the textTelefono
	 */
	public JFormattedTextField getTextTelefono() {
		return textTelefono;
	}

	/**
	 * getTextDni.
	 *
	 * @return the textDni
	 */
	public JFormattedTextField getTextDni() {
		return textDni;
	}

}
