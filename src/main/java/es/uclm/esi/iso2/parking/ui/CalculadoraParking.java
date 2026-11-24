package es.uclm.esi.iso2.parking.ui;

import es.uclm.esi.iso2.parking.domain.Estancia;
import es.uclm.esi.iso2.parking.domain.FechaHora;
import es.uclm.esi.iso2.parking.exceptions.InvalidStayPeriodException;
import es.uclm.esi.iso2.parking.exceptions.InvalidTicketException;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Scanner;

public class CalculadoraParking {

    //Clase principal desde la que se ejecuta el programa

    public final static Scanner TECLADO = new Scanner(System.in);
    public static void main(String[] args) throws InvalidTicketException, InvalidStayPeriodException {
        System.out.println("Bienvenido a la calculadora de parking");
        System.out.println("Introduce la fecha y hora de entrada (dd/mm/yyyy hh:mm):");
        String entradaTexto = TECLADO.nextLine();
        System.out.println("Introduce la fecha y hora de salida (dd/mm/yyyy hh:mm):");
        String salidaTexto = TECLADO.nextLine();

        LocalDateTime entrada = LocalDateTime.parse(entradaTexto, DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm"));
        LocalDateTime salida = LocalDateTime.parse(salidaTexto, DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm"));

        //Creamos objetos FechaHora a partir de las fechas y horas introducidas
        FechaHora fechaHoraEntrada = new FechaHora(entrada);
        FechaHora fechaHoraSalida = new FechaHora(salida);

        //Creamos un objeto Estancia a partir de las fechas y horas de entrada y salida
        Estancia estancia = new Estancia(fechaHoraEntrada, fechaHoraSalida);

        //Calculamos el coste total de la estancia
        double costeTotal = estancia.calcularCosteTotal(fechaHoraEntrada, fechaHoraSalida);
        System.out.println("El coste total de la estancia es: " + costeTotal);

    }
}
