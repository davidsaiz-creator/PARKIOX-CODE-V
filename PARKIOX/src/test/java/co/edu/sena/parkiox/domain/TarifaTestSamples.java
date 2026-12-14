package co.edu.sena.parkiox.domain;

import java.util.Random;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicLong;

public class TarifaTestSamples {

    private static final Random random = new Random();
    private static final AtomicLong longCount = new AtomicLong(random.nextInt() + 2L * Integer.MAX_VALUE);

    public static Tarifa getTarifaSample1() {
        return new Tarifa().id(1L).nombreTarifa("nombreTarifa1").descripcion("descripcion1").estado("estado1");
    }

    public static Tarifa getTarifaSample2() {
        return new Tarifa().id(2L).nombreTarifa("nombreTarifa2").descripcion("descripcion2").estado("estado2");
    }

    public static Tarifa getTarifaRandomSampleGenerator() {
        return new Tarifa()
            .id(longCount.incrementAndGet())
            .nombreTarifa(UUID.randomUUID().toString())
            .descripcion(UUID.randomUUID().toString())
            .estado(UUID.randomUUID().toString());
    }
}
