	package com.technoforce.quiz_Service.service;
	
	import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import com.technoforce.quiz_Service.feign.QuizInterface;
import com.technoforce.quiz_Service.model.QuestionWrapper;
import com.technoforce.quiz_Service.model.Quiz;
import com.technoforce.quiz_Service.model.Response;
import com.technoforce.quiz_Service.repo.QuizRepo;
	
	@Service
	public class QuizService {
	
	    @Autowired
	    QuizRepo quizRepo;
	    @Autowired
	    QuizInterface quizInterface;
	
	
	
	    public ResponseEntity<String> createQuiz(String category, int numQ, String title) {
	
	        List<Integer> questions = quizInterface.genrateQuestionsForQuiz(category,numQ).getBody();
	        Quiz quiz = new Quiz();
	        quiz.setTitle(title);
	        quiz.setQuestionsIds(questions);
	        quizRepo.save(quiz);
	        return new ResponseEntity<>("Success", HttpStatus.CREATED);
	
	    }
	
	    public ResponseEntity<List<QuestionWrapper>> getQuizQuestions(Integer id) {
	        Quiz quiz = quizRepo.findById(id).get();
	        List<Integer> questions=quiz.getQuestionsIds();
	        return quizInterface.getQuestionForQuiz(questions);
	
	    }
	
	    public ResponseEntity<Integer> calculateResult( List<Response> responses) {
	    	return quizInterface.getScore(responses);
	         
	    }
	}