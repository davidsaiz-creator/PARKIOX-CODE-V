package co.edu.sena.parkiox.domain;

import java.util.Random;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicLong;

public class CuentaVehiculoTestSamples {

    private static final Random random = new Random();
    private static final AtomicLong longCount = new AtomicLong(random.nextInt() + 2L * Integer.MAX_VALUE);

    public static CuentaVehiculo getCuentaVehiculoSample1() {
        return new CuentaVehiculo().id(1L).color("color1").urlTarjetaPropiedad("urlTarjetaPropiedad1").urlFoto("urlFoto1");
    }

    public static CuentaVehiculo getCuentaVehiculoSample2() {
        return new CuentaVehiculo().id(2L).color("color2").urlTarjetaPropiedad("urlTarjetaPropiedad2").urlFoto("urlFoto2");
    }

    public static CuentaVehiculo getCuentaVehiculoRandomSampleGenerator() {
        return new CuentaVehiculo()
            .id(longCount.incrementAndGet())
            .color(UUID.randomUUID().toString())
            .urlTarjetaPropiedad(UUID.randomUUID().toString())
            .urlFoto(UUID.randomUUID().toString());
    }
}
