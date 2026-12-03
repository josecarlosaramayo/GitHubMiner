package aiss.githubminer.service;

import aiss.githubminer.model.githubapi.commit.GitHubCommitDetails;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.List;

@SpringBootTest
class GitHubCommitApiServiceTest {

    @Autowired
    private GitHubCommitApiService commitApiService;

    @Test
    @DisplayName("Test getCommits method for octocat/Hello-World with maxCommits=5")
    void getCommitsTest() {

        List<GitHubCommitDetails> commits = commitApiService.getCommits("octocat", "Hello-World", 5);


        System.out.println(commits);





    }


}
