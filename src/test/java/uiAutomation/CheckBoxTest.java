package uiAutomation;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

public class CheckBoxTest {

    WebDriver driver;

    @BeforeClass
    public void browserSetup() {

        driver = new ChromeDriver();
        driver.manage().window().maximize();

        driver.get("https://the-internet.herokuapp.com/checkboxes");
    }

    @Test
    public void verifyCheckboxTest() {

        WebElement checkbox1 =
                driver.findElement(By.xpath("(//input[@type='checkbox'])[1]"));

        WebElement checkbox2 =
                driver.findElement(By.xpath("(//input[@type='checkbox'])[2]"));

        // Before clicking
        boolean checkbox1StatusBefore = checkbox1.isSelected();
        boolean checkbox2StatusBefore = checkbox2.isSelected();

        System.out.println("Checkbox1 before click: " + checkbox1StatusBefore);
        System.out.println("Checkbox2 before click: " + checkbox2StatusBefore);

        // Select checkbox1 if not selected
        if (!checkbox1.isSelected()) {

            checkbox1.click();
        }

        // Unselect checkbox2 if selected
        if (checkbox2.isSelected()) {

            checkbox2.click();
        }

        // After clicking
        boolean checkbox1StatusAfter = checkbox1.isSelected();
        boolean checkbox2StatusAfter = checkbox2.isSelected();

        System.out.println("Checkbox1 after click: " + checkbox1StatusAfter);
        System.out.println("Checkbox2 after click: " + checkbox2StatusAfter);
    }

    @AfterClass
    public void tearDown() {

        driver.quit();
    }
}