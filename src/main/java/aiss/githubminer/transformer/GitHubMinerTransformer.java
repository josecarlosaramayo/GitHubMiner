package aiss.githubminer.transformer;

import aiss.githubminer.model.Commit;
import aiss.githubminer.model.Issue;
import aiss.githubminer.model.Comment;
import aiss.githubminer.model.Project;
import aiss.githubminer.model.User;

import aiss.githubminer.model.githubapi.commit.GitHubCommitDetails;
import aiss.githubminer.model.githubapi.issue.GitHubIssue;
import aiss.githubminer.model.githubapi.comment.GitHubComment;
import aiss.githubminer.model.githubapi.repo.GitHubRepo;
import aiss.githubminer.model.githubapi.user.GitHubUser;
import aiss.githubminer.model.githubapi.issue.GitHubLabel;
import aiss.githubminer.model.githubapi.issue.GitHubReactions;


import java.util.ArrayList;
import java.util.List;


public class GitHubMinerTransformer {

    public static Project transformRepoToProject(GitHubRepo gitHubRepo) {
        if (gitHubRepo == null) {
            return null;
        }

        Project project = new Project();

        project.setId(String.valueOf(gitHubRepo.getId()));
        project.setName(gitHubRepo.getName());
        project.setWebUrl(gitHubRepo.getHtmlUrl());

        return project;
    }


    public static User transformGitHubUserToUser(GitHubUser gitHubUser) {
        if (gitHubUser == null) {
            return null;
        }

        User user = new User();

        user.setId(String.valueOf(gitHubUser.getId()));
        user.setUsername(gitHubUser.getLogin());
        user.setName(gitHubUser.getName());
        user.setAvatarUrl(gitHubUser.getAvatarUrl());
        user.setWebUrl(gitHubUser.getHtmlUrl());

        return user;
    }



    public static List<Commit> transformCommits(List<GitHubCommitDetails> gitHubCommits) {
        if (gitHubCommits == null) {
            return new ArrayList<>();
        }

        List<Commit> commits = new ArrayList<>();
        for (GitHubCommitDetails gitHubCommit : gitHubCommits) {
            Commit commit = new Commit();

            commit.setId(gitHubCommit.getSha());

            if (gitHubCommit.getCommit() != null && gitHubCommit.getCommit().getMessage() != null) {
                String fullMessage = gitHubCommit.getCommit().getMessage();
                String[] lines = fullMessage.split("\n", 2);
                commit.setTitle(lines[0]);
                commit.setMessage(lines.length > 1 ? lines[1] : "");
            } else {
                commit.setTitle("");
                commit.setMessage("");
            }

            if (gitHubCommit.getCommit() != null && gitHubCommit.getCommit().getAuthor() != null) {
                commit.setAuthorName(gitHubCommit.getCommit().getAuthor().getName());
                commit.setAuthorEmail(gitHubCommit.getCommit().getAuthor().getEmail());
                commit.setAuthoredDate(gitHubCommit.getCommit().getAuthor().getDate());
            } else {
                commit.setAuthorName("Unknown");
                commit.setAuthorEmail("unknown@example.com");
                commit.setAuthoredDate(null);
            }

            commit.setWebUrl(gitHubCommit.getHtmlUrl());

            commits.add(commit);
        }
        return commits;
    }



    public static List<Issue> transformIssues(List<GitHubIssue> gitHubIssues) {
        if (gitHubIssues == null) {
            return new ArrayList<>();
        }

        List<Issue> issues = new ArrayList<>();
        for (GitHubIssue gitHubIssue : gitHubIssues) {
            Issue issue = new Issue(
                    String.valueOf(gitHubIssue.getId()),
                    gitHubIssue.getTitle(),
                    gitHubIssue.getBody(),
                    gitHubIssue.getState(),
                    gitHubIssue.getCreatedAt(),
                    gitHubIssue.getUpdatedAt(),
                    gitHubIssue.getClosedAt(),
                    null,
                    gitHubIssue.getReactions() != null ? gitHubIssue.getReactions().getTotalCount() : 0
            );

            List<String> labels = new ArrayList<>();
            if (gitHubIssue.getLabels() != null) {
                for (GitHubLabel gitHubLabel : gitHubIssue.getLabels()) {
                    if (gitHubLabel.getName() != null) {
                        labels.add(gitHubLabel.getName());
                    }
                }
            }
            issue.setLabels(labels);

            issues.add(issue);
        }
        return issues;
    }


    public static List<Comment> transformComments(List<GitHubComment> gitHubComments) {
        if (gitHubComments == null) {
            return new ArrayList<>();
        }

        List<Comment> comments = new ArrayList<>();
        for (GitHubComment gitHubComment : gitHubComments) {
            Comment comment = new Comment();

            comment.setId(String.valueOf(gitHubComment.getId()));
            comment.setBody(gitHubComment.getBody());
            comment.setCreatedAt(gitHubComment.getCreatedAt());
            comment.setUpdatedAt(gitHubComment.getUpdatedAt());

            comments.add(comment);
        }
        return comments;
    }
}
