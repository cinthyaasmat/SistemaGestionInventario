package controller;

import clases.Movimiento;
import dao.MySQLMovimientoDAO;
import interfaces.IMovimiento;
import java.util.List;

public class MovimientoController {

    private final IMovimiento movimientoDAO;

    public MovimientoController() {
        this.movimientoDAO = new MySQLMovimientoDAO();
    }

    public List<Movimiento> listarMovimientos() {
        return movimientoDAO.listar();
    }

}