import java.util.ArrayList;

public class Compra {
    private String nombreCliente;
    private ArrayList<Producto> productos;

    public Compra(String nombreCliente) {
        this.nombreCliente = nombreCliente;
        productos=new ArrayList<>();
    }
    //Metodo para agregar un producto a la lista
    public void agregarProducto(Producto p){
        productos.add(p);
    }
    //Metodo mostrar compra
    public void mostrarcompra(){
        System.out.println("nombreCliente:"+nombreCliente);
        System.out.println("mostrar productos:"+productos);
    }
    //Metodo para calcular el total a pagar
    public double calcularTotal(){
        double total = 0;
        for (Producto p:productos){
            total = p.getPrecio()+total;
        }
        return total;
    }
}
