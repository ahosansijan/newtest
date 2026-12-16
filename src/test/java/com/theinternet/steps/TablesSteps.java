package com.theinternet.steps;

import com.theinternet.constants.TableColumn;
import com.theinternet.pages.TablesPage;
import org.testng.Assert;

import java.util.List;

public class TablesSteps extends BaseSteps {

    private final TablesPage tablesPage = new TablesPage();

    public void openTablesPage() {
        openPage(tablesPage);
    }

    public void assertRowByLastName(String lastName, String expectedFirstName, String expectedEmail, String expectedDue) {
        Assert.assertEquals(tablesPage.getCellValue(TableColumn.LAST_NAME, lastName, TableColumn.FIRST_NAME),
                expectedFirstName, "Unexpected First Name for " + lastName);
        Assert.assertEquals(tablesPage.getCellValue(TableColumn.LAST_NAME, lastName, TableColumn.EMAIL),
                expectedEmail, "Unexpected Email for " + lastName);
        Assert.assertEquals(tablesPage.getCellValue(TableColumn.LAST_NAME, lastName, TableColumn.DUE),
                expectedDue, "Unexpected Due for " + lastName);
    }

    public void sortByColumn(TableColumn column) {
        tablesPage.clickColumnHeader(column);
    }

    /**
     * Checks that the column is in alphabetical order and has exactly the expected values.
     */
    public void assertColumnValuesSorted(TableColumn column, List<String> expectedValues) {
        List<String> actualValues = tablesPage.getColumnValues(column);
        List<String> sortedValues = actualValues.stream().sorted(String.CASE_INSENSITIVE_ORDER).toList();
        Assert.assertEquals(actualValues, sortedValues, column.getHeader() + " column is not sorted alphabetically");
        Assert.assertEquals(actualValues, expectedValues, "Unexpected " + column.getHeader() + " values after sorting");
    }
}
