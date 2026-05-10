package Testcases;

import org.testng.annotations.Test;
import org.testng.Assert;

import Base.Base_Test;
import Page_Object.SliderPage;

public class Slider_TC extends Base_Test {

	@Test
    public void verifySliderNavigation() {

        SliderPage slider = new SliderPage(getDriver());

        String firstImage = slider.getCurrentImageSrc();

        slider.clickNextAndWait();

        String secondImage = slider.getCurrentImageSrc();

        Assert.assertNotEquals(firstImage, secondImage, "Slide did not change");

        System.out.println("Caption: " + slider.getCaptionText());
    }


}
