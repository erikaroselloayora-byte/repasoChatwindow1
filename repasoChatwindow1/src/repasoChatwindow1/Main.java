package repasoChatwindow1;

import java.awt.EventQueue;
import java.util.ArrayList;

import javax.swing.JFrame;
import javax.swing.JTextField;
import javax.swing.JLabel;
import javax.swing.JTextArea;
import javax.swing.JButton;

public class Main {
	
	ArrayList<Alumno> alumnos = new ArrayList<>();


	private JFrame frame;
	private JTextField textFieldNombre;
	private JTextField textFieldEdad;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		// NO HACE FALTA PONERLA TAMBIÉN EN EL MAIN: ArrayList<Alumno> alumnos = new ArrayList<>();
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					Main window = new Main();
					window.frame.setVisible(true);
				} catch (Exception e) {
					e.printStackTrace();
				}
			}
		});
	}

	/**
	 * Create the application.
	 */
	public Main() {
		initialize();
	}

	/**
	 * Initialize the contents of the frame.
	 */
	private void initialize() {
		frame = new JFrame();
		frame.setBounds(100, 100, 450, 300);
		frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		frame.getContentPane().setLayout(null);
		
		textFieldNombre = new JTextField();
		textFieldNombre.setBounds(167, 25, 86, 20);
		frame.getContentPane().add(textFieldNombre);
		textFieldNombre.setColumns(10);
		
		JLabel lblNewLabelNombre = new JLabel("Nombre:");
		lblNewLabelNombre.setBounds(86, 28, 46, 14);
		frame.getContentPane().add(lblNewLabelNombre);
		
		JLabel lblNewLabelEdad = new JLabel("Edad:");
		lblNewLabelEdad.setBounds(86, 72, 46, 14);
		frame.getContentPane().add(lblNewLabelEdad);
		
		textFieldEdad = new JTextField();
		textFieldEdad.setBounds(167, 69, 86, 20);
		frame.getContentPane().add(textFieldEdad);
		textFieldEdad.setColumns(10);
		
		JTextArea textArea = new JTextArea();
		textArea.setBounds(96, 100, 224, 50);
		frame.getContentPane().add(textArea);
		
		JButton btnAñadir = new JButton("Añadir");
		btnAñadir.setBounds(164, 172, 89, 23);
		frame.getContentPane().add(btnAñadir);
		btnAñadir.addActionListener(e -> {

		    String nombre = textFieldNombre.getText();
		    int edad = Integer.parseInt(textFieldEdad.getText());

		    Alumno a = new Alumno(edad, nombre);
		    alumnos.add(a);

		});

		
		JButton btnMostrar = new JButton("Mostrar");
		btnMostrar.setBounds(164, 206, 89, 23);
		frame.getContentPane().add(btnMostrar);
		btnMostrar.addActionListener(e -> {

		    textArea.setText("");

		    for (Alumno a : alumnos) {
		        textArea.append(a + "\n");
		    }
		});

	}
}
