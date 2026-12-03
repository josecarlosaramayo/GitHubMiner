
package aiss.githubminer.model.githubapi.commit;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties; // Añadido: Para ignorar propiedades JSON desconocidas
import com.fasterxml.jackson.annotation.JsonProperty;

@JsonIgnoreProperties(ignoreUnknown = true)
public class GitHubCommitNestedDetails {

    @JsonProperty("author")
    private GitHubCommitAuthorDetails author;

    @JsonProperty("message")
    private String message;

    /**
     * No args constructor for use in serialization
     * 
     */
    public GitHubCommitNestedDetails() {
    }

    public GitHubCommitNestedDetails(GitHubCommitAuthorDetails author, String message) {
        this.author = author;
        this.message = message;
    }

    public GitHubCommitAuthorDetails getAuthor() { return author;}
    public void setAuthor(GitHubCommitAuthorDetails author) {this.author = author;}

    public String getMessage() {
        return message;
    }
    public void setMessage(String message) {
        this.message = message;
    }

    @Override
    public String toString() {
        return "GitHubCommitNestedDetails{" +
                "author=" + author + // Llama al toString de GitHubCommitAuthorDetails
                ", message='" + message + '\'' +
                '}';
    }

}
