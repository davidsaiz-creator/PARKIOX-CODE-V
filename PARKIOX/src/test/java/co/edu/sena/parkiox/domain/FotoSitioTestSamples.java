package co.edu.sena.parkiox.domain;

import java.util.Random;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicLong;

public class FotoSitioTestSamples {

    private static final Random random = new Random();
    private static final AtomicLong longCount = new AtomicLong(random.nextInt() + 2L * Integer.MAX_VALUE);

    public static FotoSitio getFotoSitioSample1() {
        return new FotoSitio().id(1L).urlFoto("urlFoto1");
    }

    public static FotoSitio getFotoSitioSample2() {
        return new FotoSitio().id(2L).urlFoto("urlFoto2");
    }

    public static FotoSitio getFotoSitioRandomSampleGenerator() {
        return new FotoSitio().id(longCount.incrementAndGet()).urlFoto(UUID.randomUUID().toString());
    }
}
