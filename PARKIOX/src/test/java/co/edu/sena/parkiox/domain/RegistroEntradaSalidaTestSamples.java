package co.edu.sena.parkiox.domain;

import java.util.Random;
import java.util.concurrent.atomic.AtomicLong;

public class RegistroEntradaSalidaTestSamples {

    private static final Random random = new Random();
    private static final AtomicLong longCount = new AtomicLong(random.nextInt() + 2L * Integer.MAX_VALUE);

    public static RegistroEntradaSalida getRegistroEntradaSalidaSample1() {
        return new RegistroEntradaSalida().id(1L);
    }

    public static RegistroEntradaSalida getRegistroEntradaSalidaSample2() {
        return new RegistroEntradaSalida().id(2L);
    }

    public static RegistroEntradaSalida getRegistroEntradaSalidaRandomSampleGenerator() {
        return new RegistroEntradaSalida().id(longCount.incrementAndGet());
    }
}
