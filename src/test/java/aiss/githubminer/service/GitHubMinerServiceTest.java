package aiss.githubminer.service;

import aiss.githubminer.model.Project;
import aiss.githubminer.model.githubapi.repo.GitHubRepo;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
class GitHubMinerServiceTest {

    @Autowired
    private GitHubMinerService gitHubMinerService;

    @Test
    @DisplayName("Test getRawRepositoryData method for octocat/Hello-World")
    void getRawRepositoryDataTest() {
        GitHubRepo rawRepo = gitHubMinerService.getRawRepositoryData("octocat", "Hello-World");
        System.out.println(rawRepo);




    }

    @Test
    @DisplayName("Test mineRepository method for octocat/Hello-World with limits")
    void mineRepositoryTest() {




        Project minedProject = gitHubMinerService.mineRepository("octocat", "Hello-World", 5, 3, 2);


        System.out.println(minedProject);













    }


}
