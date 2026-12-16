package com.theinternet.pages;

import aquality.selenium.core.elements.ElementState;
import aquality.selenium.core.elements.ElementsCount;
import aquality.selenium.elements.ElementType;
import aquality.selenium.elements.interfaces.ILabel;
import com.theinternet.constants.PagePath;
import org.openqa.selenium.By;

import java.util.List;

public class BrokenImagesPage extends BasePage {

    private static final By IMAGES_LOCATOR = By.xpath("//div[@class='example']/img");
    private static final String NATURAL_WIDTH = "naturalWidth";
    private static final String NOT_LOADED_WIDTH = "0";

    public BrokenImagesPage() {
        super(By.xpath("//div[@class='example'][img]"), "Broken Images page");
    }

    @Override
    protected PagePath getPath() {
        return PagePath.BROKEN_IMAGES;
    }

    public int getImagesCount() {
        return getImages().size();
    }

    /**
     * An image is broken when the browser could not load it: its naturalWidth is 0.
     */
    public int getBrokenImagesCount() {
        return (int) getImages().stream().filter(this::isBroken).count();
    }

    private List<ILabel> getImages() {
        // Broken images can have zero size, so they are looked up regardless of visibility
        return getElementFactory().findElements(IMAGES_LOCATOR, "Image", ElementType.LABEL,
                ElementsCount.ANY, ElementState.EXISTS_IN_ANY_STATE);
    }

    private boolean isBroken(ILabel image) {
        return NOT_LOADED_WIDTH.equals(image.getElement().getDomProperty(NATURAL_WIDTH));
    }
}