package com.practice.onlineSurvey.repository;

import com.practice.onlineSurvey.model.Survey;
import org.springframework.data.jpa.repository.JpaRepository;

public interface SurveyRepository extends JpaRepository<Survey, Long> {

    Survey save(Survey survey);
}
