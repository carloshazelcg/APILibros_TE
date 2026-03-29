package mx.unam.aragon.ico.fe.apilibros.Modelos;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;

@Entity
public class Libros
{
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer ID;

    @NotBlank(message = "No puedes dejar campos vacíos.")
    @Size(min = 2, max = 150, message = "El título debe tener entre 2 y 150 caracteres")
    @Column(nullable = false, length = 150)
    private String titulo;

    @NotBlank(message = "No puedes dejar campos vacíos.")
    @Column(nullable = false, length = 100)
    private String autor;

    @Size(max = 100)
    private String editorial;

    @Email(message = "El formato del correo no es válido.")
    @Column(length = 100)
    private String correo;

    @NotNull(message = "No puedes dejar campos vacíos.")
    @Column(nullable = false)
    private Double precio;

    @NotBlank(message = "No puedes dejar campos vacíos.")
    @Column(length = 50)
    private String genero;

    public Libros() {
    }

    public Libros(Integer ID, String titulo, String autor, String editorial, String correo, Double precio, String genero) {
        this.ID = ID;
        this.titulo = titulo;
        this.autor = autor;
        this.editorial = editorial;
        this.correo = correo;
        this.precio = precio;
        this.genero = genero;
    }

    public Integer getID() {
        return ID;
    }

    public void setID(Integer ID) {
        this.ID = ID;
    }

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public String getAutor() {
        return autor;
    }

    public void setAutor(String autor) {
        this.autor = autor;
    }

    public String getEditorial() {
        return editorial;
    }

    public void setEditorial(String editorial) {
        this.editorial = editorial;
    }

    public String getCorreo() {
        return correo;
    }

    public void setCorreo(String correo) {
        this.correo = correo;
    }

    public Double getPrecio() {
        return precio;
    }

    public void setPrecio(Double precio) {
        this.precio = precio;
    }

    public String getGenero() {
        return genero;
    }

    public void setGenero(String genero) {
        this.genero = genero;
    }

    @Override
    public String toString() {
        return "Libros{" +
                "ID=" + ID +
                ", titulo='" + titulo + '\'' +
                ", autor='" + autor + '\'' +
                ", editorial='" + editorial + '\'' +
                ", correo='" + correo + '\'' +
                ", precio=" + precio +
                ", genero='" + genero + '\'' +
                '}';
    }
}
