
package tarea4.tarea4.models;

import jakarta.persistence.*;

@Entity
@Table(name = "registro")
public class Registro {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(name = "ruta_archivo",
            nullable = false, length = 300)
    private String rutaArchivo;

    @Column(name = "nombre_archivo",
            nullable = false, length = 300)
    private String nombreArchivo;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "avistamiento_id", nullable = false)
    private Avistamiento avistamiento;

    @Column(nullable = false,
            columnDefinition = "TINYINT(1) DEFAULT 0")
    private Boolean eliminado = false;

    // Constructor vacío
    public Registro() {
    }

    // Constructor parametrizado
    public Registro(
            String rutaArchivo,
            String nombreArchivo,
            Avistamiento avistamiento) {

        this.rutaArchivo = rutaArchivo;
        this.nombreArchivo = nombreArchivo;
        this.avistamiento = avistamiento;
        this.eliminado = false;
    }

    // Getters y setters

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getRutaArchivo() {
        return rutaArchivo;
    }

    public void setRutaArchivo(String rutaArchivo) {
        this.rutaArchivo = rutaArchivo;
    }

    public String getNombreArchivo() {
        return nombreArchivo;
    }

    public void setNombreArchivo(String nombreArchivo) {
        this.nombreArchivo = nombreArchivo;
    }

    public Avistamiento getAvistamiento() {
        return avistamiento;
    }

    public void setAvistamiento(Avistamiento avistamiento) {
        this.avistamiento = avistamiento;
    }

    public Boolean getEliminado() {
        return eliminado;
    }

    public void setEliminado(Boolean eliminado) {
        this.eliminado = eliminado;
    }
}
