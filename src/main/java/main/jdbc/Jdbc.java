/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package main.jdbc;
import Controlador.ControladorCancha;
import Modelo.CanchaDAO;
import Vista.VistaCancha;
/**
 *
 * @author felip
 */
public class Jdbc {

    public static void main(String[] args) {
        VistaCancha vista = new VistaCancha();
        CanchaDAO dao = new CanchaDAO();
        ControladorCancha controlador = new ControladorCancha(vista, dao);
        controlador.ejecutar();
    }
}