package com.theinternet.constants;

import lombok.Getter;

/**
 * Links on the main page, identified by their visible label.
 */
@Getter
public enum MainPageNavigation {
    FORM_AUTHENTICATION("Form Authentication");

    private final String label;

    MainPageNavigation(String label) {
        this.label = label;
    }
}
