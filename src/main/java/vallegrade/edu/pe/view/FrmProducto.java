package vallegrade.edu.pe.view;

import vallegrade.edu.pe.controller.ProductoController;
import vallegrade.edu.pe.model.Producto;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

public class FrmProducto extends JFrame {

    private JTextField txtNombre = new JTextField(15);
    private JTextField txtPrecio = new JTextField(10);
    private JTextField txtStock = new JTextField(5);

    public JButton btnAgregar = new JButton("Agregar");
    public JButton btnModificar = new JButton("Guardar Cambios");
    public JButton btnBorrar = new JButton("Borrar"); // cambiado
    public JButton btnActualizar = new JButton("Actualizar");

    public JTable tabla;
    private DefaultTableModel modelo;

    public FrmProducto() {
        setTitle("Gestión de Productos - CRUD");
        setSize(700, 500);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        JPanel panelFormulario = new JPanel(new GridLayout(3, 2, 5, 5));
        panelFormulario.setBorder(BorderFactory.createTitledBorder("Datos del Producto"));
        panelFormulario.add(new JLabel("Nombre:"));
        panelFormulario.add(txtNombre);
        panelFormulario.add(new JLabel("Precio:"));
        panelFormulario.add(txtPrecio);
        panelFormulario.add(new JLabel("Stock:"));
        panelFormulario.add(txtStock);

        JPanel panelBotones = new JPanel();
        panelBotones.add(btnAgregar);
        panelBotones.add(btnModificar);
        panelBotones.add(btnBorrar);   // ahora aparece como "Borrar"
        panelBotones.add(btnActualizar);

        modelo = new DefaultTableModel(new String[]{"ID", "Nombre", "Precio", "Stock"}, 0);
        tabla = new JTable(modelo);

        setLayout(new BorderLayout());
        add(panelFormulario, BorderLayout.NORTH);
        add(new JScrollPane(tabla), BorderLayout.CENTER);
        add(panelBotones, BorderLayout.SOUTH);

        new ProductoController(this);

        // Acción de borrar
        btnBorrar.addActionListener(e -> borrarFilaSeleccionada());
    }

    public void mostrarProductos(List<Producto> lista) {
        modelo.setRowCount(0);
        for (Producto p : lista) {
            modelo.addRow(new Object[]{p.getId(), p.getNombre(), p.getPrecio(), p.getStock()});
        }
    }

    public String getNombre() { return txtNombre.getText(); }
    public double getPrecio() {
        try { return Double.parseDouble(txtPrecio.getText()); }
        catch (Exception e) { return 0; }
    }
    public int getStock() {
        try { return Integer.parseInt(txtStock.getText()); }
        catch (Exception e) { return 0; }
    }

    // Método para borrar fila
    public void borrarFilaSeleccionada() {
        int fila = tabla.getSelectedRow();
        if (fila != -1) {
            int confirm = JOptionPane.showConfirmDialog(this,
                    "¿Seguro que deseas borrar este producto?",
                    "Confirmar borrado", JOptionPane.YES_NO_OPTION);

            if (confirm == JOptionPane.YES_OPTION) {
                modelo.removeRow(fila);
                // Aquí puedes notificar al controller para eliminar en la BD
                // Ejemplo: new ProductoController(this).eliminarProducto(id);
            }
        } else {
            JOptionPane.showMessageDialog(this, "Por favor selecciona una fila primero.");
        }
    }

    public void limpiarCampos() {
        txtNombre.setText("");
        txtPrecio.setText("");
        txtStock.setText("");
    }
}
