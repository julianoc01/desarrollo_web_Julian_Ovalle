
package tarea4.tarea4.models;

import jakarta.persistence.*;
import java.util.List;

@Entity
@Table(name = "ave")
public class Ave {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(nullable = false, length = 80)
    private String nombre;

    @OneToMany(mappedBy = "ave")
    private List<Avistamiento> avistamientos;

    // Constructor vacío
    public Ave() {
    }

    // Constructor parametrizado
    public Ave(String nombre) {
        this.nombre = nombre;
    }

    // Getters y setters

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public List<Avistamiento> getAvistamientos() {
        return avistamientos;
    }

    public void setAvistamientos(List<Avistamiento> avistamientos) {
        this.avistamientos = avistamientos;
    }
}
