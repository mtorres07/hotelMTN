package es.studium.hotelmtn;

public class TestHotelMTN {

    public static void main(String[] args) {
        System.out.println("=== PRUEBAS DE PERSISTENCIA HOTEL MTN ===");

        //Aqui creo los tres clienets
        int id1 = ClientePersistenciaMTN.crearCliente("Melchor", "Torres Navarro", "melchor@example.com", "12345678A", "pass1234");
        int id2 = ClientePersistenciaMTN.crearCliente("Ana", "García López", "ana.garcia@example.com", "87654321B", "anaPass99");
        int id3 = ClientePersistenciaMTN.crearCliente("Carlos", "Ruiz Gomez", "carlos.ruiz@example.com", "45678912C", "carlosPass");

        System.out.println("Clientes creados con IDs: " + id1 + ", " + id2 + ", " + id3);

        //leo los datos del clinete 1
        System.out.println("\n--- Lectura de Cliente 1 (Melchor Torres Navarro) ---");
        System.out.println("Nombre: " + ClientePersistenciaMTN.leerCliente(id1, "nombre"));
        System.out.println("Apellidos: " + ClientePersistenciaMTN.leerCliente(id1, "apellidos"));
        System.out.println("Email: " + ClientePersistenciaMTN.leerCliente(id1, "email"));

        // modifico el gmail del cliente 1
        System.out.println("\n--- Modificación de Email del Cliente 1 ---");
        boolean okActualizar = ClientePersistenciaMTN.actualizarCliente(id1, "email", "melchor.torres@studium.es");
        if (okActualizar) {
            System.out.println("Nuevo email verificado: " + ClientePersistenciaMTN.leerCliente(id1, "email"));
        }

        // elimino cliente 3
        System.out.println("\n--- Borrado de Cliente 3 ---");
        boolean okEliminar = ClientePersistenciaMTN.eliminarCliente(id3);
        if (okEliminar) {
            System.out.println("Cliente " + id3 + " borrado de la BD con éxito.");
        }

        System.out.println("\n=== FIN DE PRUEBAS ===");
    }
}