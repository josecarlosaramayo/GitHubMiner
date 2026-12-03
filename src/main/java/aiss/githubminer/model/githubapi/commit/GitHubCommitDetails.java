
package aiss.githubminer.model.githubapi.commit;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties; // Añadido: Para ignorar propiedades JSON desconocidas
import com.fasterxml.jackson.annotation.JsonProperty;
import aiss.githubminer.model.githubapi.user.GitHubUser;

@JsonIgnoreProperties(ignoreUnknown = true)
public class GitHubCommitDetails {

    @JsonProperty("sha")
    private String sha;

    @JsonProperty("commit")
    private GitHubCommitNestedDetails commit;

    @JsonProperty("html_url")
    private String htmlUrl;

    @JsonProperty("author")
    private GitHubUser author;


    /**
     * No args constructor for use in serialization
     * 
     */
    public GitHubCommitDetails() {
    }

    public GitHubCommitDetails(String sha, GitHubCommitNestedDetails commit, String htmlUrl, GitHubUser author) {
        this.sha = sha;
        this.commit = commit;
        this.htmlUrl = htmlUrl;
        this.author = author;
    }

    public String getSha() {
        return sha;
    }
    public void setSha(String sha) {
        this.sha = sha;
    }

    public GitHubCommitNestedDetails getCommit() {
        return commit;
    }
    public void setCommit(GitHubCommitNestedDetails commit) { this.commit = commit; }

    public String getHtmlUrl() {
        return htmlUrl;
    }
    public void setHtmlUrl(String htmlUrl) {
        this.htmlUrl = htmlUrl;
    }

    public GitHubUser getAuthor() { return author; }
    public void setAuthor(GitHubUser author) {
        this.author = author;
    }

    public String toString() {
        return "GitHubCommitDetails{" +
                "sha='" + sha + '\'' +
                ", commit=" + commit + // Llama al toString de GitHubCommitNestedDetails
                ", htmlUrl='" + htmlUrl + '\'' +
                ", author=" + author + // Llama al toString de GitHubUser
                '}';
    }

}
