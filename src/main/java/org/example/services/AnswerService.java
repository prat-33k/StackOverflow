package org.example.services;

import org.example.models.Answer;

import java.util.*;

public class AnswerService {
    private final Map<String, Answer> answers = new HashMap<>();

    public Answer addAnswer(String id, String content, String userId, String questionId) {
        Answer answer = new Answer(id, content, userId, questionId);
        answers.put(id, answer);
        return answer;
    }

    public void upvoteAnswer(String answerId) {
        Answer a = answers.get(answerId);
        if (a != null) a.upvote();
    }

    public void downvoteAnswer(String answerId) {
        Answer a = answers.get(answerId);
        if (a != null) a.downvote();
    }

    public List<Answer> getAnswersByUser(String userId) {
        List<Answer> result = new ArrayList<>();
        for (Answer a : answers.values()) {
            if (a.getUserId().equals(userId)) {
                result.add(a);
            }
        }
        return result;
    }

    public List<Answer> getAnswersByQuestion(String questionId) {
        List<Answer> result = new ArrayList<>();
        for (Answer a : answers.values()) {
            if (a.getQuestionId().equals(questionId)) {
                result.add(a);
            }
        }
        return result;
    }

    public Answer getAnswerById(String id) {
        return answers.get(id);
    }
}
