package mx.unam.aragon.ico.fe.apilibros.Servicios.Interfaces;

import mx.unam.aragon.ico.fe.apilibros.Modelos.Libros;

import java.util.List;

public interface LibrosService
{
    public List<Libros> obtenerTodos();
    public Libros obtenerPorId(Integer ID);
    public Libros NuevoRegistro(Libros libros);
    public Libros Eliminar(Integer ID);
    public Libros ActualizarCompleto(Integer ID, Libros libros);
    public Libros ActualizarParcial(Integer ID, Libros libros);
}
