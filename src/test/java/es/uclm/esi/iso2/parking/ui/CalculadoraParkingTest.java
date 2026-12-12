package es.uclm.esi.iso2.parking.ui;

import org.junit.jupiter.api.Test;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.InputStream;
import java.io.PrintStream;
import java.nio.charset.StandardCharsets;

import static org.junit.jupiter.api.Assertions.assertTrue;

class CalculadoraParkingTest {

    @Test
    void mainReadsTicketsAndPrintsParkingCost() throws Exception {
        InputStream originalIn = System.in;
        PrintStream originalOut = System.out;
        ByteArrayOutputStream output = new ByteArrayOutputStream();
        String input = "24/11/2026 10:00" + System.lineSeparator()
                + "24/11/2026 11:30" + System.lineSeparator();

        try {
            System.setIn(new ByteArrayInputStream(input.getBytes(StandardCharsets.UTF_8)));
            System.setOut(new PrintStream(output, true, StandardCharsets.UTF_8));

            CalculadoraParking.main(new String[0]);

            assertTrue(output.toString(StandardCharsets.UTF_8)
                    .contains("El coste total de la estancia es: 3.0"));
        } finally {
            System.setIn(originalIn);
            System.setOut(originalOut);
        }
    }
}
