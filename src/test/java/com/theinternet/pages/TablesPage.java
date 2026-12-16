package com.theinternet.pages;

import aquality.selenium.elements.ElementType;
import aquality.selenium.elements.interfaces.ILabel;
import com.theinternet.constants.PagePath;
import com.theinternet.constants.TableColumn;
import org.openqa.selenium.By;

import java.util.List;

public class TablesPage extends BasePage {

    private static final String TABLE_XPATH = "//table[@id='table1']";
    private static final By HEADERS_LOCATOR = By.xpath(TABLE_XPATH + "/thead/tr/th");
    private static final String HEADER_XPATH_TEMPLATE = TABLE_XPATH + "/thead/tr/th[normalize-space()='%s']";
    private static final String COLUMN_CELLS_XPATH_TEMPLATE = TABLE_XPATH + "/tbody/tr/td[%d]";
    private static final String CELL_IN_ROW_XPATH_TEMPLATE = TABLE_XPATH + "/tbody/tr[normalize-space(td[%d])='%s']/td[%d]";

    private List<String> headers;

    public TablesPage() {
        super(By.xpath(TABLE_XPATH), "Data Tables page");
    }

    @Override
    protected PagePath getPath() {
        return PagePath.TABLES;
    }

    public String getCellValue(TableColumn keyColumn, String keyValue, TableColumn targetColumn) {
        String xpath = CELL_IN_ROW_XPATH_TEMPLATE.formatted(getColumnIndex(keyColumn), keyValue, getColumnIndex(targetColumn));
        return getElementFactory().getLabel(By.xpath(xpath),
                "'%s' of row with %s '%s'".formatted(targetColumn.getHeader(), keyColumn.getHeader(), keyValue)).getText();
    }

    public void clickColumnHeader(TableColumn column) {
        getElementFactory().getLabel(By.xpath(HEADER_XPATH_TEMPLATE.formatted(column.getHeader())),
                "'%s' column header".formatted(column.getHeader())).click();
    }

    public List<String> getColumnValues(TableColumn column) {
        By cells = By.xpath(COLUMN_CELLS_XPATH_TEMPLATE.formatted(getColumnIndex(column)));
        return getLabelTexts(cells, column.getHeader() + " cell");
    }

    private int getColumnIndex(TableColumn column) {
        if (headers == null) {
            headers = getLabelTexts(HEADERS_LOCATOR, "Column header");
        }
        int index = headers.indexOf(column.getHeader());
        if (index < 0) {
            throw new IllegalArgumentException("Column '%s' not found. Columns: %s".formatted(column.getHeader(), headers));
        }
        return index + 1;
    }

    private List<String> getLabelTexts(By locator, String name) {
        return getElementFactory().<ILabel>findElements(locator, name, ElementType.LABEL).stream()
                .map(ILabel::getText).map(String::trim).toList();
    }
}
