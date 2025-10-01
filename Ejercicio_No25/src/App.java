// ...existing code...

public class App {
    public static void main(String[] args) throws Exception {
        
    Cuenta cuenta = new Cuenta("Camilo", "Martin Perez", 15678612, Cuenta.tipo.AHORROS);
        cuenta.imprimir(); 
        cuenta.consignar(28800);
        cuenta.consultarSaldo();
        cuenta.retirar(25456);
    }
}
