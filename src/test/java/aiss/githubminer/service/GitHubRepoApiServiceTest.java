package aiss.githubminer.service;

import aiss.githubminer.model.githubapi.repo.GitHubRepo;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
class GitHubRepoApiServiceTest {

    @Autowired
    private GitHubRepoApiService repoApiService;

    @Test
    @DisplayName("Test getRepository method for octocat/Hello-World")
    void getRepositoryTest() {

        GitHubRepo repo = repoApiService.getRepository("octocat", "Hello-World");


        System.out.println(repo);





    }


}
