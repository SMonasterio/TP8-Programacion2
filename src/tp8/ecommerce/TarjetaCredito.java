/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package tp8.ecommerce;

/**
 *
 * @author sofim
 */
public class TarjetaCredito implements PagoConDescuento {

    @Override
    public void procesarPago(double monto) {
        System.out.println("Pago con tarjeta procesado por $" + monto);
    }

    @Override
    public double aplicarDescuento(double monto) {
        double montoConDescuento = monto * 0.95; // 5% de descuento
        System.out.println("Descuento aplicado (5%). Total: $" + montoConDescuento);
        return montoConDescuento;
    }
}
