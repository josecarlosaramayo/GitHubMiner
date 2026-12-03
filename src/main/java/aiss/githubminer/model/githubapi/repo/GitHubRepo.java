package aiss.githubminer.model.githubapi.repo; // <-- Should be in this package

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;

import aiss.githubminer.model.githubapi.user.GitHubUser; // <-- Should import GitHubUser from the 'user' package


@JsonIgnoreProperties(ignoreUnknown = true) // Mantenemos esto para ignorar campos no mapeados
public class GitHubRepo {

    @JsonProperty("id")
    private Integer id; // Mapea el ID numérico del repositorio de GitHub

    @JsonProperty("name")
    private String name; // Mapea el nombre del repositorio

    @JsonProperty("html_url") // Mapea la URL web del repositorio
    private String htmlUrl;

    @JsonProperty("owner") // Mapea el objeto owner anidado
    // <-- The type of the owner field should be the GitHubUser from the 'user' package
    private GitHubUser owner; // Referencia a la clase POJO para el usuario (Owner)


    public Integer getId() { return id; }
    public void setId(Integer id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getHtmlUrl() { return htmlUrl; }
    public void setHtmlUrl(String htmlUrl) { this.htmlUrl = htmlUrl; }

    public GitHubUser getOwner() { return owner; }
    public void setOwner(GitHubUser owner) { this.owner = owner; }

    // Constructor vacío (necesario para Jackson)
    public GitHubRepo() {
    }

    // Optional: Constructor with arguments
    public GitHubRepo(Integer id, String name, String htmlUrl, GitHubUser owner) {
        this.id = id;
        this.name = name;
        this.htmlUrl = htmlUrl;
        this.owner = owner;
    }

    // Optional: toString method
    @Override
    public String toString() {
        return "GitHubRepo{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", htmlUrl='" + htmlUrl + '\'' +
                ", owner=" + owner + // Calls toString of GitHubUser
                '}';
    }
}
