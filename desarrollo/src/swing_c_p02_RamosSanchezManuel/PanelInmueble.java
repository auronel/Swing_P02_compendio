/*
* Proyecto: swing_c_p02_RamosSanchezManuel
* Paquete: swing_c_p02_RamosSanchezManuel
* Archivo: PanelInmueble.java
* Autor/a: Manuel Ramos Sánchez
* Fecha: 27 nov 2025 11:06:06
*
* Descripción:
* Panel de formulario para datos del inmueble: dirección, provincia,
* fechas de alta y finalización, huéspedes, dormitorios, baños, camas,
* opción de niños y cálculo dinámico del precio con descuento ajustable
* mediante un JSlider.
*
* Licencia:
* [Condiciones de uso/licencia.]
*/
package swing_c_p02_RamosSanchezManuel;

import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;
import java.awt.event.KeyEvent;
import java.util.Calendar;
import java.util.Date;

import javax.swing.BorderFactory;
import javax.swing.InputVerifier;
import javax.swing.JCheckBox;
import javax.swing.JComboBox;
import javax.swing.JComponent;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JSlider;
import javax.swing.JSpinner;
import javax.swing.JTextField;
import javax.swing.SpinnerNumberModel;
import javax.swing.UIManager;

import com.toedter.calendar.JDateChooser;

/**
 * Panel de formulario con los datos del inmueble: dirección, provincia, fechas
 * de alta y final, huéspedes, dormitorios, baños, camas, opción de niños y
 * cálculo automático del precio (incluyendo un descuento configurable con un
 * JSlider).
 * 
 * @author Manuel Ramos Sánchez
 * @version 1.0
 * @since 19 nov 2025
 */
public class PanelInmueble extends JPanel {

	/** The label descuento. */
	// Etiquetas para cada dato del inmueble
	private JLabel labelDireccion, labelProvincia, labelFechaAlta, labelFechaFinal, labelHuespedes, labelDormitorios,
			labelBanios, labelCamas, labelNinios, labelPrecio, labelDescuento;

	/** The textfield direccion. */
	// Campo de texto para la dirección del inmueble
	private JTextField textfieldDireccion;

	/** The combo camas. */
	// Listas desplegables para provincia y tipo de camas
	private JComboBox<String> comboProvincias, comboCamas;

	/** The spinner camas. */
	// Spinners numéricos para huéspedes, dormitorios, baños y número de camas
	private JSpinner spinnerHuespedes, spinnerDormitorios, spinnerBanios, spinnerCamas;

	/** The fecha final. */
	// Selectores de fecha para alta y finalización
	private JDateChooser fechaAlta, fechaFinal;

	/** The ninios check. */
	// Check para indicar si hay niños, que activa o no el panel de niños
	private JCheckBox niniosCheck;

	/** The panel ninios. */
	// Panel anidado con los datos específicos de niños
	private PanelNinios panelNinios;

	/** The slider descuento. */
	// Slider para aplicar un descuento porcentual sobre el precio calculado
	private JSlider sliderDescuento;

	/**
	 * PanelInmueble.
	 */
	public PanelInmueble() {
		iniciarComponentes();
		// Calcula el precio inicial con los valores por defecto
		calcularPrecio();
	}

	/**
	 * iniciarComponentes.
	 */
	private void iniciarComponentes() {
		this.setLayout(new GridBagLayout());
		GridBagConstraints gbc = new GridBagConstraints();
		gbc.insets = new Insets(5, 5, 5, 5);
		gbc.fill = GridBagConstraints.HORIZONTAL;

		panelNinios = new PanelNinios();

		// Descuento configurable por el usuario (0–20%)
		labelDescuento = new JLabel("Descuento (%):");
		sliderDescuento = new JSlider(0, 20, 0);
		sliderDescuento.addChangeListener(e -> calcularPrecio());
		sliderDescuento.setMajorTickSpacing(5);
		sliderDescuento.setMinorTickSpacing(1);
		sliderDescuento.setPaintTicks(true);
		sliderDescuento.setPaintLabels(true);

		// Lista de provincias españolas para el combo
		String[] provincias = { "Álava", "Albacete", "Alicante", "Almería", "Asturias", "Ávila", "Badajoz", "Barcelona",
				"Burgos", "Cáceres", "Cádiz", "Cantabria", "Castellón", "Ciudad Real", "Córdoba", "Cuenca", "Girona",
				"Granada", "Guadalajara", "Guipúzcoa", "Huelva", "Huesca", "Islas Baleares", "Jaén", "La Coruña",
				"La Rioja", "Las Palmas", "León", "Lleida", "Lugo", "Madrid", "Málaga", "Murcia", "Navarra", "Ourense",
				"Palencia", "Pontevedra", "Salamanca", "Santa Cruz de Tenerife", "Segovia", "Sevilla", "Soria",
				"Tarragona", "Teruel", "Toledo", "Valencia", "Valladolid", "Vizcaya", "Zamora", "Zaragoza" };

		String[] camas = { "Cama simple" };

		this.textfieldDireccion = new JTextField(8);
		this.textfieldDireccion.setToolTipText("Este campo tiene que tener una dirección válida.");

		this.comboProvincias = new JComboBox<>(provincias);
		this.comboCamas = new JComboBox<>(camas);

		Date hoy = new Date();
		fechaAlta = new JDateChooser();
		fechaAlta.setMinSelectableDate(hoy);
		fechaAlta.setDate(hoy);

		Calendar cal = Calendar.getInstance();
		cal.setTime(hoy);
		cal.add(Calendar.YEAR, 1);
		fechaFinal = new JDateChooser();
		fechaFinal.setMinSelectableDate(cal.getTime());
		fechaFinal.setDate(fechaFinal.getMinSelectableDate());

		this.spinnerHuespedes = new JSpinner(new SpinnerNumberModel(1, 1, 8, 1));
		this.spinnerDormitorios = new JSpinner(new SpinnerNumberModel(1, 1, 4, 1));
		this.spinnerBanios = new JSpinner(new SpinnerNumberModel(1, 1, 3, 1));
		this.spinnerCamas = new JSpinner(new SpinnerNumberModel(1, 1, 4, 1));

		this.niniosCheck = new JCheckBox();
		ImagenesPisos imagenesPisos = new ImagenesPisos();

		// Dirección
		this.labelDireccion = new JLabel("Dirección");
		this.labelDireccion.setDisplayedMnemonic(KeyEvent.VK_I);
		this.labelDireccion.setLabelFor(this.textfieldDireccion);

		// Provincia
		this.labelProvincia = new JLabel("Provincia");
		this.labelProvincia.setDisplayedMnemonic(KeyEvent.VK_P);
		this.labelProvincia.setLabelFor(this.comboProvincias);

		// Fecha Alta
		this.labelFechaAlta = new JLabel("Fecha Alta:");
		this.labelFechaAlta.setDisplayedMnemonic(KeyEvent.VK_F);
		this.labelFechaAlta.setLabelFor(this.fechaAlta);

		// Fecha Final
		this.labelFechaFinal = new JLabel("Fecha Final:");
		this.labelFechaFinal.setDisplayedMnemonic(KeyEvent.VK_E);
		this.labelFechaFinal.setLabelFor(this.fechaFinal);

		// Huéspedes
		this.labelHuespedes = new JLabel("Huéspedes:");
		this.labelHuespedes.setDisplayedMnemonic(KeyEvent.VK_H);
		this.labelHuespedes.setLabelFor(this.spinnerHuespedes);

		// Dormitorios
		this.labelDormitorios = new JLabel("Dormitorios:");
		this.labelDormitorios.setDisplayedMnemonic(KeyEvent.VK_O);
		this.labelDormitorios.setLabelFor(this.spinnerDormitorios);

		// Baños
		this.labelBanios = new JLabel("Baños:");
		this.labelBanios.setDisplayedMnemonic(KeyEvent.VK_B);
		this.labelBanios.setLabelFor(this.spinnerBanios);

		// Camas
		this.labelCamas = new JLabel("Camas:");
		this.labelCamas.setDisplayedMnemonic(KeyEvent.VK_C);
		this.labelCamas.setLabelFor(this.spinnerCamas);

		// ¿Niños?
		this.labelNinios = new JLabel("¿Niños?");
		this.labelNinios.setLabelFor(this.niniosCheck);

		this.labelPrecio = new JLabel("Precio: ");

		// Cuando cambia el número de camas, se actualiza el tipo de camas disponible
		this.spinnerCamas.addChangeListener(e -> {
			int numeroCamas = (int) spinnerCamas.getValue();
			this.comboCamas.removeAllItems();

			if (numeroCamas == 1) {
				this.comboCamas.addItem("Cama simple");
			} else if (numeroCamas == 2) {
				this.comboCamas.addItem("Cama simple");
				this.comboCamas.addItem("Cama doble");
			} else {
				this.comboCamas.addItem("Cama simple");
				this.comboCamas.addItem("Cama doble");
				this.comboCamas.addItem("Sofá cama");
			}
		});

		// Marca si hay niños: activa/desactiva el panel de niños y recalcula el precio
		this.niniosCheck.addActionListener(e -> {
			boolean seleccionado = niniosCheck.isSelected();
			panelNinios.activarDesactivar(seleccionado);
			calcularPrecio();
		});

		// Cada vez que cambian dormitorios, baños, camas o tipo de cama se recalcula el
		// precio
		spinnerDormitorios.addChangeListener(e -> calcularPrecio());
		spinnerBanios.addChangeListener(e -> calcularPrecio());
		spinnerCamas.addChangeListener(e -> calcularPrecio());
		comboCamas.addActionListener(e -> calcularPrecio());

		// Layout del formulario por filas usando GridBagConstraints
		gbc.gridx = 0;
		gbc.gridy = 0;
		this.add(this.labelDireccion, gbc);
		gbc.gridx = 1;
		this.add(this.textfieldDireccion, gbc);

		gbc.gridx = 0;
		gbc.gridy = 1;
		this.add(this.labelProvincia, gbc);
		gbc.gridx = 1;
		this.add(this.comboProvincias, gbc);

		gbc.gridx = 0;
		gbc.gridy = 2;
		this.add(this.labelFechaAlta, gbc);
		gbc.gridx = 1;
		this.add(this.fechaAlta, gbc);

		gbc.gridx = 0;
		gbc.gridy = 3;
		this.add(this.labelFechaFinal, gbc);
		gbc.gridx = 1;
		this.add(this.fechaFinal, gbc);

		gbc.gridx = 0;
		gbc.gridy = 4;
		this.add(this.labelHuespedes, gbc);
		gbc.gridx = 1;
		this.add(this.spinnerHuespedes, gbc);

		gbc.gridx = 0;
		gbc.gridy = 5;
		this.add(this.labelDormitorios, gbc);
		gbc.gridx = 1;
		this.add(this.spinnerDormitorios, gbc);

		gbc.gridx = 0;
		gbc.gridy = 6;
		this.add(this.labelBanios, gbc);
		gbc.gridx = 1;
		this.add(this.spinnerBanios, gbc);

		gbc.gridx = 0;
		gbc.gridy = 7;
		this.add(this.labelCamas, gbc);
		gbc.gridx = 1;
		this.add(this.spinnerCamas, gbc);
		gbc.gridx = 2;
		this.add(this.comboCamas, gbc);

		gbc.gridx = 0;
		gbc.gridy = 8;
		this.add(this.labelNinios, gbc);
		gbc.gridx = 1;
		this.add(this.niniosCheck, gbc);

		gbc.gridx = 0;
		gbc.gridy = 9;
		gbc.gridwidth = 2;
		this.add(this.panelNinios, gbc);

		gbc.gridx = 0;
		gbc.gridy = 10;
		this.add(imagenesPisos, gbc);

		gbc.gridx = 0;
		gbc.gridy = 11;
		this.add(labelPrecio, gbc);

		gbc.gridx = 0;
		gbc.gridy = 12;
		this.add(labelDescuento, gbc);
		gbc.gridx = 1;
		this.add(sliderDescuento, gbc);

		// Verificador de dirección
		textfieldDireccion.setInputVerifier(new InputVerifier() {
			@Override
			public boolean verify(JComponent input) {
				JTextField campo = (JTextField) input;
				String valor = campo.getText().trim();

				if (!valor.matches("^[A-Za-zÁÉÍÓÚÜÑáéíóúüñ0-9 .,'ºª\\-/]+$")) {
					textfieldDireccion.setBorder(BorderFactory.createLineBorder(java.awt.Color.RED, 2));
					JOptionPane.showMessageDialog(null,
							"La dirección solo puede contener letras, números y signos como . , - / º ª.",
							"Dirección no válida", JOptionPane.ERROR_MESSAGE);
					return false;
				}

				textfieldDireccion.setBorder(UIManager.getLookAndFeel().getDefaults().getBorder("TextField.border"));
				return true;
			}
		});
	}

	// Calcula el precio total en función de baños, camas, dormitorios, niños y
	/**
	 * calcularPrecio.
	 */
	// descuento
	private void calcularPrecio() {
		int precio = 0;

		int banios = (int) spinnerBanios.getValue();
		precio += banios * 25;

		int numeroCamas = (int) spinnerCamas.getValue();
		for (int i = 0; i < numeroCamas; i++) {
			String tipo = (String) comboCamas.getSelectedItem();
			if ("Cama simple".equals(tipo)) {
				precio += 15;
			} else if ("Cama doble".equals(tipo)) {
				precio += 20;
			} else if ("Sofá cama".equals(tipo)) {
				precio += 15;
			}
		}

		if (niniosCheck.isSelected()) {
			precio += 12;
		}

		int dormitorios = (int) spinnerDormitorios.getValue();
		precio *= dormitorios;

		// Aplica el descuento configurado en el slider (0–20%)
		int descuento = sliderDescuento.getValue(); // 0-20
		double factorDescuento = 1 - (descuento / 100.0);
		int precioFinal = (int) Math.round(precio * factorDescuento);

		this.labelPrecio.setText("Precio: " + precioFinal + "  (desc. " + descuento + "%)");
	}

	/**
	 * limpiarCampos.
	 */
	// Deja todos los campos del panel en estado inicial
	public void limpiarCampos() {
		this.textfieldDireccion.setText("");
		this.comboProvincias.setSelectedIndex(0);
		this.spinnerHuespedes.setValue(1);
		this.spinnerDormitorios.setValue(1);
		this.spinnerBanios.setValue(1);
		this.spinnerCamas.setValue(1);
		this.comboCamas.setSelectedIndex(0);
		this.niniosCheck.setSelected(false);
		this.labelPrecio.setText("Precio: 0");
		this.panelNinios.activarDesactivar(false);
		this.panelNinios.limpiarCampos();
		this.fechaAlta.setDate(new Date());
		this.fechaFinal.setDate(this.fechaFinal.getMinSelectableDate());
		this.sliderDescuento.setValue(0);
	}

	/**
	 * validarCamposObligatorios.
	 *
	 * @return true, if validar campos obligatorios
	 */
	// Ejemplo de método de validación global del panel (para usar antes de guardar)
	public boolean validarCamposObligatorios() {
		boolean ok = true;

		// Dirección obligatoria y con formato válido
		if (!textfieldDireccion.getText().matches("^[A-Za-zÁÉÍÓÚÜÑáéíóúüñ0-9 .,'ºª\\-/]+$")) {
			textfieldDireccion.setBorder(BorderFactory.createLineBorder(java.awt.Color.RED, 2));
			ok = false;
		} else {
			textfieldDireccion.setBorder(UIManager.getLookAndFeel().getDefaults().getBorder("TextField.border"));
		}

		// Fechas: no nulas y coherentes (final >= alta)
		Date alta = fechaAlta.getDate();
		Date fin = fechaFinal.getDate();
		if (alta == null || fin == null || fin.before(alta)) {
			JOptionPane.showMessageDialog(this,
					"Revisa las fechas de alta y final (la fecha final no puede ser anterior a la de alta).", "Error",
					JOptionPane.ERROR_MESSAGE);
			ok = false;
		}

		return ok;
	}

	// Getters para el panel de resumen

	/**
	 * getTextfieldDireccion.
	 *
	 * @return the textfieldDireccion
	 */
	public String getTextfieldDireccion() {
		return textfieldDireccion.getText();
	}

	/**
	 * getComboProvincias.
	 *
	 * @return the comboProvincias
	 */
	public String getComboProvincias() {
		return comboProvincias.getSelectedItem().toString();
	}

	/**
	 * getComboCamas.
	 *
	 * @return the comboCamas
	 */
	public String getComboCamas() {
		return comboCamas.getSelectedItem().toString();
	}

	/**
	 * getSpinnerFechaAlta.
	 *
	 * @return the spinnerFechaAlta
	 */
	public String getSpinnerFechaAlta() {
		return fechaAlta.getDate().toString();
	}

	/**
	 * getSpinnerFechaFinal.
	 *
	 * @return the spinnerFechaFinal
	 */
	public String getSpinnerFechaFinal() {
		return fechaFinal.getDate().toString();
	}

	/**
	 * getSpinnerHuespedes.
	 *
	 * @return the spinnerHuespedes
	 */
	public String getSpinnerHuespedes() {
		return spinnerHuespedes.getValue().toString();
	}

	/**
	 * getSpinnerDormitorios.
	 *
	 * @return the spinnerDormitorios
	 */
	public String getSpinnerDormitorios() {
		return spinnerDormitorios.getValue().toString();
	}

	/**
	 * getSpinnerBanios.
	 *
	 * @return the spinnerBanios
	 */
	public String getSpinnerBanios() {
		return spinnerBanios.getValue().toString();
	}

	/**
	 * getSpinnerCamas.
	 *
	 * @return the spinnerCamas
	 */
	public String getSpinnerCamas() {
		return spinnerCamas.getValue().toString();
	}

	/**
	 * getNiniosCheck.
	 *
	 * @return the niniosCheck
	 */
	public String getNiniosCheck() {
		if (niniosCheck.isSelected()) {
			return "Si";
		}
		return "No";
	}

	/**
	 * getPanelNinios.
	 *
	 * @return the panel ninios
	 */
	public PanelNinios getPanelNinios() {
		return this.panelNinios;
	}

}
