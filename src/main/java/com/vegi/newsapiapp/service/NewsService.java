package com.vegi.newsapiapp.service;


import com.vegi.newsapiapp.model.NewsResponse;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

@Service
public class NewsService {

    private final String API_URL =
            "https://newsapi.org/v2/top-headlines/sources?apiKey=c42f06db79044e1d8c41580ed498f3ba";

    public NewsResponse getNewsSources() {
        RestTemplate restTemplate = new RestTemplate();
        return restTemplate.getForObject(API_URL, NewsResponse.class);
    }
}

