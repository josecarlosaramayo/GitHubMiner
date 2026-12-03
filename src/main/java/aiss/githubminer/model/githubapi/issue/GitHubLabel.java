package aiss.githubminer.model.githubapi.issue;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;

@JsonIgnoreProperties(ignoreUnknown = true)
public class GitHubLabel {

    @JsonProperty("name")
    private String name;

    // Constructor vacío (necesario para Jackson)
    public GitHubLabel() {
    }

    public GitHubLabel(String name) {
        this.name = name;
    }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    @Override
    public String toString() {
        return "GitHubLabel{" +
                "name='" + name + '\'' +
                '}';
    }
}
