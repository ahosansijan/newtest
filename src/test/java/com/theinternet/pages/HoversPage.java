package com.theinternet.pages;

import aquality.selenium.core.elements.ElementState;
import aquality.selenium.elements.interfaces.ILabel;
import aquality.selenium.elements.interfaces.ILink;
import com.theinternet.constants.PagePath;
import org.openqa.selenium.By;

public class HoversPage extends BasePage {

    private static final String FIGURE_XPATH_TEMPLATE = "(//div[@class='example']/div[@class='figure'])[%d]";
    private static final String CAPTION_XPATH = "//div[@class='figcaption']";

    public HoversPage() {
        super(By.xpath("//div[@class='example'][div[@class='figure']]"), "Hovers page");
    }

    @Override
    protected PagePath getPath() {
        return PagePath.HOVERS;
    }

    /**
     * @param number 1-based number of the avatar.
     */
    public void hoverOverAvatar(int number) {
        getElementFactory().getLabel(By.xpath(figure(number) + "/img"), "Avatar " + number)
                .getMouseActions().moveMouseToElement();
    }

    public boolean isCaptionDisplayed(int number) {
        return getCaption(number).state().isDisplayed();
    }

    public boolean waitForCaptionDisplayed(int number) {
        return getCaption(number).state().waitForDisplayed();
    }

    public String getCaptionName(int number) {
        return getElementFactory().getLabel(By.xpath(caption(number) + "/h5"), "Caption name " + number).getText();
    }

    public boolean isViewProfileLinkDisplayed(int number) {
        return getViewProfileLink(number).state().isDisplayed();
    }

    public String getViewProfileLinkText(int number) {
        return getViewProfileLink(number).getText();
    }

    private ILabel getCaption(int number) {
        return getElementFactory().getLabel(By.xpath(caption(number)), "Caption " + number,
                ElementState.EXISTS_IN_ANY_STATE);
    }

    private ILink getViewProfileLink(int number) {
        return getElementFactory().getLink(By.xpath(caption(number) + "/a"), "View profile " + number,
                ElementState.EXISTS_IN_ANY_STATE);
    }

    private static String figure(int number) {
        return FIGURE_XPATH_TEMPLATE.formatted(number);
    }

    private static String caption(int number) {
        return figure(number) + CAPTION_XPATH;
    }
}
