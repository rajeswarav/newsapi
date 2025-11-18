package com.vegi.newsapiapp.controller;

import com.vegi.newsapiapp.model.NewsResponse;
import com.vegi.newsapiapp.model.Source;
import com.vegi.newsapiapp.service.NewsService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import java.util.List;

@Controller
public class NewsController {

    @Autowired
    private NewsService newsService;

    @GetMapping("/sources")
    public String showSources(Model model) {
        NewsResponse response = newsService.getNewsSources();
        model.addAttribute("sources", response.getSources());
        return "sources";   // Thymeleaf page
    }


}

