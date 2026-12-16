package cl.esucar.tutorbackend.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

@Entity
@Table(name = "preguntas_faq")
public class PreguntaFaqEntity {

    @Id
    @Column(name = "id", nullable = false, length = 64)
    @Size(max = 64, message = "El ID no puede superar los 64 caracteres")
    private String id;

    @NotBlank(message = "La pregunta es obligatoria")
    @Size(max = 300, message = "La pregunta no puede superar los 300 caracteres")
    @Column(name = "pregunta", nullable = false, length = 300)
    private String pregunta;

    @NotBlank(message = "La respuesta es obligatoria")
    @Size(max = 1500, message = "La respuesta no puede superar los 1500 caracteres")
    @Column(name = "respuesta", nullable = false, length = 1500)
    private String respuesta;

    @NotBlank(message = "La categoria es obligatoria")
    @Size(max = 50, message = "La categoria no puede superar los 50 caracteres")
    @Column(name = "categoria", nullable = false, length = 50)
    private String categoria;

    public PreguntaFaqEntity() {
    }

    public PreguntaFaqEntity(String id, String pregunta, String respuesta, String categoria) {
        this.id = id;
        this.pregunta = pregunta;
        this.respuesta = respuesta;
        this.categoria = categoria;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getPregunta() {
        return pregunta;
    }

    public void setPregunta(String pregunta) {
        this.pregunta = pregunta;
    }

    public String getRespuesta() {
        return respuesta;
    }

    public void setRespuesta(String respuesta) {
        this.respuesta = respuesta;
    }

    public String getCategoria() {
        return categoria;
    }

    public void setCategoria(String categoria) {
        this.categoria = categoria;
    }
}
