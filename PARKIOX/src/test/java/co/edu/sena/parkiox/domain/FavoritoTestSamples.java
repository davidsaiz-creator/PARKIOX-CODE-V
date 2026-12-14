package co.edu.sena.parkiox.domain;

import java.util.Random;
import java.util.concurrent.atomic.AtomicLong;

public class FavoritoTestSamples {

    private static final Random random = new Random();
    private static final AtomicLong longCount = new AtomicLong(random.nextInt() + 2L * Integer.MAX_VALUE);

    public static Favorito getFavoritoSample1() {
        return new Favorito().id(1L);
    }

    public static Favorito getFavoritoSample2() {
        return new Favorito().id(2L);
    }

    public static Favorito getFavoritoRandomSampleGenerator() {
        return new Favorito().id(longCount.incrementAndGet());
    }
}
