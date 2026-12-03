package aiss.githubminer.service;

import aiss.githubminer.model.githubapi.repo.GitHubRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpMethod;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

@Service
public class GitHubRepoApiService {

    @Autowired
    private RestTemplate restTemplate;


    @Value("${github.token:}")
    private String githubToken;

    private final String GITHUB_API_BASE_URL = "https://api.github.com";

    public GitHubRepo getRepository(String owner, String repo) {
        String url = GITHUB_API_BASE_URL + "/repos/" + owner + "/" + repo;


        HttpHeaders headers = new HttpHeaders();

        if (!githubToken.isEmpty()) {
            headers.set("Authorization", "Bearer " + githubToken);
        }


        HttpEntity<Void> requestEntity = new HttpEntity<>(headers);

        try {

            ResponseEntity<GitHubRepo> response = restTemplate.exchange(url, HttpMethod.GET, requestEntity, GitHubRepo.class);
            return response.getBody();
        } catch (Exception e) {
            System.err.println("Excepción al obtener repositorio " + owner + "/" + repo + " de GitHub: " + e.getMessage());
            return null;
        }
    }
}
