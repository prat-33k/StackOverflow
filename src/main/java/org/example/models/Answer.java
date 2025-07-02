package org.example.models;

import java.util.List;

public class Answer {
    private final String id;
    private final String content;
    private final String userId;
    private final String questionId;
    private int votes;

    public Answer(String id, String content, String userId, String questionId) {
        this.id = id;
        this.content = content;
        this.userId = userId;
        this.questionId = questionId;
        this.votes = 0;
    }

    public String getId() { return id; }
    public String getContent() { return content; }
    public String getUserId() { return userId; }
    public String getQuestionId() { return questionId; }
    public int getVotes() { return votes; }

    public void upvote() { votes++; }
    public void downvote() { votes--; }
}
