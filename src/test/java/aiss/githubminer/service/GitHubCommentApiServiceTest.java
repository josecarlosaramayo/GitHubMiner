package aiss.githubminer.service;

import aiss.githubminer.model.githubapi.comment.GitHubComment;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.List;

@SpringBootTest
class GitHubCommentApiServiceTest {

    @Autowired
    private GitHubCommentApiService commentApiService;

    @Test
    @DisplayName("Test getComments method for octocat/Hello-World issue #1 with maxComments=2")
    void getCommentsTest() {



        List<GitHubComment> comments = commentApiService.getComments("octocat", "Hello-World", 1, 2);


        System.out.println(comments);





    }


}
