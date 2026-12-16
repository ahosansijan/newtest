package com.theinternet.constants;

import lombok.Getter;

/**
 * Column headers of the tables on the Data Tables page.
 */
@Getter
public enum TableColumn {
    LAST_NAME("Last Name"),
    FIRST_NAME("First Name"),
    EMAIL("Email"),
    DUE("Due");

    private final String header;

    TableColumn(String header) {
        this.header = header;
    }
}
