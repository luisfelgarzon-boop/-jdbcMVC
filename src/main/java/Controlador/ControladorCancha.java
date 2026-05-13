/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Controlador;
import java.util.List;
import Modelo.Cancha;
import Modelo.CanchaDAO;
import Vista.VistaCancha;
/**
 *
 * @author felip
 */
public class ControladorCancha {

    private VistaCancha vista;
    private CanchaDAO modeloDAO;

    public ControladorCancha(VistaCancha vista, CanchaDAO modeloDAO) {
        this.vista = vista;
        this.modeloDAO = modeloDAO;
    }

    public void ejecutar() {
        int opcion = 0;
        do {
            opcion = vista.mostrarMenu();
            switch (opcion) {
                case 1 -> registrar();
                case 2 -> listar();
                case 3 -> modificar();
                case 4 -> eliminar();
                case 5 -> vista.mostrarMensaje("Saliendo del sistema.");
                default -> vista.mostrarMensaje("Opcion invalida.");
            }
        } while (opcion != 5);
    }

    private void registrar() {
        String nombre = vista.pedirNombre();
        String deporte = vista.pedirDeporte();
        int capacidad = vista.pedirCapacidad();
        Cancha cancha = new Cancha(nombre, deporte, capacidad);
        if (modeloDAO.guardarCancha(cancha)) {
            vista.mostrarMensaje("Cancha registrada exitosamente.");
        } else {
            vista.mostrarMensaje("Error al registrar la cancha.");
        }
    }

    private void listar() {
        List<Cancha> lista = modeloDAO.listarCanchas();
        if (lista.isEmpty()) {
            vista.mostrarMensaje("No hay canchas registradas.");
        } else {
            System.out.println("\n--- LISTADO DE CANCHAS ---");
            for (Cancha c : lista) {
                System.out.println("ID: " + c.getId()
                    + " | Nombre: " + c.getNombre()
                    + " | Deporte: " + c.getDeporte()
                    + " | Capacidad: " + c.getCapacidad());
            }
        }
    }

    private void modificar() {
        listar();
        int id = vista.pedirId();
        String nombre = vista.pedirNombre();
        String deporte = vista.pedirDeporte();
        int capacidad = vista.pedirCapacidad();
        Cancha cancha = new Cancha(id, nombre, deporte, capacidad);
        if (modeloDAO.modificarCancha(cancha)) {
            vista.mostrarMensaje("Cancha modificada exitosamente.");
        } else {
            vista.mostrarMensaje("Error al modificar. Verifique el ID.");
        }
    }

    private void eliminar() {
        listar();
        int id = vista.pedirId();
        if (modeloDAO.eliminarCancha(id)) {
            vista.mostrarMensaje("Cancha eliminada exitosamente.");
        } else {
            vista.mostrarMensaje("Error al eliminar. Verifique el ID.");
        }
    }
}