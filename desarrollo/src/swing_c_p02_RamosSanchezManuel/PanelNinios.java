/*
* Proyecto: swing_c_p02_RamosSanchezManuel
* Paquete: swing_c_p02_RamosSanchezManuel
* Archivo: PanelNinios.java
* Autor/a: Manuel Ramos Sánchez
* Fecha: 27 nov 2025 11:06:05
*
* Descripción:
* Panel auxiliar para introducir datos sobre niños: edad y extras
* asociados (cuna o cama supletoria). Se activa solo si el usuario
* marca la opción "¿Niños?" en el panel de inmueble.
*
* Licencia:
* [Condiciones de uso/licencia.]
*/
package swing_c_p02_RamosSanchezManuel;

import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;
import java.awt.event.FocusEvent;
import java.awt.event.FocusListener;

import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JSpinner;
import javax.swing.JTextField;
import javax.swing.SpinnerNumberModel;

/**
 * Panel auxiliar para introducir información sobre niños: edad y extras
 * asociados (cuna o cama supletoria). Se activa solo cuando en el panel del
 * inmueble se marca la opción de niños.
 * 
 * @author Manuel Ramos Sánchez
 * @version 1.0
 * @since 19 nov 2025
 */
public class PanelNinios extends JPanel {

	/** The spinner edad. */
	// Edad del niño y texto con el extra asociado (cuna o cama supletoria)
	private JSpinner spinnerEdad;

	/** The textfield extras. */
	private JTextField textfieldExtras;

	/** The label extras. */
	private JLabel labelEdad, labelExtras;

	/**
	 * PanelNinios.
	 */
	public PanelNinios() {
		iniciarComponentes();
	}

	/**
	 * iniciarComponentes.
	 */
	private void iniciarComponentes() {
		// Layout en rejilla para alinear etiqueta y campo en filas
		this.setLayout(new GridBagLayout());
		GridBagConstraints gbc = new GridBagConstraints();
		gbc.insets = new Insets(5, 5, 5, 5);
		gbc.fill = GridBagConstraints.HORIZONTAL;

		// Spinner de edad, desactivado por defecto hasta marcar
		this.labelEdad = new JLabel("Edad:");
		this.labelEdad.setLabelFor(spinnerEdad);
		this.spinnerEdad = new JSpinner(new SpinnerNumberModel(1, 1, 10, 1));
		this.spinnerEdad.setEnabled(false);
		// Campo de extras (cuna o cama supletoria), solo lectura y desactivado por
		// defecto
		this.labelExtras = new JLabel("Extras:");
		this.textfieldExtras = new JTextField(8);
		this.labelExtras.setLabelFor(textfieldExtras);
		this.textfieldExtras.setEditable(false);
		this.textfieldExtras.setEnabled(false);

		// Cuando el campo extras gana el foco, se calcula automáticamente el texto
		// según la edad
		this.textfieldExtras.addFocusListener(new FocusListener() {

			@Override
			public void focusLost(FocusEvent e) {

			}

			@Override
			public void focusGained(FocusEvent e) {
				// Si el niño tiene menos de 4 años cuna, si no cama pequeña supletoria
				if ((int) spinnerEdad.getValue() < 4) {
					textfieldExtras.setText("Cuna");
				} else {
					textfieldExtras.setText("Cama pequeña supletoria");
				}
			}
		});

		// Edad
		gbc.gridx = 0;
		gbc.gridy = 0;
		gbc.weightx = 0;
		this.add(this.labelEdad, gbc);
		gbc.gridx = 1;
		gbc.gridy = 0;
		gbc.weightx = 1.0;
		this.add(this.spinnerEdad, gbc);

		// Extras
		gbc.gridx = 0;
		gbc.gridy = 1;
		gbc.weightx = 0;
		this.add(this.labelExtras, gbc);
		gbc.gridx = 1;
		gbc.gridy = 1;
		gbc.weightx = 1.0;
		this.add(this.textfieldExtras, gbc);
	}

	/**
	 * activarDesactivar.
	 *
	 * @param enabled the enabled
	 */
	// Activa o desactiva el panel completo en función de si hay niños
	public void activarDesactivar(boolean enabled) {
		this.spinnerEdad.setEnabled(enabled);
		this.textfieldExtras.setEnabled(enabled);
		if (!enabled) {
			textfieldExtras.setText("");
		}
	}

	/**
	 * limpiarCampos.
	 */
	// Restaura el panel a su estado inicial
	public void limpiarCampos() {
		this.spinnerEdad.setValue(1);
		this.textfieldExtras.setText("");
		this.activarDesactivar(false);
	}

	// Getters para que el panel de resumen pueda mostrar la edad y el extra

	/**
	 * getSpinnerEdad.
	 *
	 * @return the spinnerEdad
	 */
	public String getSpinnerEdad() {
		return spinnerEdad.getValue().toString();
	}

	/**
	 * getTextfieldExtras.
	 *
	 * @return the textfieldExtras
	 */
	public String getTextfieldExtras() {
		return textfieldExtras.getText();
	}

}
