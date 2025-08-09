package com.technoforce.question_Service.service;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import com.technoforce.question_Service.model.Question;
import com.technoforce.question_Service.model.QuestionWrapper;
import com.technoforce.question_Service.model.Response;
import com.technoforce.question_Service.repo.QuestionRepo;

@Service
public class QuestionService {
    @Autowired
    QuestionRepo questionRepo;
    public ResponseEntity <List<Question>> getAllQuestion() {
        try{
        List<Question> questionsList=questionRepo.findAll();
        return new ResponseEntity<>(questionsList , HttpStatus.OK);}
        catch (Exception e){
            e.printStackTrace();
        }
        return new ResponseEntity<>(new ArrayList<>(), HttpStatus.BAD_REQUEST);
    }

    public List<Question> getQuestionByCategory(String category) {
        return questionRepo.findQuestionByCategory(category);
    }

    public String addQuestion(Question question) {
        questionRepo.save(question);
        return "success";
    }

	public ResponseEntity<List<Integer>> getQuestionsForQuiz(String category, Integer number) {
		return new ResponseEntity<>(questionRepo.findRamdomQuestionByCategory(category,number),HttpStatus.OK) ;
	}

	public ResponseEntity<List<QuestionWrapper>> getQuestionFromId(List<Integer> id) {
		List<QuestionWrapper> wrapper=new ArrayList<QuestionWrapper>();
		List<Question> questions=new ArrayList<Question>();
		for(Integer qId:id) {
			questions.add(questionRepo.findById(qId).get());
		}
		
		for(Question q:questions) {
			QuestionWrapper w=new QuestionWrapper();
			w.setId(q.getId());
			w.setQuestionTitle(q.getQuestionTitle());
			w.setOption1(q.getOption1());
			w.setOption2(q.getOption2());
			w.setOption3(q.getOption3());
			w.setOption4(q.getOption4());
			wrapper.add(w);
		}
		return new ResponseEntity<>(wrapper,HttpStatus.OK);
	}
	
	public ResponseEntity<Integer> getScore(List<Response> responses) {
		
		int score=0;
		for(Response r:responses) {
			if(r.getResponse().equals(questionRepo.findRamdomQuestionAnswerById(r.getId())))
				score++;
		}
		
		return new ResponseEntity<Integer>(score,HttpStatus.OK);
	}
}
