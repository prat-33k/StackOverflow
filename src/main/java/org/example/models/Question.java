package org.example.models;

import java.util.List;

public class Question {
    private final String id;
    private final String content;
    private final String userId;
    private int votes;

    public Question(String id, String content, String userId) {
        this.id = id;
        this.content = content;
        this.userId = userId;
        this.votes = 0;
    }

    public String getId() { return id; }
    public String getContent() { return content; }
    public String getUserId() { return userId; }
    public int getVotes() { return votes; }

    public void upvote() { votes++; }
    public void downvote() { votes--; }
}
