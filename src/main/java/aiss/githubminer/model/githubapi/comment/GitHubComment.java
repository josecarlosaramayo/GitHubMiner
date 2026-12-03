package aiss.githubminer.model.githubapi.comment;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;

import aiss.githubminer.model.githubapi.user.GitHubUser;

@JsonIgnoreProperties(ignoreUnknown = true)
public class GitHubComment {

    @JsonProperty("id")
    private Long id;

    @JsonProperty("body")
    private String body;

    @JsonProperty("user")
    private GitHubUser user;

    @JsonProperty("created_at")
    private String createdAt;

    @JsonProperty("updated_at")
    private String updatedAt;

    public GitHubComment() {
    }

    public GitHubComment(Long id, String body, GitHubUser user, String createdAt, String updatedAt) {
        this.id = id;
        this.body = body;
        this.user = user;
        this.createdAt = createdAt;
        this.updatedAt = updatedAt;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getBody() { return body; }
    public void setBody(String body) { this.body = body; }

    public GitHubUser getUser() { return user; }
    public void setUser(GitHubUser user) { this.user = user; }

    public String getCreatedAt() { return createdAt; }
    public void setCreatedAt(String createdAt) { this.createdAt = createdAt; }

    public String getUpdatedAt() { return updatedAt; }
    public void setUpdatedAt(String updatedAt) { this.updatedAt = updatedAt; }

    public String toString() {
        return "GitHubComment{" +
                "id=" + id +
                ", body='" + body + '\'' +
                ", user=" + user + // Calls toString of GitHubUser
                ", createdAt='" + createdAt + '\'' +
                ", updatedAt='" + updatedAt + '\'' +
                '}';
    }

}
