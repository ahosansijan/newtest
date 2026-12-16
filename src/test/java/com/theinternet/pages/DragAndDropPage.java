package com.theinternet.pages;

import aquality.selenium.elements.ElementType;
import aquality.selenium.elements.interfaces.ILabel;
import com.theinternet.constants.PagePath;
import com.theinternet.utils.DragAndDropUtils;
import org.openqa.selenium.By;

import java.util.List;

public class DragAndDropPage extends BasePage {

    private static final By BLOCK_HEADERS_LOCATOR = By.xpath("//div[@id='columns']/div[contains(@class,'column')]/header");

    private final ILabel lblBlockA = getElementFactory().getLabel(By.id("column-a"), "Block A");
    private final ILabel lblBlockB = getElementFactory().getLabel(By.id("column-b"), "Block B");

    public DragAndDropPage() {
        super(By.id("columns"), "Drag and Drop page");
    }

    @Override
    protected PagePath getPath() {
        return PagePath.DRAG_AND_DROP;
    }

    /**
     * Drags block A onto block B with real mouse actions.
     */
    public void dragBlockAToBlockB() {
        DragAndDropUtils.dragAndDrop(lblBlockA.getElement(), lblBlockB.getElement());
    }

    /**
     * @return block texts in the order they are shown on the page (left to right).
     */
    public List<String> getBlockTexts() {
        return getElementFactory().<ILabel>findElements(BLOCK_HEADERS_LOCATOR, "Block header", ElementType.LABEL)
                .stream().map(ILabel::getText).toList();
    }
}