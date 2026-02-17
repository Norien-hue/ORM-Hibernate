import dao.PersonajeDAO;
import dao.RazaDAO;
import model.Personaje;
import model.Raza;
import util.HibernateUtil;

import java.time.LocalDate;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        try {
            // 1. Insertar razas
            System.out.println("=== Insertando razas ===");
            RazaDAO razaDAO = new RazaDAO();

            Raza hobbit = new Raza("Hobbit", "Sigilo y resistencia", "La Comarca", 100);
            Raza elfo = new Raza("Elfo", "Inmortalidad y visión aguda", "Rivendel", 999999);
            Raza humano = new Raza("Humano", "Adaptabilidad y coraje", "Gondor", 80);
            Raza enano = new Raza("Enano", "Fuerza y artesanía", "Erebor", 250);

            razaDAO.guardar(hobbit);
            razaDAO.guardar(elfo);
            razaDAO.guardar(humano);
            razaDAO.guardar(enano);

            System.out.println("Razas insertadas.");

            // 2. Insertar personajes (mínimo 2 por raza)
            System.out.println("\n=== Insertando personajes ===");
            PersonajeDAO personajeDAO = new PersonajeDAO();

            // Hobbits
            Personaje frodo = new Personaje("Frodo Bolsón", 50, "Dardo", 45.0, LocalDate.of(2968, 9, 22), hobbit);
            Personaje sam = new Personaje("Sam Gamyi", 38, "Dardo", 40.0, LocalDate.of(2980, 4, 6), hobbit);
            // Elfos
            Personaje legolas = new Personaje("Legolas", 2931, "Arco élfico", 80.0, LocalDate.of(87, 1, 1), elfo);
            Personaje galadriel = new Personaje("Galadriel", 7000, "Nenya", 95.0, LocalDate.of(1000, 1, 1), elfo);
            // Humanos
            Personaje aragorn = new Personaje("Aragorn", 87, "Andúril", 85.0, LocalDate.of(2931, 3, 1), humano);
            Personaje boromir = new Personaje("Boromir", 41, "Espada", 70.0, LocalDate.of(2978, 1, 1), humano);
            // Enanos
            Personaje gimli = new Personaje("Gimli", 139, "Hacha de batalla", 75.0, LocalDate.of(2879, 1, 1), enano);
            Personaje thorin = new Personaje("Thorin", 195, "Orcrist", 88.0, LocalDate.of(2746, 1, 1), enano);

            personajeDAO.guardar(frodo);
            personajeDAO.guardar(sam);
            personajeDAO.guardar(legolas);
            personajeDAO.guardar(galadriel);
            personajeDAO.guardar(aragorn);
            personajeDAO.guardar(boromir);
            personajeDAO.guardar(gimli);
            personajeDAO.guardar(thorin);

            System.out.println("Personajes insertados.");

            // 3. Consultar todos los personajes
            System.out.println("\n=== Todos los personajes ===");
            List<Personaje> todos = personajeDAO.obtenerTodos();
            todos.forEach(p -> System.out.println(p.getNombre() + " - " + p.getRaza().getNombre()));

            // 4. Búsqueda de personajes por raza (por ejemplo, Elfos)
            System.out.println("\n=== Personajes Elfos ===");
            List<Personaje> elfos = personajeDAO.buscarPorRaza(elfo.getId());
            elfos.forEach(p -> System.out.println(p.getNombre()));

            // 5. Búsqueda de personajes por rango de nivel de poder (ej: entre 70 y 90)
            System.out.println("\n=== Personajes con nivel entre 70 y 90 ===");
            List<Personaje> rangoPoder = personajeDAO.buscarPorRangoNivelPoder(70.0, 90.0);
            rangoPoder.forEach(p -> System.out.println(p.getNombre() + " - Poder: " + p.getNivelPoder()));

            // 6. Actualizar nivel de poder de un personaje (por ejemplo, Frodo sube a 50)
            System.out.println("\n=== Actualizando nivel de Frodo ===");
            frodo.setNivelPoder(50.0);
            personajeDAO.actualizar(frodo);
            System.out.println("Nuevo poder de Frodo: " + personajeDAO.obtenerPorId(frodo.getId()).getNivelPoder());

            // 7. Eliminar un personaje (por ejemplo, Boromir)
            System.out.println("\n=== Eliminando a Boromir ===");
            personajeDAO.eliminar(boromir.getId());
            System.out.println("Boromir eliminado.");

            // 8. Listado de personajes de una raza específica (Enanos)
            System.out.println("\n=== Personajes Enanos ===");
            List<Personaje> enanos = personajeDAO.buscarPorRaza(enano.getId());
            enanos.forEach(p -> System.out.println(p.getNombre()));

            // 9. Mostrar los 5 personajes más poderosos
            System.out.println("\n=== Top 5 personajes más poderosos ===");
            List<Personaje> top5 = personajeDAO.obtenerMasPoderosos(5);
            top5.forEach(p -> System.out.println(p.getNombre() + " - Poder: " + p.getNivelPoder()));

            // 10. Consultas adicionales (las haremos con métodos auxiliares dentro del main o llamando a consultas personalizadas)
            System.out.println("\n=== Consultas adicionales ===");

            // a) Estadísticas por raza (contar personajes por raza)
            System.out.println("Número de personajes por raza:");
            List<Raza> todasRazas = razaDAO.obtenerTodas();
            for (Raza r : todasRazas) {
                // Para evitar LazyInitializationException, obtenemos la raza con personajes
                Raza razaConPersonajes = razaDAO.obtenerConPersonajes(r.getId());
                int cantidad = razaConPersonajes.getPersonajes().size();
                System.out.println(r.getNombre() + ": " + cantidad + " personajes");
            }

            // b) Raza más numerosa
            System.out.println("\nRaza más numerosa:");
            Raza masNumerosa = null;
            int maxPersonajes = -1;
            for (Raza r : todasRazas) {
                Raza razaConPersonajes = razaDAO.obtenerConPersonajes(r.getId());
                int cantidad = razaConPersonajes.getPersonajes().size();
                if (cantidad > maxPersonajes) {
                    maxPersonajes = cantidad;
                    masNumerosa = r;
                }
            }
            if (masNumerosa != null) {
                System.out.println(masNumerosa.getNombre() + " con " + maxPersonajes + " personajes");
            }

            // c) Personajes antiguos (más de 100 años)
            System.out.println("\nPersonajes con más de 100 años:");
            // Podríamos hacer una consulta específica, pero aquí usamos filtrado en memoria (no recomendado para grandes volúmenes, pero vale para el ejemplo)
            List<Personaje> todosPersonajes = personajeDAO.obtenerTodos();
            todosPersonajes.stream()
                    .filter(p -> p.getEdad() != null && p.getEdad() > 100)
                    .forEach(p -> System.out.println(p.getNombre() + " - Edad: " + p.getEdad()));

        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            // Cerrar la SessionFactory al finalizar
            HibernateUtil.shutdown();
        }
    }
}