package com.gourab.bee2e.models.request;

import com.fasterxml.jackson.annotation.JsonProperty;

public class PartialPostUpdateRequest {

    @JsonProperty("title")
    private String title;

    public PartialPostUpdateRequest() {}

    public PartialPostUpdateRequest(String title) {
        this.title = title;
    }

    public String getTitle() {
        return  title;
    }

    public void setTitle(String title) {
        this.title = title;
    }
}
