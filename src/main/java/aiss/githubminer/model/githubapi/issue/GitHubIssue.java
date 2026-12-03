package aiss.githubminer.model.githubapi.issue;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;

import aiss.githubminer.model.githubapi.user.GitHubUser; // Importar GitHubUser desde su paquete

import java.util.List;


@JsonIgnoreProperties(ignoreUnknown = true) // Ignorar campos que no mapeemos
public class GitHubIssue {

    // --- Campos que SÍ necesitamos para el Modelo Común ---

    @JsonProperty("id") // Mapea el ID numérico interno del issue de GitHub
    private Integer id; // Tipo Integer según JSON de GitHub

    @JsonProperty("number") // AÑADIDO: Mapea el número visible del issue de GitHub
    private Integer number; // Necesario para construir la URL de comentarios


    @JsonProperty("title") // Mapea el título del issue
    private String title;

    @JsonProperty("body") // Mapea la descripción del issue (llamada 'body' en JSON de GitHub)
    private String body;

    @JsonProperty("state") // Mapea el estado del issue (open, closed)
    private String state;

    @JsonProperty("created_at") // Mapea la fecha de creación
    private String createdAt; // Considera LocalDateTime para fechas

    @JsonProperty("updated_at") // Mapea la fecha de actualización
    private String updatedAt; // Considera LocalDateTime para fechas

    @JsonProperty("closed_at") // Mapea la fecha de cierre (puede ser null)
    private String closedAt; // Considera LocalDateTime para fechas

    @JsonProperty("labels") // Mapea la lista de etiquetas
    private List<GitHubLabel> labels = null; // Usar el POJO GitHubLabel

    @JsonProperty("user") // Mapea el objeto 'user' (Autor del issue)
    private GitHubUser user; // Usar nuestro POJO GitHubUser

    @JsonProperty("assignee") // Mapea el objeto 'assignee' (puede ser null)
    private GitHubUser assignee; // Usar nuestro POJO GitHubUser

    @JsonProperty("reactions") // Mapea el objeto 'reactions'
    private GitHubReactions reactions; // Usar el POJO GitHubReactions


    // Constructor vacío (necesario para Jackson)
    public GitHubIssue() {
    }

    // Constructor con argumentos (actualizado para incluir 'number')
    public GitHubIssue(Integer id, Integer number, String title, String body, String state, String createdAt, String updatedAt, String closedAt, List<GitHubLabel> labels, GitHubUser user, GitHubUser assignee, GitHubReactions reactions) {
        this.id = id;
        this.number = number; // AÑADIDO
        this.title = title;
        this.body = body;
        this.state = state;
        this.createdAt = createdAt;
        this.updatedAt = updatedAt;
        this.closedAt = closedAt;
        this.labels = labels;
        this.user = user;
        this.assignee = assignee;
        this.reactions = reactions;
    }


    // --- Getters y Setters (actualizados para incluir 'number') ---
    public Integer getId() { return id; }
    public void setId(Integer id) { this.id = id; }

    // AÑADIDO: Getter y Setter para 'number'
    public Integer getNumber() { return number; }
    public void setNumber(Integer number) { this.number = number; }

    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }

    public String getBody() { return body; }
    public void setBody(String body) { this.body = body; }

    public String getState() { return state; }
    public void setState(String state) { this.state = state; }

    public String getCreatedAt() { return createdAt; }
    public void setCreatedAt(String createdAt) { this.createdAt = createdAt; }

    public String getUpdatedAt() { return updatedAt; }
    public void setUpdatedAt(String updatedAt) { this.updatedAt = updatedAt; }

    public String getClosedAt() { return closedAt; }
    public void setClosedAt(String closedAt) { this.closedAt = closedAt; }

    public List<GitHubLabel> getLabels() { return labels; }
    public void setLabels(List<GitHubLabel> labels) { this.labels = labels; }

    public GitHubUser getUser() { return user; }
    public void setUser(GitHubUser user) { this.user = user; }

    public GitHubUser getAssignee() { return assignee; }
    public void setAssignee(GitHubUser assignee) { this.assignee = assignee; }

    public GitHubReactions getReactions() { return reactions; }
    public void setReactions(GitHubReactions reactions) { this.reactions = reactions; }


    // Basic toString (actualizado para incluir 'number')
    @Override
    public String toString() {
        return "GitHubIssue{" +
                "id=" + id +
                ", number=" + number + // AÑADIDO
                ", title='" + title + '\'' +
                ", state='" + state + '\'' +
                ", createdAt='" + createdAt + '\'' +
                ", user=" + user + // Llama al toString de GitHubUser
                ", assignee=" + assignee + // Llama al toString de GitHubUser
                ", labelsSize=" + (labels != null ? labels.size() : 0) +
                ", reactions=" + reactions + // Llama al toString de GitHubReactions
                '}';
    }
}
