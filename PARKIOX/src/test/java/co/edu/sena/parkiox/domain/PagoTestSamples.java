package co.edu.sena.parkiox.domain;

import java.util.Random;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicLong;

public class PagoTestSamples {

    private static final Random random = new Random();
    private static final AtomicLong longCount = new AtomicLong(random.nextInt() + 2L * Integer.MAX_VALUE);

    public static Pago getPagoSample1() {
        return new Pago().id(1L).referenciaExterna("referenciaExterna1").comprobanteUrl("comprobanteUrl1");
    }

    public static Pago getPagoSample2() {
        return new Pago().id(2L).referenciaExterna("referenciaExterna2").comprobanteUrl("comprobanteUrl2");
    }

    public static Pago getPagoRandomSampleGenerator() {
        return new Pago()
            .id(longCount.incrementAndGet())
            .referenciaExterna(UUID.randomUUID().toString())
            .comprobanteUrl(UUID.randomUUID().toString());
    }
}
