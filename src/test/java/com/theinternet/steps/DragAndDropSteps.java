package com.theinternet.steps;

import com.theinternet.pages.DragAndDropPage;
import org.testng.Assert;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class DragAndDropSteps extends BaseSteps {

    private final DragAndDropPage dragAndDropPage = new DragAndDropPage();

    public void openDragAndDropPage() {
        openPage(dragAndDropPage);
    }

    public void dragBlockAToBlockB() {
        dragAndDropPage.dragBlockAToBlockB();
    }

    public void assertBlocksOrder(List<String> expectedOrder) {
        Assert.assertEquals(dragAndDropPage.getBlockTexts(), expectedOrder, "Unexpected order of blocks");
    }

    public void assertBlocksSwapped(List<String> initialOrder) {
        List<String> swappedOrder = new ArrayList<>(initialOrder);
        Collections.reverse(swappedOrder);
        assertBlocksOrder(swappedOrder);
    }
}
