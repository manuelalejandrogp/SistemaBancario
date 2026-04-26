public class Main {
    public static void main(String[] args) {

        CuentaBancaria cuenta1 = new CuentaAhorros("61127119976","Cristian Ceballos", 1000, 10, 30000);


        System.out.println("Cuenta 1:\n" +  cuenta1.describir());

        cuenta1.realizarRetiro(500);
        System.out.println("Cuenta 1:\n" +  cuenta1.describir());


        CuentaBancaria cuenta2 = new CuentaAhorros("12345","Felipe Ariaz", 200000, 10, 30000);

        System.out.println("Cuenta 2:\n" +  cuenta2.describir());
        System.out.println("--------------------------- Calculamos comision");
        System.out.println("Cuenta 2:\n" +  cuenta2.calcularComision());


        CuentaBancaria cuenta3 = new CuentaCorriente("67890", "Maria Lopez", 500000, 5000, 100000);

        System.out.println("Cuenta 3:\n" + cuenta3.describir());
        System.out.println("Comision cuenta3: " + cuenta3.calcularComision());
        cuenta3.realizarRetiro(500000);
        System.out.println("Saldo cuenta3: " + cuenta3.getSaldo());


        CuentaBancaria cuenta4 = new CuentaInversion("11111", "Juan Perez", 1000000, 12, 24, 50000);

        System.out.println("Cuenta 4:\n" + cuenta4.describir());
        System.out.println("Comision cuenta4: " + cuenta4.calcularComision());
        cuenta4.realizarRetiro(500000);
        System.out.println("Saldo cuenta4: " + cuenta4.getSaldo());


    }
}
