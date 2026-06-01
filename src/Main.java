public class Main {//ConstanzaPolanco y RobertoJaque
    static void main() {
   //Paso 1 Crear al menos 3 productos distintos
       Producto p1 = new Producto("Leche entera",2.000,100);
       Producto p2 = new Producto("Pan Molde",4.000,20);
       Producto p3 = new Producto("Chocolates",6.120,20);
    //Paso 2 Crear una compra con el nombre de cliente
         Compra compraCliente = new Compra("Rupertina Gonzalez");
    //Paso 3 Agregar productos a la compra
        compraCliente.agregarProducto(p1);
        compraCliente.agregarProducto(p3);
    //Paso 4 Mostrar y el total
        compraCliente.mostrarcompra();
        double totalApagar = compraCliente.calcularTotal();
        System.out.println("Total a pagar: $"+ compraCliente.calcularTotal());


    }
}
