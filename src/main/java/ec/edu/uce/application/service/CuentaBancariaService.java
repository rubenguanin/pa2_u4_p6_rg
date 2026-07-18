package ec.edu.uce.application.service;

import java.math.BigDecimal;

import io.smallrye.mutiny.Uni;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.transaction.Transactional;

@ApplicationScoped
@Transactional
public class CuentaBancariaService {

    public BigDecimal agregaMonto(String numeroCuenta, BigDecimal monto) {
        System.out.println("nombre hilo main" + Thread.currentThread().threadId());

        try {
            Thread.sleep(2000);
        } catch (InterruptedException e) {
            // TODO Auto-generated catch block
            e.printStackTrace();
        }

        BigDecimal saldo = BigDecimal.valueOf(1000);
        saldo = saldo.add(monto);
        return saldo;
    }

    public BigDecimal restaMonto(String numeroCuenta, BigDecimal monto) {
        System.out.println("nombre hilo main" + Thread.currentThread().threadId());

        try {
            Thread.sleep(2000);
        } catch (InterruptedException e) {
            // TODO Auto-generated catch block
            e.printStackTrace();
        }
        BigDecimal saldo = BigDecimal.valueOf(2000);
        saldo = saldo.subtract(monto);
        return saldo;
    }

    // Uni es la promesa y lo que esta dentro de que es la promesa
    public Uni<BigDecimal> agregaMontoPromesa(String numeroCuenta, BigDecimal monto) {

        return Uni.createFrom().item(this.agregaMonto(numeroCuenta, monto));
    }

    public Uni<BigDecimal> restaMontoPormesa(String numeroCuenta, BigDecimal monto) {

        return Uni.createFrom().item(() -> {
            // Todo lo que demora en ejecutar
            System.out.println("nombre hilo main" + Thread.currentThread().threadId());

            try {
                Thread.sleep(2000);
            } catch (InterruptedException e) {
                // TODO Auto-generated catch block
                e.printStackTrace();
            }
            BigDecimal saldo = BigDecimal.valueOf(2000);
            saldo = saldo.subtract(monto);
            return saldo;
        });
    }

}
