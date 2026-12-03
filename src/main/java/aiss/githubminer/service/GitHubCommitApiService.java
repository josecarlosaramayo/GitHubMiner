package aiss.githubminer.service;

import aiss.githubminer.model.githubapi.commit.GitHubCommitDetails;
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
public class GitHubCommitApiService {

    @Autowired
    private RestTemplate restTemplate;


    @Value("${github.token:}")
    private String githubToken;

    private final String GITHUB_API_BASE_URL = "https://api.github.com";

    public List<GitHubCommitDetails> getCommits(String owner, String repo, Integer maxCommits) {
        String url = GITHUB_API_BASE_URL + "/repos/" + owner + "/" + repo + "/commits?per_page=" + maxCommits;


        HttpHeaders headers = new HttpHeaders();
        if (!githubToken.isEmpty()) {
            headers.set("Authorization", "Bearer " + githubToken);
        }


        HttpEntity<Void> requestEntity = new HttpEntity<>(headers);

        try {

            ResponseEntity<GitHubCommitDetails[]> response = restTemplate.exchange(url, HttpMethod.GET, requestEntity, GitHubCommitDetails[].class);

            if (response.getBody() == null) return new ArrayList<>();
            return Arrays.asList(response.getBody());

        } catch (Exception e) {
            System.err.println("Excepción al obtener commits de " + owner + "/" + repo + " de GitHub: " + e.getMessage());
            return new ArrayList<>();
        }
    }
}
