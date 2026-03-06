
package cuenta;

public class CuentaBanco {
    private double saldo;
    private String estadoCuenta;

    public CuentaBanco(double saldo, String estadoCuenta) {
        this.saldo = saldo;
        this.estadoCuenta = estadoCuenta;
    }

    public double getSaldo() {
        return saldo;
    }

    public void setSaldo(double saldo) {
        this.saldo = saldo;
    }

    public String getEstadoCuenta() {
        return estadoCuenta;
    }

    public void setEstadoCuenta(String estadoCuenta) {
        this.estadoCuenta = estadoCuenta;
    }

    @Override
    public String toString() {
        return super.toString(); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/OverriddenMethodBody
    }
}
    
    