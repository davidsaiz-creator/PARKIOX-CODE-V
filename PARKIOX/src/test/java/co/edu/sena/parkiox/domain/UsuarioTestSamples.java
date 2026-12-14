package co.edu.sena.parkiox.domain;

import java.util.Random;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicLong;

public class UsuarioTestSamples {

    private static final Random random = new Random();
    private static final AtomicLong longCount = new AtomicLong(random.nextInt() + 2L * Integer.MAX_VALUE);

    public static Usuario getUsuarioSample1() {
        return new Usuario().id(1L).email("email1").password("password1");
    }

    public static Usuario getUsuarioSample2() {
        return new Usuario().id(2L).email("email2").password("password2");
    }

    public static Usuario getUsuarioRandomSampleGenerator() {
        return new Usuario().id(longCount.incrementAndGet()).email(UUID.randomUUID().toString()).password(UUID.randomUUID().toString());
    }
}
