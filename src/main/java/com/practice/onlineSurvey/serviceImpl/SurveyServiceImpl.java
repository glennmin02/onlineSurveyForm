package com.practice.onlineSurvey.serviceImpl;

import com.practice.onlineSurvey.model.Survey;
import com.practice.onlineSurvey.repository.SurveyRepository;
import com.practice.onlineSurvey.service.SurveyService;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
@Transactional
public class SurveyServiceImpl implements SurveyService {

    @Autowired
    private SurveyRepository surveyRepository;

    public SurveyServiceImpl(SurveyRepository surveyRepository) {
        this.surveyRepository = surveyRepository;
    }

    @Override
    public Survey saveSurvey(Survey survey) {
        return surveyRepository.save(survey);
    }

}
