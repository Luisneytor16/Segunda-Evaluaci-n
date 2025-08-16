package segundaevaluacion_pci_luisdavidmezasolorzano;

import java.util.ArrayList;


public class Inventario {
    private ArrayList<Producto> listaProductos;

    // Constructor
    public Inventario() {
        listaProductos = new ArrayList<>();
    }

    // Agregar un producto
    public void agregarProducto(Producto producto) {
        listaProductos.add(producto);
    }

    // Listar productos (devuelve un String para JTextArea o JList)
    public String listarProductos() {
        StringBuilder sb = new StringBuilder();
        for (Producto p : listaProductos) {
            sb.append(p.toString()).append("\n");
        }
        return sb.toString();
    }

    // Calcular el valor total del inventario
    public int calcularValorTotal() {
        int total = 0;
        for (Producto p : listaProductos) {
            total += p.getCantidadStock() * p.getPrecioUnitario();
        }
        return total;
    }

    // Método para obtener la lista (si lo necesitas en JTable)
    public ArrayList<Producto> getListaProductos() {
        return listaProductos;
    }
}