package org.example;

import org.example.models.Answer;
import org.example.models.Question;
import org.example.models.User;
import org.example.services.AnswerService;
import org.example.services.QuestionService;
import org.example.services.UserService;

import java.util.Arrays;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        UserService userService = new UserService();
        QuestionService questionService = new QuestionService();
        AnswerService answerService = new AnswerService();


        User u1 = userService.registerUser("u1", "Alice");
        User u2 = userService.registerUser("u2", "Bob");


        Question q1 = questionService.askQuestion("q1", "What is Java?", u1.getId());
        q1.setTags(Arrays.asList("t1", "t2"));


        List<Question> javaQuestions = questionService.getQuestionsByTag("t1");
        for (Question q : javaQuestions) {
            System.out.println("Question with tag t1: " + q.getContent());
        }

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

