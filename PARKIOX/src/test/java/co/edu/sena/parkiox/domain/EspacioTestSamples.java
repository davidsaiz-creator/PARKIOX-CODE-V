package co.edu.sena.parkiox.domain;

import java.util.Random;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicLong;

public class EspacioTestSamples {

    private static final Random random = new Random();
    private static final AtomicLong longCount = new AtomicLong(random.nextInt() + 2L * Integer.MAX_VALUE);

    public static Espacio getEspacioSample1() {
        return new Espacio().id(1L).numero("numero1");
    }

    public static Espacio getEspacioSample2() {
        return new Espacio().id(2L).numero("numero2");
    }

    public static Espacio getEspacioRandomSampleGenerator() {
        return new Espacio().id(longCount.incrementAndGet()).numero(UUID.randomUUID().toString());
    }
}
