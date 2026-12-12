package es.uclm.esi.iso2.parking.domain;

import es.uclm.esi.iso2.parking.exceptions.InvalidStayPeriodException;
import es.uclm.esi.iso2.parking.exceptions.InvalidTicketException;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import java.time.LocalDateTime;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertThrows;

class EstanciaTest {

    @Test
    void constructorRejectsNullEntryAndExit() {
        FechaHora valid = fechaHora(0);

        assertThrows(InvalidTicketException.class, () -> new Estancia(null, valid));
        assertThrows(InvalidTicketException.class, () -> new Estancia(valid, null));
        assertThrows(InvalidTicketException.class, () -> new Estancia(null, null));
    }

    @Test
    void constructorRejectsExitBeforeEntry() {
        FechaHora entrada = fechaHora(60);
        FechaHora salida = fechaHora(30);

        assertThrows(InvalidStayPeriodException.class, () -> new Estancia(entrada, salida));
    }

    @Test
    void constructorStoresEntryAndExit() throws InvalidTicketException, InvalidStayPeriodException {
        FechaHora entrada = fechaHora(0);
        FechaHora salida = fechaHora(60);

        Estancia estancia = new Estancia(entrada, salida);

        assertSame(entrada, estancia.getEntrada());
        assertSame(salida, estancia.getSalida());
    }

    @ParameterizedTest
    @CsvSource({
            "0, 0.0",
            "30, 0.0",
            "31, 0.05",
            "60, 1.5",
            "430, 20.0",
            "431, 20.0",
            "500, 20.0",
            "600, 20.0",
            "2000, 40.0"
    })
    void calculatesCostAtTariffBoundaries(long minutes, double expectedCost)
            throws InvalidTicketException, InvalidStayPeriodException {
        FechaHora entrada = fechaHora(0);
        FechaHora salida = fechaHora(minutes);
        Estancia estancia = new Estancia(entrada, salida);

        assertEquals(expectedCost, estancia.calcularCosteTotal(entrada, salida), 0.0001);
    }

    @Test
    void calculatesDurationAcrossMidnight() throws InvalidTicketException, InvalidStayPeriodException {
        FechaHora entrada = new FechaHora(LocalDateTime.of(2026, 11, 24, 23, 40));
        FechaHora salida = new FechaHora(LocalDateTime.of(2026, 11, 25, 0, 30));
        Estancia estancia = new Estancia(entrada, salida);

        assertEquals(1.0, estancia.calcularCosteTotal(entrada, salida), 0.0001);
    }

    private static FechaHora fechaHora(long minutesAfterStart) {
        return new FechaHora(LocalDateTime.of(2026, 11, 24, 10, 0).plusMinutes(minutesAfterStart));
    }
}
