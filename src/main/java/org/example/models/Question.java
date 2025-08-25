package org.example.models;

import java.util.ArrayList;
import java.util.List;

public class Question {
    private final String id;
    private final String content;
    private final String userId;
    private int votes;
    List<String> tags;

    public List<String> getTags() {
        return tags;
    }

    public void setTags(List<String> tags) {
        this.tags = tags;
    }

    public Question(String id, String content, String userId) {
        this.id = id;
        this.content = content;
        this.userId = userId;
        this.votes = 0;
        this.tags = new ArrayList<>();
    }

    public String getId() { return id; }
    public String getContent() { return content; }
    public String getUserId() { return userId; }
    public int getVotes() { return votes; }

    public void upvote() { votes++; }
    public void downvote() { votes--; }
}
