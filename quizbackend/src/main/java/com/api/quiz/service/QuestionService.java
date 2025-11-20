package com.api.quiz.service;

import com.api.quiz.model.Question;
import com.api.quiz.repository.QuestionRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.crossstore.ChangeSetPersister;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class QuestionService implements IQuestionService
{
    private final QuestionRepository questionRepository;

    public QuestionService(QuestionRepository questionRepository)
    {
        this.questionRepository = questionRepository;
    }

    @Override
    public Question createQuestion(Question question)
    {
        return questionRepository.save(question);
    }

    @Override
    public List<Question> getAllQuestions()
    {
        return questionRepository.findAll();
    }

    @Override
    public Optional<Question> getQuestionById(Long id)
    {
        return questionRepository.findById(id);
    }

    @Override
    public List<String> getAllSubjects()
    {
        return questionRepository.findDistinctSubject();
    }

    @Override
    public Question updateQuestion(Long id, Question qst) throws ChangeSetPersister.NotFoundException
    {
        Optional<Question> theQuestion = this.getQuestionById(id);
        if( theQuestion.isPresent() )
        {
            Question updatedQuestion = theQuestion.get();
            updatedQuestion.setQuestionText(qst.getQuestionText());
            updatedQuestion.setChoices(qst.getChoices());
            updatedQuestion.setCorrectAnswers(qst.getCorrectAnswers());
            return questionRepository.save(updatedQuestion);
        }
        else
        {
            throw new ChangeSetPersister.NotFoundException();
        }
    }

    @Override
    public void deleteQuestion(Long id)
    {
        questionRepository.deleteById(id);
    }

    @Override
    public List<Question> getQuestionsForUser(Integer numOfQuestions, String subject)
    {
        Pageable pageable = PageRequest.of(0, numOfQuestions);
        return questionRepository.findBySubject(subject, pageable).getContent();
    }
}