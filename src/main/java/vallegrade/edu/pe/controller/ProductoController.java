package vallegrade.edu.pe.controller;

import vallegrade.edu.pe.model.Producto;
import vallegrade.edu.pe.service.ProductoService;
import vallegrade.edu.pe.view.FrmProducto;

import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class ProductoController implements ActionListener {
    private FrmProducto vista;
    private ProductoService service = new ProductoService();

    public ProductoController(FrmProducto vista) {
        this.vista = vista;
        this.vista.btnAgregar.addActionListener(this);
        this.vista.btnModificar.addActionListener(this);
        this.vista.btnActualizar.addActionListener(this);
        cargarProductos();
    }

    private void cargarProductos() {
        vista.mostrarProductos(service.obtenerProductos());
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == vista.btnAgregar) {
            Producto p = new Producto();
            p.setNombre(vista.getNombre());
            p.setPrecio(vista.getPrecio());
            p.setStock(vista.getStock());

            if (service.agregarProducto(p)) {
                JOptionPane.showMessageDialog(vista, "Producto agregado con éxito");
                cargarProductos();
                vista.limpiarCampos();
            }
        }

        if (e.getSource() == vista.btnModificar) {
            int fila = vista.tabla.getSelectedRow();
            if (fila >= 0) {
                Producto p = new Producto();
                p.setId((int) vista.tabla.getValueAt(fila, 0));
                p.setNombre(vista.getNombre());
                p.setPrecio(vista.getPrecio());
                p.setStock(vista.getStock());

                if (service.actualizarProducto(p)) {
                    JOptionPane.showMessageDialog(vista, "Producto actualizado con éxito");
                    cargarProductos();
                    vista.limpiarCampos();
                }
            } else {
                JOptionPane.showMessageDialog(vista, "Selecciona un producto para modificar");
            }
        }

        if (e.getSource() == vista.btnActualizar) {
            cargarProductos();
        }
    }
}
