package com.theinternet.constants;

import lombok.Getter;

@Getter
public enum MainPageNavigation {
    FORM_AUTHENTICATION("Form Authentication");

    private final String label;

    MainPageNavigation(String label) {
        this.label = label;
    }
}
