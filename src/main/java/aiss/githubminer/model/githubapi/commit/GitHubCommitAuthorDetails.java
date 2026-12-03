
package aiss.githubminer.model.githubapi.commit;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties; // Añadido: Para ignorar propiedades JSON desconocidas
import com.fasterxml.jackson.annotation.JsonProperty;

@JsonIgnoreProperties(ignoreUnknown = true)
public class GitHubCommitAuthorDetails {

    @JsonProperty("name")
    private String name;
    @JsonProperty("email")
    private String email;
    @JsonProperty("date")
    private String date;

    /**
     * No args constructor for use in serialization
     * 
     */
    public GitHubCommitAuthorDetails() {
    }

    public GitHubCommitAuthorDetails(String name, String email, String date) {
        this.name = name;
        this.email = email;
        this.date = date;
    }

    public String getName() {
        return name;
    }
    public void setName(String name) {
        this.name = name;
    }

    public String getEmail() {
        return email;
    }
    public void setEmail(String email) {
        this.email = email;
    }

    public String getDate() {
        return date;
    }
    public void setDate(String date) {
        this.date = date;
    }

    @Override
    public String toString() {
        return "GitHubCommitAuthorDetails{" +
                "name='" + name + '\'' +
                ", email='" + email + '\'' +
                ", date='" + date + '\'' +
                '}';
    }

}
