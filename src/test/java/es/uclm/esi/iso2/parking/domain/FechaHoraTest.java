package es.uclm.esi.iso2.parking.domain;

import org.junit.jupiter.api.Test;

import java.time.LocalDateTime;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertSame;

class FechaHoraTest {

    @Test
    void exposesDateAndTimeInMinutes() {
        LocalDateTime fecha = LocalDateTime.of(2026, 11, 24, 13, 47);
        FechaHora fechaHora = new FechaHora(fecha);

        assertSame(fecha, fechaHora.getFecha());
        assertEquals(827, fechaHora.getTime());
    }
}
