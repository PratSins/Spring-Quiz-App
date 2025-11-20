package com.api.quiz.repository;

import com.api.quiz.model.Question;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.net.ContentHandler;
import java.util.List;

public interface QuestionRepository extends JpaRepository<Question, Long>
{
    @Query("SELECT DISTINCT q.subject FROM Question q") // SELECT DISTINCT subject FROM questions;
    List<String> findDistinctSubject();

    Page<Question> findBySubject(String subject, Pageable pageable);
}

/*
* -- findBySubject --
* findBySubject --> Spring sees "findBy" + "Subject".
* In a JpaRepository (or CrudRepository), you don’t have to write the implementation.
* Spring Data JPA generates it for you at runtime by looking at the method name and applying query derivation rules.
*/