package aiss.githubminer.service;

import aiss.githubminer.model.githubapi.comment.GitHubComment;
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
public class GitHubCommentApiService {

    @Autowired
    private RestTemplate restTemplate;


    @Value("${github.token:}")
    private String githubToken;

    private final String GITHUB_API_BASE_URL = "https://api.github.com";

    public List<GitHubComment> getComments(String owner, String repo, Integer issueNumber, Integer maxComments) {
        String url = GITHUB_API_BASE_URL + "/repos/" + owner + "/" + repo + "/issues/" + issueNumber + "/comments?per_page=" + maxComments;


        HttpHeaders headers = new HttpHeaders();
        if (!githubToken.isEmpty()) {
            headers.set("Authorization", "Bearer " + githubToken);
        }


        HttpEntity<Void> requestEntity = new HttpEntity<>(headers);

        try {

            ResponseEntity<GitHubComment[]> response = restTemplate.exchange(url, HttpMethod.GET, requestEntity, GitHubComment[].class);

            if (response.getBody() == null) return new ArrayList<>();
            return Arrays.asList(response.getBody());

        } catch (Exception e) {
            System.err.println("Excepción al obtener comentarios del issue #" + issueNumber + " de " + owner + "/" + repo + " de GitHub: " + e.getMessage());
            return new ArrayList<>();
        }
    }
}
