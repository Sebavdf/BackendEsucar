package cl.esucar.tutorbackend.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

@Entity
@Table(name = "hitos_tesis")
public class HitoTesisEntity {

    @Id
    @Column(name = "id", nullable = false, length = 64)
    @Size(max = 64, message = "El ID no puede superar los 64 caracteres")
    private String id;

    @NotBlank(message = "El titulo del hito es obligatorio")
    @Size(max = 200, message = "El titulo no puede superar los 200 caracteres")
    @Column(name = "titulo", nullable = false, length = 200)
    private String titulo;

    @NotBlank(message = "La descripcion del hito es obligatoria")
    @Size(max = 1000, message = "La descripcion no puede superar los 1000 caracteres")
    @Column(name = "descripcion", nullable = false, length = 1000)
    private String descripcion;

    @NotBlank(message = "La etapa del trabajo de titulo es obligatoria")
    @Size(max = 50, message = "La etapa no puede superar los 50 caracteres")
    @Column(name = "etapa", nullable = false, length = 50)
    private String etapa;

    @NotBlank(message = "El estado del hito es obligatorio")
    @Size(max = 30, message = "El estado no puede superar los 30 caracteres")
    @Column(name = "estado", nullable = false, length = 30)
    private String estado;

    @NotBlank(message = "La fecha limite es obligatoria (formato YYYY-MM-DD)")
    @Size(max = 20, message = "La fecha limite no puede superar los 20 caracteres")
    @Column(name = "fecha_limite", nullable = false, length = 20)
    private String fechaLimite;

    @Size(max = 500, message = "El enlace de Drive no puede superar los 500 caracteres")
    @Column(name = "enlace_drive", length = 500)
    private String enlaceDrive;

    @Size(max = 1000, message = "La observacion docente no puede superar los 1000 caracteres")
    @Column(name = "observacion_docente", length = 1000)
    private String observacionDocente;

    @Size(max = 500, message = "La ruta de evidencia fotografica no puede superar los 500 caracteres")
    @Column(name = "ruta_evidencia_foto", length = 500)
    private String rutaEvidenciaFoto;

    public HitoTesisEntity() {
    }

    public HitoTesisEntity(
            String id,
            String titulo,
            String descripcion,
            String etapa,
            String estado,
            String fechaLimite,
            String enlaceDrive,
            String observacionDocente,
            String rutaEvidenciaFoto) {
        this.id = id;
        this.titulo = titulo;
        this.descripcion = descripcion;
        this.etapa = etapa;
        this.estado = estado;
        this.fechaLimite = fechaLimite;
        this.enlaceDrive = enlaceDrive;
        this.observacionDocente = observacionDocente;
        this.rutaEvidenciaFoto = rutaEvidenciaFoto;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public String getEtapa() {
        return etapa;
    }

    public void setEtapa(String etapa) {
        this.etapa = etapa;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }

    public String getFechaLimite() {
        return fechaLimite;
    }

    public void setFechaLimite(String fechaLimite) {
        this.fechaLimite = fechaLimite;
    }

    public String getEnlaceDrive() {
        return enlaceDrive;
    }

    public void setEnlaceDrive(String enlaceDrive) {
        this.enlaceDrive = enlaceDrive;
    }

    public String getObservacionDocente() {
        return observacionDocente;
    }

    public void setObservacionDocente(String observacionDocente) {
        this.observacionDocente = observacionDocente;
    }

    public String getRutaEvidenciaFoto() {
        return rutaEvidenciaFoto;
    }

    public void setRutaEvidenciaFoto(String rutaEvidenciaFoto) {
        this.rutaEvidenciaFoto = rutaEvidenciaFoto;
    }
}
