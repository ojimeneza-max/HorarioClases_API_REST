package uteq.ec.Horario.component;

import org.springframework.stereotype.Component;
import java.util.concurrent.atomic.AtomicInteger;

@Component
public class CodigoHorarioGenerator {

    private final AtomicInteger secuencia = new AtomicInteger(10);

    public String generarSiguienteCodigo() {
        int siguiente = secuencia.incrementAndGet();
        return String.format("HOR-%04d", siguiente);
    }
}