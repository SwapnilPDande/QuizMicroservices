package com.technoforce.quiz_Service.feign;

import java.util.List;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;

import com.technoforce.quiz_Service.model.QuestionWrapper;
import com.technoforce.quiz_Service.model.Response;
@FeignClient("QUESTIONSERVICE")
public interface QuizInterface {
	@GetMapping("question/genrate")
    public ResponseEntity<List <Integer>> genrateQuestionsForQuiz(@RequestParam String category,@RequestParam Integer number);
    
    @PostMapping("question/getQuestion")
    public ResponseEntity<List<QuestionWrapper>> getQuestionForQuiz(@RequestBody List<Integer> id);
    
    @PostMapping("question/getScore")
    public ResponseEntity<Integer> getScore(@RequestBody List<Response> response);

}
