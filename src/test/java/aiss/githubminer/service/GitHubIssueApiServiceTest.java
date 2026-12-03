package aiss.githubminer.service;

import aiss.githubminer.model.githubapi.issue.GitHubIssue;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.List;

@SpringBootTest
class GitHubIssueApiServiceTest {

    @Autowired
    private GitHubIssueApiService issueApiService;

    @Test
    @DisplayName("Test getIssues method for octocat/Hello-World with maxIssues=3")
    void getIssuesTest() {

        List<GitHubIssue> issues = issueApiService.getIssues("octocat", "Hello-World", 3);


        System.out.println(issues);





    }


}
