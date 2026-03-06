
    package start.newpackage;
    import cuenta.CuentaBanco;
    import java.util.Scanner;


    public class Main {

        public static void main(String[] args) {

            Scanner sc = new Scanner(System.in);
            CuentaBanco cuenta = null;
            int opcion = 0;

            while (opcion != 5) {

                System.out.println("\n¿Qué desea hacer?");
                System.out.println("1. Crear cuenta");
                System.out.println("2. Revisar saldo");
                System.out.println("3. Realizar depósito");
                System.out.println("4. Retirar dinero");
                System.out.println("5. Salir");
                System.out.print("Seleccione una opción: ");

                opcion = sc.nextInt();

                switch (opcion) {

                    case 1:
                        System.out.print("Ingrese saldo inicial: ");
                        double saldoInicial = sc.nextDouble();

                        if (saldoInicial < 0) {
                            System.out.println("No se permiten valores negativos.");
                        } else {
                            cuenta = new CuentaBanco(saldoInicial, "Activa");
                            System.out.println("Cuenta creada exitosamente.");
                        }
                        break;

                    case 2:
                        if (cuenta != null) {
                            System.out.println("Su saldo es: " + cuenta.getSaldo());
                        } else {
                            System.out.println("Primero debe crear una cuenta.");
                        }
                        break;

                    case 3:
                        if (cuenta != null) {
                            System.out.print("Ingrese el monto a depositar: ");
                            double monto = sc.nextDouble();

                            if (monto <= 0) {
                                System.out.println("No se permiten valores negativos o cero.");
                            } else {
                                cuenta.setSaldo(cuenta.getSaldo() + monto);
                                System.out.println("Depósito realizado.");
                                System.out.println("Nuevo saldo: " + cuenta.getSaldo());
                            }
                        } else {
                            System.out.println("Primero debe crear una cuenta.");
                        }
                        break;

                    case 4:
                        if (cuenta != null) {
                            System.out.print("Ingrese el monto a retirar: ");
                            double retiro = sc.nextDouble();

                            if (retiro <= 0) {
                                System.out.println("No se permiten valores negativos o cero.");
                            } else if (retiro > cuenta.getSaldo()) {
                                System.out.println("Fondos insuficientes.");
                            } else {
                                cuenta.setSaldo(cuenta.getSaldo() - retiro);
                                System.out.println("Retiro realizado.");
                                System.out.println("Nuevo saldo: " + cuenta.getSaldo());
                            }
                        } else {
                            System.out.println("Primero debe crear una cuenta.");
                        }
                        break;

                    case 5:
                        System.out.println("Gracias por usar el sistema.");
                        break;

                    default:
                        System.out.println("Opción no válida.");
                }
            }

            sc.close();
        }
    }

        