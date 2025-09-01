package cajacombodinamica_23a;

import java.awt.Color;
import java.awt.FlowLayout;
import java.awt.GridLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.ItemEvent;
import java.awt.event.ItemListener;
import javax.swing.DefaultComboBoxModel;
import javax.swing.DefaultListModel;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JList;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTextField;
import javax.swing.ListSelectionModel;
import javax.swing.event.ListSelectionEvent;
import javax.swing.event.ListSelectionListener;

public class VentanaCajaComboDinamica extends JFrame {
    // Campos
    //private JList<String> jcbPeliculas;
    private JComboBox jcbPeliculas;
    
    //private DefaultListModel<String> dcbmModelo;
    private DefaultComboBoxModel<String> dcbmModelo;
    
    private JTextField jtfPeliSeleccionada;
    private JPanel jpnlBotones; // Panel para los botones
    private JButton jbtAgregar;
    private JButton jbtModificar;
    private JButton jbtEliminar;
    
    // Constructor
    public VentanaCajaComboDinamica() {
        super("Lista dinámica");
        
        this.setBounds(0, 0, 340, 130);
        
        // Evitar que el usuario cambie el tamaño de la ventana
        this.setResizable(false);
        
        this.setLayout(new FlowLayout());
        
        // Crear el objeto del modelo
        dcbmModelo = new DefaultComboBoxModel<>();
        
        // Agregar algunos elementos al modelo
        dcbmModelo.addElement("Scary Movie");
        dcbmModelo.addElement("El laberinto del fauno");
        dcbmModelo.addElement("Interestelar");
        dcbmModelo.addElement("Pinocho");
        dcbmModelo.addElement("El conjuro");
        dcbmModelo.addElement("El origen");
        
        // Crear lista a partir del modelo
        jcbPeliculas = new JComboBox(dcbmModelo);
        
        // Establecer propiedades de la lista
        //jcbPeliculas.setFixedCellWidth(280);
        //jcbPeliculas.setVisibleRowCount(5);
        jcbPeliculas.setMaximumRowCount(5);
        //jcbPeliculas.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        
        // Agregar lista a la ventana dentro de un panel de desplazamiento
        //this.add(new JScrollPane(jcbPeliculas));
        this.add(jcbPeliculas);
        
        jtfPeliSeleccionada = new JTextField(25);
        
        this.add(jtfPeliSeleccionada);
        
        // Crear panel para los botones con un administrador de esquemas
        // de tipo GridLayout de 1 fila y 3 columnas
        jpnlBotones = new JPanel(new GridLayout(1,3));
        
        // Cambiar color de fondo del panel
        jpnlBotones.setBackground(Color.lightGray);
        
        // Cambiar color de fondo al panel de contenido de la ventana
        this.getContentPane().setBackground(Color.lightGray);
        
        // Crear botones
        jbtAgregar = new JButton("Agregar...");
        jbtModificar = new JButton("Modificar");
        jbtEliminar = new JButton("Eliminar");
        
        // Agregar botones al panel
        jpnlBotones.add(jbtAgregar);
        jpnlBotones.add(jbtModificar);
        jpnlBotones.add(jbtEliminar);
        
        // Agregar panel a la ventana
        this.getContentPane().add(jpnlBotones);
        
//        // Gestión de eventos de la lista
//        jcbPeliculas.addListSelectionListener(new ListSelectionListener() {
//            @Override
//            public void valueChanged(ListSelectionEvent e) {
//                jtfPeliSeleccionada.setText(jcbPeliculas.getSelectedValue());
//            }
//        });
        
        // Gestión de eventos de la caja combo
        jcbPeliculas.addItemListener(new ItemListener() {
            @Override
            public void itemStateChanged(ItemEvent e) {
                if(e.getStateChange() == ItemEvent.SELECTED) {
                    jtfPeliSeleccionada.setText(
                            (String)jcbPeliculas.getSelectedItem());
                }
            }
        });

        // Gestión de eventos de los botones
        jbtAgregar.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                agregarElemento();
            }
        });
        
        jbtModificar.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                modificarElemento();
            }
        });
        
        jbtEliminar.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                eliminarElemento();
            }
        });
        
        this.setVisible(true);
        
    } // Fin de constructor

    /**
     * Método para agregar un elemento a la lista.
     */
    private void agregarElemento() {
        // Mostrar ventana de diálogo de entrada
        String elem = JOptionPane.showInputDialog(
                this, // Ventana padre
                "Introduzca la película a agregar:", // Mensaje
                "Nueva película", 
                JOptionPane.PLAIN_MESSAGE
        );
        
        // Verificar si se presionó "Cancelar" o si se cerró la ventana
        if(elem == null) {
            // Salir del método
            return;
        }
        
        // Eliminar posibles espacios en blanco antes y después del texto
        elem = elem.trim();
        
        // Verificar si no hay algo escrito
        if(elem.length() == 0) {
            // Mostrar ventana de advertencia
            mostrarAdvertencia("Es necesario introducir un nombre de película.");
            // Salir del método
            return;
        }
        
        // Verificar que el nuevo elemento no exista ya en la lista
        for(int i=0; i<dcbmModelo.getSize(); ++i) {
            // Comparar elem con el i-ésimo elemento del modelo
            if(elem.equalsIgnoreCase(dcbmModelo.getElementAt(i))) {
                // Mostrar advertencia
                mostrarAdvertencia("La película \"" +  elem + 
                        "\" ya se dio de alta previamente.");
                // Salir del método
                return;
            }
        }
        
        // Agregar elemento a la lista
        dcbmModelo.addElement(elem);
        
        // Seleccionar elemento por código
        //jcbPeliculas.setSelectedValue(elem, true);
        jcbPeliculas.setSelectedItem(elem);
        
    } // Fin de agregarElemento

    /**
     * Método para modificar un elemento de la lista.
     */
    private void modificarElemento() {
        // Obtener el índice del elemento seleccionado de la lista
        int idx = jcbPeliculas.getSelectedIndex();
        
        // Verificar si no se seleccionó ningún elemento
        if(idx == -1) {
            // Mostrar advertencia
            mostrarAdvertencia("Es necesario seleccionar una película.");
            // Salir del método
            return;
        }
        
        // Obtener el texto de la caja de texto (sin posibles espacios en blanco)
        String elem = jtfPeliSeleccionada.getText().trim();
        
        // Verificar si la cadena está vacía
        if(elem.length() == 0) {
            // Mostrar advertencia
            mostrarAdvertencia("Es necesario modificar a un nombre válido.");
            // Salir del método
            return;
        }
        
        // Verificar si no hubo ningún cambio en el elemento por modificar
        if(elem.equals(dcbmModelo.getElementAt(idx))) {
            mostrarAdvertencia("Debe realizarse algún cambio en el nombre.");
            return;
        }
        
        // Verificar que el elemento modificado no se repita en el resto 
        // de la lista
        for(int i=0; i<dcbmModelo.getSize(); ++i) {
            // No considerar al elemento seleccionado
            if(i != idx) {
                // Verificar si no está repetido
                if(elem.equalsIgnoreCase(dcbmModelo.getElementAt(i))) {
                    // Mostrar advertencia
                    mostrarAdvertencia("La película \"" + elem +
                            "\" ya existe en la lista.");
                    // Salir del método
                    return;
                }
            }
        }
        
        String mensaje = "¿Desea realmente cambiar \"" + 
                jcbPeliculas.getSelectedItem()  +
                "\" por \"" + elem + "\"?";
        
        // Pedir confirmación de la modificación
        int resp = JOptionPane.showConfirmDialog(
                this, // Ventana padre
                mensaje, // Mensaje
                "Confirmación", // Título de la ventan
                JOptionPane.YES_NO_OPTION, // Tipo de confirmación
                JOptionPane.QUESTION_MESSAGE // Tipo de ventana
        );
        
        // Verificar si presionó "Sí"
        if(resp == JOptionPane.YES_OPTION) {
            // Realizar intercambio en el modelo la lista
            //dcbmModelo.setElementAt(elem, idx);
            // Eliminar elemento por reemplazar
            dcbmModelo.removeElementAt(idx);
            // Insertar el nuevo elemento
            dcbmModelo.insertElementAt(elem, idx);
            // Seleccionar nuevo elemento por código
            jcbPeliculas.setSelectedItem(elem);
        }
        
    } // Fin de modificarElemento

    /**
     * Método para eliminar un elemento de la lista.
     */
    private void eliminarElemento() {
        // Obtener el índice del elemento seleccionado de la lista
        int idx = jcbPeliculas.getSelectedIndex();
        
        // Verificar si no se seleccionó ningún elemento
        if(idx == -1) {
            // Mostrar advertencia
            mostrarAdvertencia("Es necesario seleccionar una película.");
            // Salir del método
            return;
        }
        
        // Obtener el elemento seleccionado
        String elem = (String)jcbPeliculas.getSelectedItem();
        
        // Construir mensaje de confirmación
        String mensaje = "¿Desea realmente eliminar la película \"" +
                elem + "\"?";
        
        // Mostrar ventana de confirmación
        int resp = JOptionPane.showConfirmDialog(
                this, 
                mensaje, 
                "Confirmación", 
                JOptionPane.YES_NO_OPTION, 
                JOptionPane.QUESTION_MESSAGE
        );
        
        // Verificar si la respuesta es afirmativa
        if(resp == JOptionPane.YES_OPTION) {
            // Eliminar elemento del modelo de la lista
            dcbmModelo.removeElementAt(idx);
        }
        
    } // Fin de eliminarElemento;

    private void mostrarAdvertencia(String mensaje) {
        JOptionPane.showMessageDialog(
                this, 
                mensaje, 
                "Advertencia", 
                JOptionPane.WARNING_MESSAGE
        );
    }


} // Fin de clase
