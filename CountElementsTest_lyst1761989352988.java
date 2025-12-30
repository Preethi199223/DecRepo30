package webelementcommands_4;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

import java.util.List;

public class CountElementsTest {
    public static void main(String[] args) throws InterruptedException {

        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://freelance-learn-automation.vercel.app/login");

        driver.findElement(By.linkText("New user? Signup")).click();

        // Wait briefly for elements to load
        Thread.sleep(2000);

        //  number of dropdowns
        List<WebElement> dropdowns = driver.findElements(By.tagName("select"));
        System.out.println("Dropdown count: " + dropdowns.size());
        if (dropdowns.size() == 2) {
            System.out.println("Number of dropdown is 2");
        }

        //  number of radio buttons
        List<WebElement> radios = driver.findElements(By.xpath("//input[@type='radio']"));
        System.out.println("Radio count: " + radios.size());
        if (radios.size() == 2) {
            System.out.println("Number of radiobutton is 2");
        }

        //  number of checkboxes
        List<WebElement> checkboxes = driver.findElements(By.xpath("//input[@type='checkbox']"));
        System.out.println("Checkbox count: " + checkboxes.size());
        if (checkboxes.size() > 5) {
            System.out.println("Number of check box should be >5");
        }

        // Verify the number of states > 20
        
		WebElement statedropdown=driver.findElement(By.name("state"));
		
		Select state=new Select(statedropdown);
		
		List<WebElement> allStateNames=state.getOptions();
		
		int count=allStateNames.size();
		
		System.out.println("Number of states in dropdown "+count);
        if (allStateNames.size() > 20) {
            System.out.println("Number of state >20");
        }

        // Verify that "Goa" is present
        boolean goaFound = false;
        for (WebElement option : allStateNames) {
            if (option.getText().equalsIgnoreCase("Goa")) {
            	  Thread.sleep(2000);
                goaFound = true;
                break;
            }
        }

        if (goaFound) {
            System.out.println("Goa is present in the dropdown");
        } else {
            System.out.println("Goa not found");
        }

        driver.quit();
    }
}
