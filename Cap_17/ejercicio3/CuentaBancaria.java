public class CuentaBancaria {

   private double saldo;

   public CuentaBancaria(double saldoInicial) {
      if (saldoInicial < 0) {
         throw new IllegalArgumentException("El saldo inicial no puede ser negativo: " + saldoInicial);
      }
      this.saldo = saldoInicial;
   }

   public void ingresar(double cantidad) {
      if (cantidad < 0) {
         throw new IllegalArgumentException("La cantidad a ingresar no puede ser negativa: " + cantidad);
      }
      saldo += cantidad;
   }

   public void retirar(double cantidad) {
      if (cantidad < 0) {
         throw new IllegalArgumentException("La cantidad a retirar no puede ser negativa: " + cantidad);
      }
      if (cantidad > saldo) {
         throw new IllegalArgumentException("Saldo insuficiente: se intentó retirar " + cantidad
            + " pero el saldo disponible es " + saldo);
      }
      saldo -= cantidad;
   }

   public double getSaldo() {
      return saldo;
   }
}
