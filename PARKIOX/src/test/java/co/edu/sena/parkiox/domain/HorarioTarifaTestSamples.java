package co.edu.sena.parkiox.domain;

import java.util.Random;
import java.util.concurrent.atomic.AtomicLong;

public class HorarioTarifaTestSamples {

    private static final Random random = new Random();
    private static final AtomicLong longCount = new AtomicLong(random.nextInt() + 2L * Integer.MAX_VALUE);

    public static HorarioTarifa getHorarioTarifaSample1() {
        return new HorarioTarifa().id(1L);
    }

    public static HorarioTarifa getHorarioTarifaSample2() {
        return new HorarioTarifa().id(2L);
    }

    public static HorarioTarifa getHorarioTarifaRandomSampleGenerator() {
        return new HorarioTarifa().id(longCount.incrementAndGet());
    }
}
