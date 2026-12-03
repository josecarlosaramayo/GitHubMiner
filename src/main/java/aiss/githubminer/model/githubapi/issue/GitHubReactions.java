package aiss.githubminer.model.githubapi.issue;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;

@JsonIgnoreProperties(ignoreUnknown = true)
public class GitHubReactions {

    @JsonProperty("total_count")
    private Integer totalCount;

    public GitHubReactions() {
    }

    public GitHubReactions(Integer totalCount) {
        this.totalCount = totalCount;
    }

    public Integer getTotalCount() { return totalCount; }
    public void setTotalCount(Integer totalCount) { this.totalCount = totalCount; }

    @Override
    public String toString() {
        return "GitHubReactions{" +
                "totalCount=" + totalCount +
                '}';
    }
}
