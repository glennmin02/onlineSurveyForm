package com.practice.onlineSurvey.controller;

import com.practice.onlineSurvey.model.Survey;
import com.practice.onlineSurvey.serviceImpl.SurveyServiceImpl;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/")
public class SurveyController {

    @Autowired
    private SurveyServiceImpl surveyService;

    @GetMapping ("/form")
    public String form(Model model) {
        Survey survey = new Survey();
        model.addAttribute("survey", survey);
        return "form";
    }

    @PostMapping("/submitSurvey")
    public String submitForm(@ModelAttribute("survey") Survey survey){
        surveyService.saveSurvey(survey);
        return "redirect:/thankYou";
    }

    @GetMapping("/thankYou")
    public String thankYou() {
        return "thankYou";
    }
}
