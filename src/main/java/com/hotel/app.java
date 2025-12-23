package com.hotel;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.Random;
import java.util.Scanner;

public class app {

    // --- VARIABLES GLOBALES ---

    // Capacidades iniciales de las habitaciones
    static final int CAPACIDAD_INICIAL_ESTANDAR = 30;
    static final int CAPACIDAD_INICIAL_SUITE = 20;
    static final int CAPACIDAD_INICIAL_DELUXE = 10;

    // Objeto Scanner para la entrada del usuario
    static Scanner scanner = new Scanner(System.in);

    // Valor del IVA
    static final float IVA = 0.21f;

    // --- HASHMAPS ---

    // HashMaps de consulta (no modifican contenido)
    static HashMap<String, Float> preciosHabitacion = new HashMap<>();
    static HashMap<String, Integer> capacidadInicial = new HashMap<>();
    static HashMap<String, Float> preciosServicios = new HashMap<>();

    // HashMaps dinámicos (cambian en tiempo de ejecución)
    static HashMap<String, Integer> disponibilidad = new HashMap<>();
    /**
     * Estructura del HashMap de reservas:
     * Key: Código de reserva (Integer)
     * Value: ArrayList<String> con los detalles de la reserva
     * Posición 0: Tipo de habitación
     * Posición 1: Precio total
     * Posiciones 2 en adelante: Servicios adicionales
     */
    static HashMap<Integer, ArrayList<String>> reservas = new HashMap<>();

    // --- MÉTODOS A IMPLEMENTAR ---

    /**
     * Bucle principal, menú y gestión de opciones.
     */
    public static void main(String[] args) {
        inicializarPrecios();
        int opcion;
        do {
            mostrarMenu();
            System.out.print("Seleccione una opción: ");
            opcion = scanner.nextInt();
            scanner.nextLine(); // Consumir el salto de línea
            gestionarOpcion(opcion);
        } while (opcion != 6);
    }

    /**
     * Configura precios de habitaciones, servicios adicionales y disponibilidad
     * inicial en los HashMap.
     */
    static void inicializarPrecios() {
        // TODO: Rellenar los HashMaps con los valores iniciales.
        // Precios de las habitaciones
        preciosHabitacion.put("Estándar", 50.0f);
        preciosHabitacion.put("Suite", 100.0f);
        preciosHabitacion.put("Deluxe", 150.0f);

        // Capacidad inicial
        capacidadInicial.put("Estándar", CAPACIDAD_INICIAL_ESTANDAR);
        capacidadInicial.put("Suite", CAPACIDAD_INICIAL_SUITE);
        capacidadInicial.put("Deluxe", CAPACIDAD_INICIAL_DELUXE);
        
        // Disponibilidad inicial (se copia de la capacidad)
        disponibilidad.putAll(capacidadInicial);

        // Precios de los servicios
        preciosServicios.put("Desayuno", 10.0f);
        preciosServicios.put("Gimnasio", 15.0f);
        preciosServicios.put("Spa", 20.0f);
        preciosServicios.put("Piscina", 25.0f);
    }

    /**
     * Muestra el menú principal con las opciones disponibles para el usuario.
     */
    static void mostrarMenu() {
        System.out.println("
===== MENÚ PRINCIPAL =====");
        // TODO: Mostrar las 6 opciones del menú.
        System.out.println("1. Reservar una habitación");
        System.out.println("2. Liberar una habitación");
        System.out.println("3. Consultar disponibilidad");
        System.out.println("4. Consultar datos de una reserva");
        System.out.println("5. Consultar reservas por tipo");
        System.out.println("6. Salir");
    }

    /**
     * Procesa la opción seleccionada y llama al método adecuado.
     */
    static void gestionarOpcion(int opcion) {
        // TODO: Implementar un switch para llamar a los métodos correspondientes a cada opción.
        // Si la opción no es válida, mostrar un mensaje de error.
        switch (opcion) {
            case 1:
                reservarHabitacion();
                break;
            case 2:
                liberarHabitacion();
                break;
            case 3:
                consultarDisponibilidad();
                break;
            case 4:
                obtenerReserva();
                break;
            case 5:
                obtenerReservaPorTipo();
                break;
            case 6:
                System.out.println("Saliendo del sistema... ¡Gracias por utilizar el gestor de reservas!");
                break;
            default:
                System.out.println("Opción no válida. Por favor, intente de nuevo.");
        }
    }

    /**
     * Gestiona todo el proceso de reserva. Incluyendo la selección del tipo de
     * habitación, servicios adicionales, cálculo del precio total y generación de
     * un código de reserva único.
     */
    static void reservarHabitacion() {
        System.out.println("
===== RESERVAR HABITACIÓN =====");
        // TODO: Implementar la lógica de reserva.
        // 1. Llamar a seleccionarTipoHabitacionDisponible()
        // 2. Si hay disponibilidad, llamar a seleccionarServicios()
        // 3. Calcular el precio total con calcularPrecioTotal()
        // 4. Generar un código de reserva con generarCodigoReserva()
        // 5. Crear el ArrayList con los datos de la reserva
        // 6. Añadir la reserva al HashMap 'reservas'
        // 7. Actualizar la disponibilidad
        // 8. Mostrar mensaje de confirmación con el código de reserva.
        // 9. Si no hay disponibilidad, mostrar un mensaje informativo.
        String tipoHabitacion = seleccionarTipoHabitacionDisponible();

        if (tipoHabitacion != null) {
            ArrayList<String> servicios = seleccionarServicios();
            float precioTotal = calcularPrecioTotal(tipoHabitacion, servicios);
            int codigoReserva = generarCodigoReserva();

            ArrayList<String> detallesReserva = new ArrayList<>();
            detallesReserva.add(tipoHabitacion);
            detallesReserva.add(String.valueOf(precioTotal));
            detallesReserva.addAll(servicios);

            reservas.put(codigoReserva, detallesReserva);
            disponibilidad.put(tipoHabitacion, disponibilidad.get(tipoHabitacion) - 1);

            System.out.printf("¡Reserva creada con éxito! Código de reserva: %d
", codigoReserva);
        } else {
            System.out.println("No hay habitaciones disponibles de ese tipo o la selección no fue válida.");
        }
    }

    /**
     * Solicita un tipo de habitación y lo devuelve como String.
     */
    static String seleccionarTipoHabitacion() {
        // TODO: Mostrar los tipos de habitación y solicitar al usuario que elija uno.
        // Devolver el nombre del tipo de habitación como String ("Estándar", "Suite", "Deluxe").
        System.out.println("Seleccione tipo de habitación:");
        System.out.println("1. Estándar");
        System.out.println("2. Suite");
        System.out.println("3. Deluxe");
        System.out.print("Opción: ");
        int opcion = scanner.nextInt();
        scanner.nextLine();

        switch (opcion) {
            case 1: return "Estándar";
            case 2: return "Suite";
            case 3: return "Deluxe";
            default: return null;
        }
    }

    /**
     * Muestra la disponibilidad de los tipos de habitaciones y llama a
     * seleccionarTipoHabitacion(). Si del tipo de habitación seleccionado quedan
     * habitaciones disponibles, lo devuelve. En caso contrario, devuelve null.
     */
    static String seleccionarTipoHabitacionDisponible() {
        // TODO: Mostrar la disponibilidad actual y precios.
        // Luego, llamar a seleccionarTipoHabitacion().
        // Comprobar si hay habitaciones disponibles del tipo seleccionado.
        // Si hay, devolver el tipo. Si no, devolver null.
        System.out.println("Tipos de habitación disponibles:");
        for (Map.Entry<String, Integer> entry : disponibilidad.entrySet()) {
            System.out.printf("%s - %d disponibles - %.2f€
", entry.getKey(), entry.getValue(), preciosHabitacion.get(entry.getKey()));
        }

        String tipoSeleccionado = seleccionarTipoHabitacion();
        if (tipoSeleccionado != null && disponibilidad.get(tipoSeleccionado) > 0) {
            return tipoSeleccionado;
        }
        return null;
    }

    /**
     * Permite al usuario elegir servicios adicionales que quiere añadir a la
     * reserva. Los devuelve en un ArrayList de String que tendrá entre 0 y 4
     * elementos (servicios). Los servicios no se pueden repetir.
     */
    static ArrayList<String> seleccionarServicios() {
        ArrayList<String> serviciosSeleccionados = new ArrayList<>();
        // TODO: Implementar la lógica para seleccionar servicios.
        // 1. Mostrar los servicios disponibles y sus precios.
        // 2. Preguntar al usuario si desea añadir un servicio.
        // 3. Mientras el usuario quiera y no se hayan añadido todos, permitirle elegir.
        // 4. Validar que no se añadan servicios repetidos.
        // 5. Devolver el ArrayList con los servicios seleccionados.
        ArrayList<String> serviciosDisponibles = new ArrayList<>(preciosServicios.keySet());
        String respuesta;

        do {
            System.out.println("
Servicios adicionales:");
            for (int i = 0; i < serviciosDisponibles.size(); i++) {
                String servicio = serviciosDisponibles.get(i);
                if (!serviciosSeleccionados.contains(servicio)) {
                    System.out.printf("%d. %s (%.2f€)
", i + 1, servicio, preciosServicios.get(servicio));
                }
            }
             System.out.println("0. Finalizar");

            System.out.print("¿Desea añadir un servicio? (s/n): ");
            respuesta = scanner.nextLine();

            if (respuesta.equalsIgnoreCase("s")) {
                System.out.print("Seleccione servicio: ");
                int opcionServicio = scanner.nextInt();
                scanner.nextLine();

                if (opcionServicio > 0 && opcionServicio <= serviciosDisponibles.size()) {
                    String servicioElegido = serviciosDisponibles.get(opcionServicio - 1);
                    if (!serviciosSeleccionados.contains(servicioElegido)) {
                        serviciosSeleccionados.add(servicioElegido);
                        System.out.println("Servicio añadido: " + servicioElegido);
                    } else {
                        System.out.println("Ese servicio ya ha sido añadido.");
                    }
                } else {
                    System.out.println("Opción no válida.");
                }
            }
        } while (respuesta.equalsIgnoreCase("s") && serviciosSeleccionados.size() < preciosServicios.size());
        
        return serviciosSeleccionados;
    }

    /**
     * Devuelve el precio total con IVA.
     */
    static float calcularPrecioTotal(String tipo, ArrayList<String> servicios) {
        // TODO: Calcular el precio total.
        // 1. Obtener el precio base de la habitación desde 'preciosHabitacion'.
        // 2. Sumar el precio de cada servicio en el ArrayList desde 'preciosServicios'.
        // 3. Calcular el subtotal.
        // 4. Añadir el IVA.
        // 5. Devolver el total.
        float subtotal = preciosHabitacion.get(tipo);
        for (String servicio : servicios) {
            subtotal += preciosServicios.get(servicio);
        }
        return subtotal * (1 + IVA);
    }

    /**
     * Genera un código único de 3 dígitos no repetido.
     */
    static int generarCodigoReserva() {
        Random rand = new Random();
        int codigo;
        // TODO: Generar un número aleatorio de 3 dígitos (100-999).
        // Asegurarse de que el código no exista ya en el HashMap 'reservas'.
        // Usar un bucle do-while para regenerar el código si ya existe.
        do {
            codigo = 100 + rand.nextInt(900);
        } while (reservas.containsKey(codigo));
        return codigo;
    }

    /**
     * Libera una reserva por su código. Actualiza la disponibilidad del tipo de
     * habitación correspondiente.
     */
    static void liberarHabitacion() {
        System.out.println("
===== LIBERAR HABITACIÓN =====");
        // TODO: Implementar la lógica para liberar una habitación.
        // 1. Pedir al usuario el código de reserva.
        // 2. Comprobar si el código existe en 'reservas'.
        // 3. Si existe:
        //    a. Obtener el tipo de habitación de la reserva.
        //    b. Incrementar la disponibilidad de ese tipo.
        //    c. Eliminar la reserva del HashMap.
        //    d. Mostrar mensaje de éxito.
        // 4. Si no existe, mostrar un mensaje de error.
        System.out.print("Introduzca el código de reserva: ");
        int codigo = scanner.nextInt();
        scanner.nextLine();

        if (reservas.containsKey(codigo)) {
            ArrayList<String> detalles = reservas.get(codigo);
            String tipoHabitacion = detalles.get(0);
            disponibilidad.put(tipoHabitacion, disponibilidad.get(tipoHabitacion) + 1);
            reservas.remove(codigo);
            System.out.println("¡Reserva encontrada! Habitación liberada correctamente.");
            System.out.println("Disponibilidad actualizada.");
        } else {
            System.out.println("No se ha encontrado ninguna reserva con este código.");
        }
    }

    /**
     * Muestra habitaciones libres y ocupadas.
     */
    static void consultarDisponibilidad() {
        System.out.println("
===== DISPONIBILIDAD DE HABITACIONES =====");
        // TODO: Mostrar la disponibilidad.
        // Para cada tipo de habitación, mostrar cuántas hay libres y cuántas ocupadas.
        // Las ocupadas se calculan restando la disponibilidad actual a la capacidad inicial.
        for (String tipo : capacidadInicial.keySet()) {
            int total = capacidadInicial.get(tipo);
            int libres = disponibilidad.get(tipo);
            int ocupadas = total - libres;
            System.out.printf("Tipo %s: %d libres, %d ocupadas
", tipo, libres, ocupadas);
        }
    }

    /**
     * Consulta los datos de una reserva concreta a través del código.
     */
    static void obtenerReserva() {
        System.out.println("
===== CONSULTAR RESERVA =====");
        // TODO: Pedir el código de reserva y llamar a mostrarDatosReserva().
        System.out.print("Introduzca el código de reserva: ");
        int codigo = scanner.nextInt();
        scanner.nextLine();
        mostrarDatosReserva(codigo);
    }

    /**
     * Muestra los detalles de una reserva.
     */
    static void mostrarDatosReserva(int codigo) {
        // TODO: Buscar la reserva por su código.
        // Si se encuentra, mostrar todos sus detalles de forma clara.
        // (Tipo, Coste, Servicios).
        // Si no se encuentra, mostrar un mensaje de error.
         if (reservas.containsKey(codigo)) {
            ArrayList<String> detalles = reservas.get(codigo);
            System.out.println("Datos de la reserva " + codigo + ":");
            System.out.println("Tipo de habitación: " + detalles.get(0));
            System.out.printf("Coste total: %.2f€
", Float.parseFloat(detalles.get(1)));
            if (detalles.size() > 2) {
                System.out.print("Servicios adicionales: ");
                for (int i = 2; i < detalles.size(); i++) {
                    System.out.print(detalles.get(i) + " ");
                }
                System.out.println();
            } else {
                System.out.println("Servicios adicionales: Ninguno");
            }
        } else {
            System.out.println("No se ha encontrado ninguna reserva con este código.");
        }
    }

    /**
     * Muestra todas las reservas de un tipo.
     */
    static void obtenerReservaPorTipo() {
        System.out.println("
===== CONSULTAR RESERVAS POR TIPO =====");
        // TODO: Implementar la lógica descrita en el enunciado.
        // 1. Llamar a seleccionarTipoHabitacion() para obtener el tipo.
        // 2. Crear un array de int con todos los códigos de reserva existentes (las keys de 'reservas').
        // 3. Llamar a listarReservasPorTipo() con el array de códigos y el tipo.
        String tipo = seleccionarTipoHabitacion();
        if (tipo != null) {
            if (reservas.isEmpty()) {
                System.out.println("No hay reservas de ningún tipo.");
                return;
            }
            // Convertir el Set de claves a un array de int
            int[] codigos = new int[reservas.size()];
            int i = 0;
            for (Integer key : reservas.keySet()) {
                codigos[i++] = key;
            }
            System.out.println("
Reservas del tipo "" + tipo + "":");
            listarReservasPorTipo(codigos, tipo);
        } else {
            System.out.println("Tipo de habitación no válido.");
        }
    }

    /**
     * Función recursiva que muestra reservas de un tipo especificado por el
     * usuario.
     */
    static void listarReservasPorTipo(int[] codigos, String tipo) {
        // TODO: Implementar la función recursiva.
        // 1. Condición base: si el array de códigos está vacío, terminar.
        // 2. Comprobar si la reserva del primer código en el array es del 'tipo' buscado.
        // 3. Si lo es, llamar a mostrarDatosReserva() con ese código.
        // 4. Crear un nuevo array 'newCodigos' con el resto de los códigos.
        // 5. Usar System.arraycopy() para copiar los elementos.
        // 6. Llamar recursivamente a listarReservasPorTipo() con 'newCodigos' y 'tipo'.
        if (codigos.length == 0) {
            return; // Condición base
        }

        int primerCodigo = codigos[0];
        ArrayList<String> detalles = reservas.get(primerCodigo);

        if (detalles != null && detalles.get(0).equals(tipo)) {
            mostrarDatosReserva(primerCodigo);
        }
        
        if (codigos.length > 1) {
            int[] newCodigos = new int[codigos.length - 1];
            System.arraycopy(codigos, 1, newCodigos, 0, newCodigos.length);
            listarReservasPorTipo(newCodigos, tipo);
        }
    }
}
