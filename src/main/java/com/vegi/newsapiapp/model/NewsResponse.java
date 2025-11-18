package com.vegi.newsapiapp.model;


import java.util.List;

public class NewsResponse{
    private String status;
    private List<Source> sources;

    public NewsResponse(String status, List<Source> sources) {
        this.status = status;
        this.sources = sources;
    }

    public NewsResponse() {

    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public List<Source> getSources() {
        return sources;
    }
    public void setSources(List<Source> sources) {
        this.sources = sources;
    }
}
