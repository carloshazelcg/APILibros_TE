package mx.unam.aragon.ico.fe.apilibros.Controladores;

import mx.unam.aragon.ico.fe.apilibros.Modelos.Libros;
import mx.unam.aragon.ico.fe.apilibros.Servicios.Interfaces.LibrosService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/libros")
public class LibrosRestController
{

    @Autowired
    private LibrosService librosService;

    @GetMapping("/")
    public ResponseEntity<List<Libros>> getTodos()
    {
        List<Libros> listaLibros = librosService.obtenerTodos();
        return ResponseEntity.ok(listaLibros);
    }

    @GetMapping("/{ID}")
    public ResponseEntity<Libros> getByID(@PathVariable int ID)
    {
        Libros libro = librosService.obtenerPorId(ID);

        if (libro == null)
        {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(libro);
    }

    @PostMapping("/")
    public ResponseEntity<Libros> crearLibros(@RequestBody Libros libros)
    {
        Libros nuevoLibro = librosService.NuevoRegistro(libros);
        return ResponseEntity.status(201).body(nuevoLibro);
    }

    @PutMapping("/{ID}")
    public ResponseEntity<Libros> reemplazarLibro(@PathVariable int ID, @RequestBody Libros libros)
    {
        Libros actualizado = librosService.ActualizarCompleto(ID, libros);

        if (actualizado == null)
        {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(actualizado);
    }

    @PatchMapping("/{ID}")
    public ResponseEntity<Libros> actualizarLibro(@PathVariable int ID, @RequestBody Libros nuevosDatos)
    {
        Libros libroActualizado = librosService.ActualizarParcial(ID, nuevosDatos);

        if (libroActualizado == null)
        {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(libroActualizado);
    }

    @DeleteMapping("/{ID}")
    public ResponseEntity<Libros> eliminarLibro(@PathVariable int ID)
    {
        Libros eliminado = librosService.Eliminar(ID);

        if(eliminado == null)
        {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.noContent().build();
    }
}