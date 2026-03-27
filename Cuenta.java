import java.util.Date;
import java.text.SimpleDateFormat;

public class Cuenta{
    // Es de clase 
    private static int cantCuentasCreadas = 0;
    // De instancia 
    private String codCuenta;
    private double saldo;
    private String nombreCuentaHabiente;
    private String fechaCreacion;
    private int cantDepositosRealizados;
    private int cantRetirosExitososRealizados;
    // Constructor con 2 entredas 
    public Cuenta(double saldoInicial, String nombreCuentaHabiente) {
        saldo = saldoInicial; 
        this.nombreCuentaHabiente = nombreCuentaHabiente; 
        cantDepositosRealizados = 0;
        cantRetirosExitososRealizados = 0;
        fechaCreacion = new SimpleDateFormat("dd/MM/yyyy HH:mm:ss").format(new Date());
        cantCuentasCreadas++;
        codCuenta = "CTA-" + cantCuentasCreadas; 
    }
    //Constructor con 1 entrada
    public Cuenta(double saldoInicial) {
        this(saldoInicial, "Sin Nombre Asignado");
    }
    public void depositar(double monto) {
        if (monto > 0) {
            saldo += monto; 
            cantDepositosRealizados++;
        } else {
            System.out.println("Error: El monto a depositar debe ser mayor a 0.");
        }
    }

    public double retirar(double monto) {
        if (validarRetiro(monto)) {
            saldo -= monto; 
            cantRetirosExitososRealizados++;
            System.out.println("Retiro exitoso. Se retiraron $" + monto);
        }
        return saldo; 
    }
    
    private boolean validarRetiro(double monto) {
        if (monto <= 0) {
            System.out.println("Error: El monto a retirar debe ser mayor a 0.");
            return false;
        }
        if (saldo < monto) {
            System.out.println("Error: Fondos insuficientes. Saldo actual: " + saldo);
            return false;
        }
        return true; 
    }

  
    public void setNombreCuentaHabiente(String nombreCuentaHabiente) {
        
        this.nombreCuentaHabiente = nombreCuentaHabiente;
    }

    public String getCodCuenta() {
        return codCuenta; 
    }

    public String getNombreCuentaHabiente() {
        return nombreCuentaHabiente; 
    }

    public double getSaldo() {
        return saldo; 
    }

    // Método de clase (Estático)
    public static int getCantCuentasCreadas() {
        return cantCuentasCreadas;
    }

    
    public String toString() {
        String reporte = "======================================\n";
        reporte += "          ESTADO DE CUENTA\n";
        reporte += "======================================\n";
        reporte += "Código: " + codCuenta + "\n";
        reporte += "Titular: " + nombreCuentaHabiente + "\n";
        reporte += "Fecha de Apertura: " + fechaCreacion + "\n";
        reporte += "Saldo Actual: $" + String.format("%.2f", saldo) + "\n";
        reporte += "--------------------------------------\n";
        reporte += "Estadísticas:\n";
        reporte += "- Depósitos realizados: " + cantDepositosRealizados + "\n";
        reporte += "- Retiros exitosos: " + cantRetirosExitososRealizados + "\n";
        reporte += "======================================";
        return reporte;
    }
}

    