package mx.unam.aragon.ico.fe.apilibros.Servicios;

import mx.unam.aragon.ico.fe.apilibros.Modelos.Libros;
import mx.unam.aragon.ico.fe.apilibros.Repositorios.LibrosRepository;
import mx.unam.aragon.ico.fe.apilibros.Servicios.Interfaces.LibrosService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class LibrosServiceImpl implements LibrosService
{
    @Autowired
    private LibrosRepository librosRepository;

    @Override
    public List<Libros> obtenerTodos() {
        return librosRepository.findAll();
    }

    @Override
    public Libros obtenerPorId(Integer ID) {
        return librosRepository.findById(ID).orElse(null);
    }

    @Override
    public Libros NuevoRegistro(Libros libros) {
        return librosRepository.save(libros);
    }

    @Override
    public Libros Eliminar(Integer ID) {
        Libros libros = obtenerPorId(ID);
        if(libros != null)
        {
            librosRepository.deleteById(ID);
            return libros;
        }
        return null;
    }

    @Override
    public Libros ActualizarCompleto(Integer ID, Libros libros) {
        if (!librosRepository.existsById(ID))
        {
            return null;
        }
        libros.setID(ID);
        return librosRepository.save(libros);
    }

    @Override
    public Libros ActualizarParcial(Integer ID, Libros datosNuevos) {
        Libros libroExistente = obtenerPorId(ID);

        if(libroExistente == null)
        {
            return null;
        }

        if(datosNuevos.getTitulo() != null)
        {
            libroExistente.setTitulo(datosNuevos.getTitulo());
        }
        if(datosNuevos.getAutor() != null)
        {
            libroExistente.setAutor(datosNuevos.getAutor());
        }
        if(datosNuevos.getCorreo() != null)
        {
            libroExistente.setCorreo(datosNuevos.getCorreo());
        }
        if(datosNuevos.getEditorial() != null)
        {
            libroExistente.setEditorial(datosNuevos.getEditorial());
        }
        if(datosNuevos.getGenero() != null)
        {
            libroExistente.setGenero(datosNuevos.getGenero());
        }
        if(datosNuevos.getPrecio() != null && datosNuevos.getPrecio() > 0)
        {
            libroExistente.setPrecio(datosNuevos.getPrecio());
        }

        return librosRepository.save(libroExistente);
    }
}
