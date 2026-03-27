import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;


public class PricipalCuenta{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        List<Cuenta> cuentas = new ArrayList<>();
        // Índice de la cuenta seleccionada 
        int actual = -1; 

        System.out.println("======================================");
        System.out.println("  SISTEMA BANCARIO - CLASE CUENTA");
        System.out.println("======================================");

        boolean salir = false;
        while (!salir) {
            System.out.println("\n--- MENÚ PRINCIPAL ---");
            System.out.println("1) Crear nueva cuenta");
            System.out.println("2) Listar cuentas existentes");
            System.out.println("3) Seleccionar cuenta para operar");
            System.out.println("4) Depositar dinero");
            System.out.println("5) Retirar dinero");
            System.out.println("6) Consultar saldo");
            System.out.println("7) Ver estado completo de la cuenta (toString)");
            System.out.println("8) Ver total de cuentas creadas en el banco (Método Estático)");
            System.out.println("9) Asignar o cambiar nombre del titular");
            System.out.println("0) Salir");
            System.out.print("Opción: ");
            String op = sc.nextLine().trim();

            switch (op) {
                case "1": { // Crear cuenta
                    System.out.print("Ingrese el saldo inicial: ");
                    double saldo = Double.parseDouble(sc.nextLine());
                    
                    System.out.print("Ingrese el nombre del titular (o presione Enter para dejar sin nombre): ");
                    String nombre = sc.nextLine().trim();
                    
                    Cuenta nuevaCuenta;
                    if (nombre.isEmpty()) {
                        nuevaCuenta = new Cuenta(saldo); // Llama al constructor de 1 parámetro
                    } else {
                        nuevaCuenta = new Cuenta(saldo, nombre); // Llama al constructor principal
                    }
                    
                    cuentas.add(nuevaCuenta);
                    System.out.println("¡Cuenta " + nuevaCuenta.getCodCuenta() + " creada con éxito!");
                    
                    if (cuentas.size() == 1) {
                        actual = 0;
                        System.out.println("Cuenta seleccionada automáticamente para operar.");
                    }
                    break;
                }
                case "2": { // Listar cuentas
                    if (cuentas.isEmpty()) {
                        System.out.println("No hay cuentas creadas aún.");
                    } else {
                        System.out.println("--- Lista de Cuentas ---");
                        for (int i = 0; i < cuentas.size(); i++) {
                            Cuenta c = cuentas.get(i);
                            // Ponemos * para indicar cuál es la cuenta seleccionada actualmente
                            String marca = (i == actual) ? " [*]" : "";
                            System.out.println(i + ") " + c.getCodCuenta() + " - " + c.getNombreCuentaHabiente() + marca);
                        }
                    }
                    break;
                }
                case "3": { // Seleccionar cuenta
                    if (cuentas.isEmpty()) {
                        System.out.println("No hay cuentas para seleccionar.");
                        break;
                    }
                    System.out.print("Ingrese el número (índice 0, 1, 2...) de la cuenta que desea seleccionar: ");
                    int indice = Integer.parseInt(sc.nextLine());
                    
                    if (indice >= 0 && indice < cuentas.size()) {
                        actual = indice;
                        System.out.println("Cuenta " + cuentas.get(actual).getCodCuenta() + " seleccionada.");
                    } else {
                        System.out.println("Error: Índice no válido.");
                    }
                    break;
                }
                case "4": { // Depositar
                if (actual < 0 || cuentas.isEmpty()) {
                        System.out.println("Error: Debe crear y seleccionar una cuenta primero.");
                        break;
                }
                    try{
                        System.out.print("Ingrese el monto a depositar: ");
                        double monto = Double.parseDouble(sc.nextLine());
                        cuentas.get(actual).depositar(monto);
                        System.out.println("Depósito procesado. Nuevo saldo: $" + cuentas.get(actual).getSaldo());
                        break;
                }  catch (NumberFormatException e){
                    System.out.println("Error: Formato inválido. Debe ingresar solo números.Transacción cancelada.");
                } break;
                }
                case "5": { // Retirar
                if (actual < 0 || cuentas.isEmpty()) {
                        System.out.println("Error: Debe crear y seleccionar una cuenta primero.");
                        break;
                    }
                    try{
                        System.out.print("Ingrese el monto a retirar: ");
                        double monto = Double.parseDouble(sc.nextLine());
                        cuentas.get(actual).retirar(monto); 
                } catch (NumberFormatException e){
                    System.out.println("Error: Formato inválido. Debe ingresar solo números.Transacción cancelada.");
                } break;
                }
            case "6": { // Consultar saldo
                    if (actual < 0 || cuentas.isEmpty()) {
                        System.out.println("Error: Debe crear y seleccionar una cuenta primero.");
                        break;
                    }
                    System.out.println("El saldo actual es: $" + cuentas.get(actual).getSaldo());
                    break;
                }
                case "7": { // toString
                    if (actual < 0 || cuentas.isEmpty()) {
                        System.out.println("Error: Debe crear y seleccionar una cuenta primero.");
                        break;
                    }
                    System.out.println(cuentas.get(actual).toString());
                    break;
                }
                case "8": { // Atributo Estático
                    System.out.println("Total de cuentas creadas a nivel global en el banco: " + Cuenta.getCantCuentasCreadas());
                    break;
                }
                case "9": { // Asignar nombre
                    if (actual < 0 || cuentas.isEmpty()) {
                        System.out.println("Error: Debe crear y seleccionar una cuenta primero.");
                        break;
                    }
                    System.out.print("Ingrese el nombre del titular para esta cuenta: ");
                    String nuevoNombre = sc.nextLine().trim();
                    cuentas.get(actual).setNombreCuentaHabiente(nuevoNombre);
                    System.out.println("¡Nombre actualizado con éxito a: " + nuevoNombre + "!");
                    break;
                }
                case "0": {
                    salir = true;
                    System.out.println("Gracias por utilizar el sistema bancario. ¡Hasta luego!");
                    break;
                }
                default:
                    System.out.println("Opción inválida. Intente de nuevo.");
            }
        }
        sc.close();
    }
}