package org.example.services;

import org.example.models.Question;

import java.util.*;

public class QuestionService {
    private final Map<String, Question> questions = new HashMap<>();

    public Question askQuestion(String id, String content, String userId) {
        Question question = new Question(id, content, userId);
        questions.put(id, question);
        return question;
    }

    public void upvoteQuestion(String questionId) {
        Question q = questions.get(questionId);
        if (q != null) q.upvote();
    }

    public void downvoteQuestion(String questionId) {
        Question q = questions.get(questionId);
        if (q != null) q.downvote();
    }

    public Question getQuestionById(String id) {
        return questions.get(id);
    }

    public List<Question> getQuestionsByUser(String userId) {
        List<Question> result = new ArrayList<>();
        for (Question q : questions.values()) {
            if (q.getUserId().equals(userId)) {
                result.add(q);
            }
        }
        return result;
    }

    public List<Question> getQuestionsByTag(String tagId) {
        List<Question> result = new ArrayList<>();
        for (Question q : questions.values()) {
            if (q.getTags().contains(tagId)) {
                result.add(q);
            }
        }
        return result;
    }

}
