package com.technoforce.quiz_Service.repo;

import org.springframework.data.jpa.repository.JpaRepository;

import com.technoforce.quiz_Service.model.Quiz;

public interface QuizRepo extends JpaRepository<Quiz,Integer> {
}
