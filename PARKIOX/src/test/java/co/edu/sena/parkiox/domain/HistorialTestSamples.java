package co.edu.sena.parkiox.domain;

import java.util.Random;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicLong;

public class HistorialTestSamples {

    private static final Random random = new Random();
    private static final AtomicLong longCount = new AtomicLong(random.nextInt() + 2L * Integer.MAX_VALUE);

    public static Historial getHistorialSample1() {
        return new Historial().id(1L).metodoAcceso("metodoAcceso1").observaciones("observaciones1");
    }

    public static Historial getHistorialSample2() {
        return new Historial().id(2L).metodoAcceso("metodoAcceso2").observaciones("observaciones2");
    }

    public static Historial getHistorialRandomSampleGenerator() {
        return new Historial()
            .id(longCount.incrementAndGet())
            .metodoAcceso(UUID.randomUUID().toString())
            .observaciones(UUID.randomUUID().toString());
    }
}
