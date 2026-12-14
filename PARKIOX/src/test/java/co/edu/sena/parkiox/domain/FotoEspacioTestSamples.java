package co.edu.sena.parkiox.domain;

import java.util.Random;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicLong;

public class FotoEspacioTestSamples {

    private static final Random random = new Random();
    private static final AtomicLong longCount = new AtomicLong(random.nextInt() + 2L * Integer.MAX_VALUE);

    public static FotoEspacio getFotoEspacioSample1() {
        return new FotoEspacio().id(1L).urlFoto("urlFoto1");
    }

    public static FotoEspacio getFotoEspacioSample2() {
        return new FotoEspacio().id(2L).urlFoto("urlFoto2");
    }

    public static FotoEspacio getFotoEspacioRandomSampleGenerator() {
        return new FotoEspacio().id(longCount.incrementAndGet()).urlFoto(UUID.randomUUID().toString());
    }
}
