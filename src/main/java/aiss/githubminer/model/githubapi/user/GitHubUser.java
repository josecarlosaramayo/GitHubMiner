
package aiss.githubminer.model.githubapi.user;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;

@JsonIgnoreProperties(ignoreUnknown = true)
public class GitHubUser {

    @JsonProperty("id") // Mapea el ID numérico del usuario de GitHub
    private Integer id; // Tipo Integer según JSON de GitHub

    @JsonProperty("login") // Mapea el 'login' de GitHub (que es el username)
    private String login;

    @JsonProperty("name") // Mapea el nombre completo del usuario (puede ser nulo en algunas respuestas)
    private String name; // Mantenido: Este campo sí estaba en el JSON de commits (a diferencia del owner del repo)

    @JsonProperty("avatar_url") // Mapea la URL del avatar
    private String avatarUrl;

    @JsonProperty("html_url") // Mapea la URL web del perfil
    private String htmlUrl;

    /**
     * No args constructor for use in serialization
     * 
     */
    public GitHubUser() {
    }

    public GitHubUser(Integer id, String login, String name, String avatarUrl, String htmlUrl) {
        this.id = id;
        this.login = login;
        this.name = name;
        this.avatarUrl = avatarUrl;
        this.htmlUrl = htmlUrl;
    }

    public Integer getId() { return id; }
    public void setId(Integer id) { this.id = id; }

    public String getLogin() { return login; }
    public void setLogin(String login) { this.login = login; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getAvatarUrl() { return avatarUrl; }
    public void setAvatarUrl(String avatarUrl) { this.avatarUrl = avatarUrl; }

    public String getHtmlUrl() { return htmlUrl; }
    public void setHtmlUrl(String htmlUrl) { this.htmlUrl = htmlUrl;
    }

    @Override
    public String toString() {
        return "GitHubUser{" +
                "id=" + id +
                ", login='" + login + '\'' +
                ", name='" + name + '\'' +
                ", avatarUrl='" + avatarUrl + '\'' +
                ", htmlUrl='" + htmlUrl + '\'' +
                '}';
    }

}
