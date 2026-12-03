package aiss.githubminer.service;

import aiss.githubminer.model.Project;
import aiss.githubminer.model.Commit;
import aiss.githubminer.model.Issue;
import aiss.githubminer.model.Comment;
import aiss.githubminer.model.User;

import aiss.githubminer.model.githubapi.repo.GitHubRepo;
import aiss.githubminer.model.githubapi.commit.GitHubCommitDetails;
import aiss.githubminer.model.githubapi.issue.GitHubIssue;
import aiss.githubminer.model.githubapi.comment.GitHubComment;
import aiss.githubminer.model.githubapi.user.GitHubUser;

import aiss.githubminer.transformer.GitHubMinerTransformer;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.ResourceAccessException;
import org.springframework.web.client.RestTemplate;
import org.springframework.web.util.UriComponentsBuilder;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;

import org.springframework.web.client.HttpClientErrorException;

@Service
public class GitHubMinerService {

    @Autowired
    private GitHubRepoApiService repoApiService;
    @Autowired
    private GitHubCommitApiService commitApiService;
    @Autowired
    private GitHubIssueApiService issueApiService;
    @Autowired
    private GitHubCommentApiService commentApiService;

    @Autowired
    private RestTemplate restTemplate;

    private final String GITMINER_API_BASE_URL = "http://localhost:8080/gitminer";//lo cambie aqui





    public GitHubRepo getRawRepositoryData(String owner, String repo) {
        return repoApiService.getRepository(owner, repo);
    }

    public Project mineRepository(String owner, String repo, Integer maxCommits, Integer maxIssues, Integer maxComments) {

        GitHubRepo gitHubRepo = repoApiService.getRepository(owner, repo);

        if (gitHubRepo == null) {
            return null;
        }

        List<GitHubCommitDetails> gitHubCommits = commitApiService.getCommits(owner, repo, maxCommits);

        List<GitHubIssue> gitHubIssues = issueApiService.getIssues(owner, repo, maxIssues);

        Map<Integer, List<GitHubComment>> gitHubCommentsMap = new HashMap<>();
        Set<GitHubUser> allGitHubUsers = new HashSet<>();

        if (gitHubIssues != null) {
            for (GitHubIssue issue : gitHubIssues) {
                if (issue.getUser() != null) allGitHubUsers.add(issue.getUser());
                if (issue.getAssignee() != null) allGitHubUsers.add(issue.getAssignee());

                List<GitHubComment> comments = commentApiService.getComments(owner, repo, issue.getNumber(), maxComments);
                if (comments != null) {
                    gitHubCommentsMap.put(issue.getId(), comments);
                    for (GitHubComment comment : comments) {
                        if (comment.getUser() != null) allGitHubUsers.add(comment.getUser());
                    }
                } else {
                    gitHubCommentsMap.put(issue.getId(), new ArrayList<>());
                }
            }
        }

        if (gitHubCommits != null) {
            for (GitHubCommitDetails commit : gitHubCommits) {
                if (commit.getAuthor() != null) allGitHubUsers.add(commit.getAuthor());
            }
        }
        if (gitHubRepo.getOwner() != null) {
            allGitHubUsers.add(gitHubRepo.getOwner());
        }


        Project project = GitHubMinerTransformer.transformRepoToProject(gitHubRepo);
        List<Commit> commits = GitHubMinerTransformer.transformCommits(gitHubCommits);
        List<Issue> issues = GitHubMinerTransformer.transformIssues(gitHubIssues);
        List<Comment> comments = new ArrayList<>();
        List<User> users = new ArrayList<>();

        if (issues != null) {
            for (Issue issue : issues) {
                List<GitHubComment> gitHubCommentsForIssue = gitHubCommentsMap.get(issue.getId());
                if (gitHubCommentsForIssue != null) {
                    List<Comment> transformedComments = GitHubMinerTransformer.transformComments(gitHubCommentsForIssue);
                    issue.setComments(transformedComments);
                    comments.addAll(transformedComments);
                }
            }
        }

        for (GitHubUser gitHubUser : allGitHubUsers) {
            users.add(GitHubMinerTransformer.transformGitHubUserToUser(gitHubUser));
        }

        GitMinerPayload payload = new GitMinerPayload();
        payload.setProject(project);
        payload.setCommits(commits);
        payload.setIssues(issues);
        payload.setComments(comments);
        payload.setUsers(users);

        sendToGitMiner(payload);

        return project;
    }

    private void sendToGitMiner(GitMinerPayload payload) {
        String url = UriComponentsBuilder.fromHttpUrl(GITMINER_API_BASE_URL)
                .pathSegment("repositories")
                .toUriString();

        ObjectMapper mapper = new ObjectMapper();
        try {
            String jsonPayload = mapper.writeValueAsString(payload);
            System.out.println("JSON Payload enviado a GitMiner: " + jsonPayload);
        } catch (JsonProcessingException e) {
            System.err.println("Error al serializar el payload a JSON: " + e.getMessage());
        }


        try {
            ResponseEntity<Project> response = restTemplate.postForEntity(url, payload, Project.class);

            System.out.println("***************************************************");
            System.out.println("RESPUESTA DE GITMINER - Estatus: " + response.getStatusCode());
            System.out.println("RESPUESTA DE GITMINER - Cuerpo: " + response.getBody());
            System.out.println("***************************************************");


            if (response.getStatusCode().is2xxSuccessful()) {
                System.out.println("Datos del repositorio enviados a GitMiner exitosamente.");
            } else {
                System.err.println("Advertencia: GitMiner respondió con un estatus no exitoso pero sin excepción: " + response.getStatusCode());

            }

            } catch (Exception e) {
            System.err.println("ERROR: No se pudo conectar o enviar datos a GitMiner en " + GITMINER_API_BASE_URL + ". Asegúrate de que GitMiner esté corriendo. Excepción: " + e.getMessage());
        }


    }

    private static class GitMinerPayload {
        private Project project;
        private List<Commit> commits;
        private List<Issue> issues;
        private List<Comment> comments;
        private List<User> users;

        public Project getProject() { return project; }
        public void setProject(Project project) { this.project = project; }
        public List<Commit> getCommits() { return commits; }
        public void setCommits(List<Commit> commits) { this.commits = commits; }
        public List<Issue> getIssues() { return issues; }
        public void setIssues(List<Issue> issues) { this.issues = issues; }
        public List<Comment> getComments() { return comments; }
        public void setComments(List<Comment> comments) { this.comments = comments; }
        public List<User> getUsers() { return users; }
        public void setUsers(List<User> users) { this.users = users; }
    }
}
