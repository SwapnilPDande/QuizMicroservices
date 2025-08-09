package com.technoforce.question_Service.repo;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import com.technoforce.question_Service.model.Question;

@Repository
public interface QuestionRepo extends JpaRepository<Question,Integer> {
    List<Question> findQuestionByCategory(String category);
    
    @Query(value="SELECT id FROM Question q where q.category= :category ORDER BY RANDOM() LIMIT :number", nativeQuery = true)
	List<Integer> findRamdomQuestionByCategory(String category, Integer number);
    
    @Query(value="SELECT right_answer FROM Question q where q.id= :id ", nativeQuery = true)
   	String findRamdomQuestionAnswerById(Integer id);
}
