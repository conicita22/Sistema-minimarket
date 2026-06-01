public class Producto {
    //Atributos privados
    private String nombre;
    private double precio;
    private int stock;

    //Constructor vacio
    public Producto(){
    }

    //Constructo con todos los atributos
    public Producto(String nombre, double precio, int stock){
        this.nombre=nombre;
        this.precio=precio;
        this.stock=stock;
    }
    //Getters y Setters para cada atributo


    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public double getPrecio() {
        return precio;
    }

    public void setPrecio(double precio) {
        this.precio = precio;
    }

    public int getStock() {
        return stock;
    }

    public void setStock(int stock) {
        this.stock = stock;
    }
    //Metodo mostrarInfo()
    public void mostrarInfo(){
        System.out.println("nombre: "+nombre);
        System.out.println("precio:"+precio);
        System.out.println("stock:"+stock);

    }
}
