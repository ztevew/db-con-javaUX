/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package frames;
import javapostgres.Javapostgres;
import javax.swing.*;
import java.awt.event.*;
import javax.swing.table.DefaultTableModel;
import java.sql.*;
/**
 *
 * @author stive
 */
public class visual extends JFrame {
    private JTable tabla;
    private DefaultTableModel modelo;
    
    private JTextField txtNombre;
    private JButton btnGuardar, btnListar, btnEliminar, btnActualizar;
    private Javapostgres db;
    
    public visual(){
        db= new Javapostgres();
        setTitle("insertar empleado");
        setSize(400, 200);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(null);
        
        modelo = new DefaultTableModel();
        modelo.addColumn("ID");
        modelo.addColumn("Nombre");
        modelo.addColumn("llave");
        tabla = new JTable(modelo);
        JScrollPane scroll = new JScrollPane(tabla);
        scroll.setBounds(50, 80, 300, 150);
        add(scroll);

        txtNombre = new JTextField();
        txtNombre.setBounds(50, 40, 200, 30);
        add(txtNombre);
        
        btnListar = new JButton("listar");
        btnListar.setBounds(350, 40, 100, 30);
        add(btnListar);
        btnListar.addActionListener(e -> listar());
        
        btnEliminar = new JButton("eliminar");
        btnEliminar.setBounds(450, 40, 100, 30);
        add(btnEliminar);
        btnEliminar.addActionListener(e -> eliminar());
        
        btnActualizar = new JButton("actualizar");
        btnActualizar.setBounds(550, 40, 100, 30);
        add(btnActualizar);
        btnActualizar.addActionListener(e -> actualizar());
        
        btnGuardar = new JButton("GUARDAR");
        btnGuardar.setBounds(260, 40, 100, 30);
        add(btnGuardar);
        
        btnGuardar.addActionListener(new ActionListener(){
            @Override
            public void actionPerformed(ActionEvent e){
                guardar();
            }
        });
        tabla.addMouseListener(new java.awt.event.MouseAdapter() {
        public void mouseClicked(java.awt.event.MouseEvent evt) {
        int fila = tabla.getSelectedRow();
        txtNombre.setText(modelo.getValueAt(fila, 1).toString());
            }
        });
    }
    private void guardar(){
        String nombre = txtNombre.getText();
        
        if (nombre.isEmpty()){
            JOptionPane.showMessageDialog(this,"campo vacio");
            return;
        }
        db.insertarDato(nombre);
        JOptionPane.showMessageDialog(this, "insertado corectamente");
        listar();
        
        txtNombre.setText("");
    }
    
    private void listar() {
    modelo.setRowCount(0);

    try {
        ResultSet rs = db.listarDatos();

        while (rs.next()) {
            modelo.addRow(new Object[]{
                rs.getInt("id_e"),
                rs.getString("nombre")
            });
        }

    } catch (Exception e) {
        e.printStackTrace();
        }
    }
    
    private void eliminar() {
    int fila = tabla.getSelectedRow();

    if (fila == -1) {
        JOptionPane.showMessageDialog(this, "Seleccione una fila");
        return;
    }

    int id = Integer.parseInt(modelo.getValueAt(fila, 0).toString());

    db.eliminarDato(id);
    listar();
    }
    
    private void actualizar() {
    int fila = tabla.getSelectedRow();

    if (fila == -1) {
        JOptionPane.showMessageDialog(this, "Seleccione una fila");
        return;
    }

    String nombre = txtNombre.getText();

    if (nombre.isEmpty()) {
        JOptionPane.showMessageDialog(this, "Campo vacío");
        return;
    }
     int id_e = Integer.parseInt(modelo.getValueAt(fila, 0).toString());
    System.out.println("Actualizando ID: " + id_e);

    db.actualizarDato(id_e, nombre);
    listar();
    }
    
    
}
