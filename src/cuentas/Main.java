package cuentas;

public class Main {

    public static void main(String[] args) {

        CCuenta cuenta1;
        double saldoActual;
        float cantidad = 695f;   //  NUEVO parámetro pedido (float)

        cuenta1 = new CCuenta("Antonio López", "1000-2365-85-1230456789", 2500, 0);

        // Llamamos al método que hace las operaciones
        saldoActual = operativa_cuenta(cuenta1, cantidad);

        System.out.println("El saldo actual es " + saldoActual);
    }

    private static double operativa_cuenta(CCuenta cuenta1, float cantidad) {
        double saldoActual;

        saldoActual = cuenta1.estado();

        try {
            cuenta1.retirar(2300);
        } catch (Exception e) {
            System.out.print("Fallo al retirar");
        }

        try {
            System.out.println("Ingreso en cuenta");
            cuenta1.ingresar(cantidad);  //  usamos el parámetro float
        } catch (Exception e) {
            System.out.print("Fallo al ingresar");
        }

        return cuenta1.estado();
    }
}

