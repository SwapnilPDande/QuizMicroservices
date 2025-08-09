package com.technoforce.question_Service.controller;



import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.technoforce.question_Service.model.Question;
import com.technoforce.question_Service.model.QuestionWrapper;
import com.technoforce.question_Service.model.Response;
import com.technoforce.question_Service.service.QuestionService;


@RestController
@RequestMapping("question")
public class QuestionController {

    @Autowired
    QuestionService questionService;

    @GetMapping("allQuestion")
    public ResponseEntity<List<Question>> getAllQuestion() {
        return questionService.getAllQuestion();
    }

    @GetMapping("category/{category}")
    public List<Question> getQuestionByCategory(@PathVariable String category) {
//        System.out.println(category.toUpperCase());
        return questionService.getQuestionByCategory(category);
    }

    @PostMapping("add")
    public String addQuestion(@RequestBody Question question){
        return questionService.addQuestion(question);

    }
    
    @GetMapping("genrate")
    public ResponseEntity<List <Integer>> genrateQuestionsForQuiz(@RequestParam String category,@RequestParam Integer number){
    	return questionService.getQuestionsForQuiz(category, number);
    } 
    
    @PostMapping("getQuestion")
    public ResponseEntity<List<QuestionWrapper>> getQuestionForQuiz(@RequestBody List<Integer> id){
    	return questionService.getQuestionFromId(id);
    }
    
    @PostMapping("getScore")
    public ResponseEntity<Integer> getScore(@RequestBody List<Response> response){
    	return questionService.getScore(response);
    }
}