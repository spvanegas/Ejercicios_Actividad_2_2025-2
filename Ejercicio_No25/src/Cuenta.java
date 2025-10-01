public class Cuenta {
    String nombres;
    String apellidos;
    int numero;
    enum tipo {AHORROS, CORRIENTE}
    tipo tipoCuenta;
    float saldo = 0;

    public Cuenta(String nombres, String apellidos, int numero, tipo tipoCuenta){
        this.nombres = nombres;
        this.apellidos = apellidos; 
        this.numero = numero;
        this.tipoCuenta = tipoCuenta;
    }

    void imprimir(){
        System.out.println("Nombres del titular: " + nombres);
        System.out.println("Apellidos del titular: " + apellidos);
        System.out.println("Numero de cuenta: " + numero);
        System.out.println("Tipo de cuenta: " + tipoCuenta);
        System.out.println("Saldo: " + saldo);
    }

    void consultarSaldo(){
        System.out.println("El saldo actual es: " + saldo);
    }

    boolean consignar(int valor){ 
        if (valor > 0){
            saldo = saldo + valor;
            System.out.println("Se ha consignado $" + valor + " en la cuenta " + numero);
            consultarSaldo();
            return true;
        }else{
            System.out.println("El valor a consignar debe ser mayor a 0.");
            return false;
        }
    }

    boolean retirar(int valor){
        if ((valor > 0)&&(valor<=saldo)){
            saldo = saldo - valor;
            System.out.println("Se han retirado exitosamente "+ valor );
            consultarSaldo();
            return true;
        }else{
            if (valor > 0)
                System.out.println("No tienes dinero suficiente en tu cuenta, tienes: $"+saldo+".");
            else
                System.out.println("El valor ingresado es invalido, debe ser mayor a 0.");
            return false;
        }
    }
}
