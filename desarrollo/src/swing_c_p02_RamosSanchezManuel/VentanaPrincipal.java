/*
* Proyecto: swing_c_p02_RamosSanchezManuel
* Paquete: swing_c_p02_RamosSanchezManuel
* Archivo: VentanaPrincipal.java
* Autor/a: Manuel Ramos Sánchez
* Fecha: 27 nov 2025 11:06:05
*
* Ventana principal de la aplicación de gestión de pisos turísticos
* "Pisos Indalo". Incluye barra de menús con opciones de archivo,
* registro y ayuda, así como botones gráficos para dar de alta
* y baja pisos.
* 
* Licencia:
* [Condiciones de uso/licencia.]
*/
package swing_c_p02_RamosSanchezManuel;

import java.awt.Dimension;
import java.awt.Font;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Image;
import java.awt.Insets;
import java.awt.Toolkit;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.KeyEvent;

import javax.swing.Box;
import javax.swing.BoxLayout;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JMenu;
import javax.swing.JMenuBar;
import javax.swing.JMenuItem;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.KeyStroke;
import javax.swing.SwingConstants;

/**
 * Ventana principal de la aplicación de gestión de apartamentos turísticos
 * "Pisos Indalo". Muestra el menú, los botones de alta y baja de pisos y
 * permite abrir el diálogo de alta de pisos.
 * 
 * @author Manuel Ramos Sánchez
 * @version 1.0
 * @since 19 nov 2025
 */
public class VentanaPrincipal extends JFrame implements ActionListener {

	/** The ventana. */
	private JFrame ventana;

	/** The mi barra. */
	private JMenuBar miBarra;

	/** The ayuda. */
	private JMenu archivo, registro, ayuda;

	/** The acerca de. */
	private JMenuItem salir, altaPisos, bajaPisos, acercaDe;

	/** The titulo. */
	private JLabel nuevoAlta, nuevoBaja, titulo;

	/** The boton baja. */
	private JButton botonAlta, botonBaja;

	/**
	 * VentanaPrincipal.
	 */
	public VentanaPrincipal() {
		this.iniciarComponentes();
	}

	/**
	 * iniciarComponentes.
	 */
	private void iniciarComponentes() {
		this.ventana = new JFrame();
		ImageIcon icono = new ImageIcon(getClass().getResource("/recursos/LogoInsti4.png"));
		Dimension tamanio = Toolkit.getDefaultToolkit().getScreenSize();
		int width = tamanio.width / 2;
		int height = tamanio.height / 2;
		ventana.setSize(width, height);
		ventana.setTitle("Gestión Apartamentos Turísticos Pisos Indalo");
		ventana.setIconImage(icono.getImage());
		ventana.setLocationRelativeTo(null);
		ventana.setDefaultCloseOperation(EXIT_ON_CLOSE);

		this.titulo = new JLabel("Pisos Indalo", SwingConstants.CENTER);
		this.titulo.setFont(new Font("Arial", Font.BOLD, 32));

		JPanel panelCentral = new JPanel(new GridBagLayout());
		GridBagConstraints gbc = new GridBagConstraints();
		gbc.insets = new Insets(20, 20, 20, 20);
		gbc.anchor = GridBagConstraints.CENTER;
		gbc.gridy = 0;

		// Panel Añadir piso
		JPanel panelAlta = new JPanel();
		panelAlta.setLayout(new BoxLayout(panelAlta, BoxLayout.Y_AXIS));
		gbc.gridx = 0;
		panelCentral.add(panelAlta, gbc);

		// Panel Eliminar piso
		JPanel panelBaja = new JPanel();
		panelBaja.setLayout(new BoxLayout(panelBaja, BoxLayout.Y_AXIS));
		gbc.gridx = 1;
		panelCentral.add(panelBaja, gbc);

		this.nuevoAlta = new JLabel("Añadir piso");
		this.nuevoAlta.setFont(new Font("Arial", Font.PLAIN, 16));

		ImageIcon altaPiso = new ImageIcon(getClass().getResource("/recursos/altaPiso.png"));
		Image imagen = altaPiso.getImage().getScaledInstance(150, 150, Image.SCALE_SMOOTH);
		this.botonAlta = new JButton(new ImageIcon(imagen));
		this.botonAlta.setContentAreaFilled(false);
		this.botonAlta.setFocusPainted(false);
		this.botonAlta.addActionListener(this);

		this.nuevoAlta.setAlignmentX(CENTER_ALIGNMENT);
		this.botonAlta.setAlignmentX(CENTER_ALIGNMENT);

		this.botonAlta.setToolTipText("Añadir piso nuevo");

		this.nuevoBaja = new JLabel("Eliminar piso");
		this.nuevoBaja.setFont(new Font("Arial", Font.PLAIN, 16));

		ImageIcon bajaPiso = new ImageIcon(getClass().getResource("/recursos/bajaPiso.png"));
		Image imagen2 = bajaPiso.getImage().getScaledInstance(150, 150, Image.SCALE_SMOOTH);
		this.botonBaja = new JButton(new ImageIcon(imagen2));
		this.botonBaja.setContentAreaFilled(false);
		this.botonBaja.setFocusPainted(false);
		this.botonBaja.addActionListener(this);

		this.nuevoBaja.setAlignmentX(CENTER_ALIGNMENT);
		this.botonBaja.setAlignmentX(CENTER_ALIGNMENT);

		this.botonBaja.setToolTipText("Eliminar un piso");

		panelAlta.add(this.nuevoAlta);
		panelAlta.add(Box.createRigidArea(new Dimension(0, 10)));
		panelAlta.add(this.botonAlta);

		panelBaja.add(this.nuevoBaja);
		panelBaja.add(Box.createRigidArea(new Dimension(0, 10)));
		panelBaja.add(this.botonBaja);

		// barra
		this.miBarra = new JMenuBar();

		// menus
		this.archivo = new JMenu("Archivo");
		this.archivo.setMnemonic(KeyEvent.VK_A);
		this.registro = new JMenu("Registro");
		this.registro.setMnemonic(KeyEvent.VK_R);
		this.ayuda = new JMenu("Ayuda");
		this.ayuda.setMnemonic(KeyEvent.VK_Y);

		// items archivo
		this.salir = new JMenuItem("Salir");
		this.salir.setAccelerator(KeyStroke.getKeyStroke(KeyEvent.VK_S, KeyEvent.CTRL_DOWN_MASK));
		this.salir.addActionListener(this);

		// items registro
		this.altaPisos = new JMenuItem("Alta pisos");
		this.altaPisos.setAccelerator(KeyStroke.getKeyStroke(KeyEvent.VK_N, KeyEvent.CTRL_DOWN_MASK));
		this.altaPisos.addActionListener(this);
		this.bajaPisos = new JMenuItem("Baja pisos");
		this.bajaPisos.setAccelerator(KeyStroke.getKeyStroke(KeyEvent.VK_B, KeyEvent.CTRL_DOWN_MASK));
		this.bajaPisos.addActionListener(this);

		// items ayuda
		this.acercaDe = new JMenuItem("Acerca de...");
		this.acercaDe.setAccelerator(KeyStroke.getKeyStroke(KeyEvent.VK_A, KeyEvent.CTRL_DOWN_MASK));
		this.acercaDe.addActionListener(this);

		// añadir items a menu archivo
		this.archivo.add(this.salir);
		// añadir items a menu registro
		this.registro.add(this.altaPisos);
		this.registro.add(this.bajaPisos);
		// añadir items a menu ayuda
		this.ayuda.add(this.acercaDe);

		// añadir los menus a la barra
		this.miBarra.add(this.archivo);
		this.miBarra.add(this.registro);
		this.miBarra.add(this.ayuda);

		// añadir barra al frame
		this.ventana.setJMenuBar(this.miBarra);

		this.ventana.add(panelCentral);
		this.ventana.getRootPane().setDefaultButton(this.botonAlta);

		ventana.setVisible(true);
	}

	/**
	 * abrirDialogo.
	 */
	public void abrirDialogo() {
		JdialogPisos modal = new JdialogPisos(ventana, "Alta Pisos", true);
		modal.setVisible(true);
	}

	/**
	 * actionPerformed.
	 *
	 * @param e the e
	 */
	@Override
	public void actionPerformed(ActionEvent e) {
		if (e.getSource() == salir) {
			ventana.dispose();
			System.exit(0);
		} else if (e.getSource() == botonAlta) {
			abrirDialogo();
		} else if (e.getSource() == altaPisos) {
			abrirDialogo();
		} else if (e.getSource() == bajaPisos) {
			JOptionPane.showInternalMessageDialog(null,
					"Esta función de la aplicacion se encuentra en desarrollo, pronto estará disponible.",
					"Funcionalidad en desarrollo", JOptionPane.WARNING_MESSAGE);
		} else if (e.getSource() == botonBaja) {
			JOptionPane.showInternalMessageDialog(null,
					"Esta función de la aplicacion se encuentra en desarrollo, pronto estará disponible.",
					"Funcionalidad en desarrollo", JOptionPane.WARNING_MESSAGE);
		} else if (e.getSource() == acercaDe) {
			JOptionPane.showInternalMessageDialog(null,
					"Empresa: Indalo Pisos\nAutor: Manuel Ramos Sánchez\nVersión: 1.0", "Información de la aplicación",
					JOptionPane.INFORMATION_MESSAGE);
		}
	}
}
