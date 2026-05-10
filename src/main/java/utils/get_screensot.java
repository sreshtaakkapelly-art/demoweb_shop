package utils;

import java.io.File;
import java.io.IOException;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;

public class get_screensot {
public static String get_sc_path(WebDriver driver,String path) throws IOException {
	// child_class obj_name = (child) upcasted_object_name;
	
	TakesScreenshot ts = (TakesScreenshot)driver;
	File ts_s = ts.getScreenshotAs(OutputType.FILE);
	File ts_d = new File(path);
    FileUtils.copyFile(ts_s, ts_d);

    return path;
}
}
