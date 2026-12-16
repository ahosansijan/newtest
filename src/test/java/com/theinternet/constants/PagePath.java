package com.theinternet.constants;

import lombok.Getter;

/**
 * Paths of the pages, relative to the base URL from the environment config.
 */
@Getter
public enum PagePath {
    MAIN(""),
    LOGIN("login"),
    SECURE_AREA("secure"),
    CHECKBOXES("checkboxes"),
    DROPDOWN("dropdown"),
    ADD_REMOVE_ELEMENTS("add_remove_elements/"),
    DYNAMIC_LOADING_EXAMPLE_1("dynamic_loading/1"),
    DYNAMIC_CONTROLS("dynamic_controls"),
    JAVASCRIPT_ALERTS("javascript_alerts"),
    NESTED_FRAMES("nested_frames"),
    WINDOWS("windows"),
    NEW_WINDOW("windows/new"),
    HOVERS("hovers"),
    DRAG_AND_DROP("drag_and_drop"),
    KEY_PRESSES("key_presses"),
    TABLES("tables"),
    UPLOAD("upload"),
    BROKEN_IMAGES("broken_images");

    private final String path;

    PagePath(String path) {
        this.path = path;
    }
}
