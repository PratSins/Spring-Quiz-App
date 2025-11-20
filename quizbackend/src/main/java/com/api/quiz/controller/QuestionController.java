package com.api.quiz.controller;

import com.api.quiz.model.Question;
import com.api.quiz.service.IQuestionService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
//import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.crossstore.ChangeSetPersister;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Optional;

@CrossOrigin("http://localhost:5173")
@RestController
@RequestMapping("/api/quizzes")
@RequiredArgsConstructor
public class QuestionController
{
    private final IQuestionService questionService;


    /* --- Constructor Dependency Injection --- */
//    private final IQuestionService questionService;
//    public QuestionController(IQuestionService questionService) {
//        this.questionService = questionService;
//    }

    /* --- Autowiring --- */
//    @Autowired
//    private IQuestionService questionService;

    @PostMapping("/create-new-question")
    public ResponseEntity<Question> createQuestion(@Valid @RequestBody Question question)
    {
        Question createdQuestion = questionService.createQuestion(question);
        return ResponseEntity.status(HttpStatus.CREATED).body(createdQuestion);
    }

    @GetMapping("/all-questions")
    public ResponseEntity<List<Question>> getAllQuestions()
    {
        List<Question> questions = questionService.getAllQuestions();
        return ResponseEntity.ok(questions);
    }

    @GetMapping("/question/{id}")
    public ResponseEntity<Question> getQuestionById(@PathVariable Long id) throws ChangeSetPersister.NotFoundException
    {
        Optional<Question> theQuestion = questionService.getQuestionById(id);
        if (theQuestion.isPresent()){
            return ResponseEntity.ok(theQuestion.get());
        }else {
            throw new ChangeSetPersister.NotFoundException();
        }
    }

    @PutMapping("/question/{id}/update")
    public ResponseEntity<Question> updateQuestion(
            @PathVariable Long id, @RequestBody Question question) throws ChangeSetPersister.NotFoundException
    {
        Question updatedQuestion = questionService.updateQuestion(id, question);
        return ResponseEntity.ok(updatedQuestion);
    }

    @DeleteMapping("/question/{id}/delete")
    public ResponseEntity<Void> deleteQuestion(@PathVariable Long id)
    {
        questionService.deleteQuestion(id);
        return ResponseEntity.noContent().build();
    }
    @GetMapping("/subjects")
    public ResponseEntity<List<String>> getAllSubjects()
    {
        List<String> subjects = questionService.getAllSubjects();
        return ResponseEntity.ok(subjects);
    }

    @GetMapping("/quiz/fetch-questions-for-user")
    public ResponseEntity<List<Question>> getQuestionsForUser(
            @RequestParam Integer numOfQuestions, @RequestParam String subject)
    {
        List<Question> allQuestions = questionService.getQuestionsForUser(numOfQuestions, subject);

        List<Question> mutableQuestions = new ArrayList<>(allQuestions);
        Collections.shuffle(mutableQuestions);

        int availableQuestions = Math.min(numOfQuestions, mutableQuestions.size());
        List<Question> randomQuestions = mutableQuestions.subList(0, availableQuestions);
        return ResponseEntity.ok(randomQuestions);
    }
}

/*
* --- @RequestBody Question question ---
This tells Spring:
“Take the HTTP request body (JSON/XML), convert it to a Question object, and inject it here.”
Example:
    {
        "subject": "Math",
        "text": "What is 2+2?"
    }


* --- Return type: ResponseEntity<Question> ---
ResponseEntity is a Spring wrapper that lets you control:
    HTTP status code (e.g., 200 OK, 201 CREATED, 404 NOT FOUND)
    HTTP headers
    HTTP body (the actual response object, here a Question)

Here, the response will contain:
    Status → 201 CREATED
    Body → the newly created Question object (serialized to JSON automatically by Spring).

Without ResponseEntity, you could just return Question, but then you wouldn’t be
able to control the status code or headers.


* --- @Valid ---
This tells Spring to apply validation rules defined in your Question entity.
If the JSON input doesn't match with the data members of the model/entity classes then validation will fail


* --- LINE:- return ResponseEntity.status(CREATED).body(createdQuestion); ---

Builds a ResponseEntity with:
    HTTP status → 201 CREATED (constant from HttpStatus.CREATED).
    Response body → the saved question object (serialized to JSON).

Final HTTP Response looks like:
EXAMPLE

    HTTP/1.1 201 Created
    Content-Type: application/json
    {
        "id": 1,
        "subject": "Math",
        "text": "What is 2+2?"
    }


* ---
*  */

/**
 * @author Pratyush Singh
 */