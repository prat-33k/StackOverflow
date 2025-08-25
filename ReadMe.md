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

package org.example.models;

public class Tag {
private final String tagId;
private final String name;

    public Tag(String tagId, String name) {
        this.tagId = tagId;
        this.name = name;
    }

    public String getTagId() {
        return tagId;
    }

    public String getName() {
        return name;
    }
}

package org.example.models;

import java.util.List;

public class User {
private final String id;
private String name;

    public User(String id, String name) {
        this.id = id;
        this.name = name;
    }

    public String getId() { return id; }
    public String getName() { return name; }
}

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

    public List<Question> getQuestionsByTag(String tagId){
        List<Question> result = new ArrayList<>();
        for (Question q : questions.values()) {

        }
    }
}

package org.example.services;

import org.example.models.Answer;
import org.example.models.Tag;
import org.example.models.User;

import java.util.HashMap;
import java.util.Map;

public class TagService {
private final Map<String, Tag> tags = new HashMap<>();
public Tag addTag(String id, String name) {
Tag tag = new Tag(id, name);
tags.put(id, tag);
return tag;
}

}

package org.example.services;

import org.example.models.User;

import java.util.*;

public class UserService {
private final Map<String, User> users = new HashMap<>();

    public User registerUser(String id, String name) {
        User user = new User(id, name);
        users.put(id, user);
        return user;
    }

    public User getUserById(String userId) {
        return users.get(userId);
    }
}



package org.example;

import org.example.models.Answer;
import org.example.models.Question;
import org.example.models.User;
import org.example.services.AnswerService;
import org.example.services.QuestionService;
import org.example.services.UserService;

public class Main {
public static void main(String[] args) {
UserService userService = new UserService();
QuestionService questionService = new QuestionService();
AnswerService answerService = new AnswerService();

        // Register users
        User u1 = userService.registerUser("u1", "Alice");
        User u2 = userService.registerUser("u2", "Bob");

        // Alice asks a question
        Question q1 = questionService.askQuestion("q1", "What is Java?", u1.getId());

        // Bob answers it
        Answer a1 = answerService.addAnswer("a1", "Java is a language.", u2.getId(), q1.getId());

        // Upvote question and answer
        questionService.upvoteQuestion("q1");
        answerService.upvoteAnswer("a1");

        // Print question with author
        Question question = questionService.getQuestionById("q1");
        User author = userService.getUserById(question.getUserId());
        System.out.println("Question: " + question.getContent() + " by " + author.getName());

        // Print answer with author
        Answer answer = answerService.getAnswerById("a1");
        User answerAuthor = userService.getUserById(answer.getUserId());
        System.out.println("Answer: " + answer.getContent() + " by " + answerAuthor.getName());

        // Print votes
        System.out.println("Question Votes: " + question.getVotes());
        System.out.println("Answer Votes: " + answer.getVotes());    }
}


// User, Question, Answer

// try to keep crud like operations with the services

//i noticed one thing, for each service, only that entity has been imported, can you please tell me more about it, seems like a good practice
//ChatGPT said:
//
//You're absolutely right! The fact that each service is only importing its own corresponding entity is indeed a good design practice. Let's explore why this is a good practice and the benefits it brings to the system's modularity, testability, and scalability.
//🎯 Key Benefits of This Practice
//
//    Single Responsibility Principle (SRP)
//    By limiting each service to only one entity type (and relevant imports), you make each service responsible for only one thing. This ensures that each class has a single responsibility, which makes it easier to maintain and scale over time.
//
//    Modularity
//    Services become more modular because they don't need to be aware of unrelated entities. For instance, the QuestionService only knows about Question and User (via userId), and the AnswerService knows only about Answer and User. This modular approach encourages loose coupling and high cohesion, both of which improve the overall system design.
//
//    Improved Testability
//    When you limit the scope of each service to a single entity, testing becomes simpler and more isolated. You don’t have to mock or deal with extra dependencies that aren’t relevant to the current test case. For example, if you're testing QuestionService, you only need to mock Question and User (for fetching the user details), and you don’t need to mock or deal with the Answer entity at all.
//
//    Encapsulation
//    Each service encapsulates its own entity logic and doesn't mix with other entities. This encapsulation makes the logic inside each service more self-contained, reducing the risk of side effects when modifying one part of the system.
//
//    Scalability
//    If your system grows (e.g., adding new features like tags, comments, notifications, or reputation), you can easily add new services without disturbing the existing ones. Since each service handles only its related entity, you don’t have to touch other parts of the code when adding new functionality.


// I noticed one thing, its better to have userID for a question than an entire user and only one Entity should be imported per service.

Please help me complete the searchbytags functionality



















You're absolutely right in your observations — keeping only essential imports and passing IDs instead of entire entities (like User) promotes loose coupling, clean architecture, and easier testing. This design pattern is very common in scalable systems.

Now, let’s complete the getQuestionsByTag(String tagId) method in your QuestionService.

✅ The Situation

Question contains a List<String> tags — each being a tag ID.

Tag objects are managed separately in TagService, so we only care about tag IDs in QuestionService.

✅ Updated getQuestionsByTag Implementation

Here’s how to finish the method:

Why constructor for final fields?

Because final fields must be initialized once, and only once.

This guarantees immutability for core identity data (e.g., id, userId), reducing bugs from accidental changes.

💡 Examples:

2. Using Separate Services per Entity — Why It’s a Great Move

You did this:

Used QuestionService, AnswerService, UserService each handling only their entity.

🔥 Why this is beneficial:
✅ a) Single Responsibility Principle (SRP)

Each service does one thing only — managing its own entity’s lifecycle and logic.

Changes to answer logic won’t accidentally break question logic.

✅ b) Loose Coupling

Your services only depend on each other through IDs, not full objects.

This decoupling lets you evolve one service without affecting the others (e.g., changing UserService won't break QuestionService).

✅ c) Clean Architecture / Separation of Concerns

Business logic lives in services, not models or controllers.

Each model remains a data structure.

Each service acts as the business logic handler.

✅ d) Easier Testing

Each service can be tested independently: