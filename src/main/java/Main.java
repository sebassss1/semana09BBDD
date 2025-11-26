import servicios.ServicioCasasDynamo;

import java.time.LocalDate;
import java.util.Arrays;

public class Main {

    public static void main(String[] args) {
        ServicioCasasDynamo servicioCasasDynamo = new ServicioCasasDynamo();
        // crear tabla
        servicioCasasDynamo.crearTabla("CasaHogwarts");

        // rellenar la tabla
        servicioCasasDynamo.ocuparCasajson("src/main/resources/hogwarts.json");

        // Mostrar equipos
        servicioCasasDynamo.mostrarTodasLasCasas();
/*
      // Crear un equipo y pilotos de prueba
      Piloto piloto1 = new Piloto();
      piloto1.setNombre("Isack Hadjar");
      piloto1.setNumero(98);
      piloto1.setFechaNacimiento(String.valueOf(LocalDate.of(2004, 9, 28)));
      piloto1.setNacionalidad("France");

      Piloto piloto2 = new Piloto();
      piloto2.setNombre("Pepe Martí");
      piloto2.setNumero(99);
      piloto2.setFechaNacimiento(String.valueOf(LocalDate.of(2005, 6, 13)));
      piloto2.setNacionalidad("Spain");

      Equipo equipo = new Equipo();
      equipo.setNombre("Campos Racing");
      equipo.setNacionalidad("Spain");
      equipo.setPilotos(Arrays.asList(piloto1, piloto2));

      // Insertar el equipo
      servicioCasasDynamo.insertarEquipo(equipo);

      // Obtener el equipo
      Equipo equipoObtenido = servicioCasasDynamo.obtenerEquipo("Campos Racing");
      System.out.println("Equipo obtenido: " + equipoObtenido);

      // Actualizar equipo
      equipo.setNacionalidad("Andorra");
      servicioCasasDynamo.actualizarEquipo(equipo);
      // Obtener el equipo
      equipoObtenido = operacionesDynamoDB.obtenerEquipo("Campos Racing");
      System.out.println("Equipo obtenido: " + equipoObtenido);

        // Borrar equipo
       servicioCasasDynamo.borrarEquipo("Campos Racing");
      // Borrar la tabla al finalizar
      servicioCasasDynamo.borrarTabla("EquiposF1");

 */

        
    }

}
