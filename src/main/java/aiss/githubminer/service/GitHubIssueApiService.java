package aiss.githubminer.service;

import aiss.githubminer.model.githubapi.issue.GitHubIssue;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpMethod;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.util.ArrayList;
import java.util.List;
import java.util.Arrays;

@Service
public class GitHubIssueApiService {

    @Autowired
    private RestTemplate restTemplate;


    @Value("${github.token:}")
    private String githubToken;

    private final String GITHUB_API_BASE_URL = "https://api.github.com";

    public List<GitHubIssue> getIssues(String owner, String repo, Integer maxIssues) {
        String url = GITHUB_API_BASE_URL + "/repos/" + owner + "/" + repo + "/issues?state=all&per_page=" + maxIssues;


        HttpHeaders headers = new HttpHeaders();
        if (!githubToken.isEmpty()) {
            headers.set("Authorization", "Bearer " + githubToken);
        }


        HttpEntity<Void> requestEntity = new HttpEntity<>(headers);

        try {

            ResponseEntity<GitHubIssue[]> response = restTemplate.exchange(url, HttpMethod.GET, requestEntity, GitHubIssue[].class);

            if (response.getBody() == null) return new ArrayList<>();
            return Arrays.asList(response.getBody());

        } catch (Exception e) {
            System.err.println("Excepción al obtener issues de " + owner + "/" + repo + " de GitHub: " + e.getMessage());
            return new ArrayList<>();
        }
    }
}
