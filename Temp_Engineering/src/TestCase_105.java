
import java.time.Duration;
import java.util.Iterator;
import java.util.List;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.edge.EdgeDriver;

public class TestCase_105 {
	
	public static void main(String Args[]) throws Throwable {
		System.out.println("Md Shahajada Imran");
		System.out.println("Test Case Number 105");
		
		WebDriver driver=new EdgeDriver();
		
		
		List<String> myList=List.of("Rose","Pen","Book","md shahajada imran") ;
		long count=myList.size();
		System.out.println("There are "+count+" items in the list");
		
		//Using For loop
		for (int i=0;i<count;i++) {
			String vOutput=myList.get(i);
			System.out.println(vOutput);
			
			driver.get("https://www.bing.com/");
			driver.findElement(By.name("q")).sendKeys(vOutput);
		
			//Implicit Synchronization
			driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		    
			//Pressing Enter key from the keyboard
		    /*Robot r=new Robot();
		    r.keyPress(KeyEvent.VK_ENTER);
		    r.keyRelease(KeyEvent.VK_ENTER);*/		
			
		}		
		
		//Using Iterator 
		Iterator<String> ite=myList.iterator();		
		while (ite.hasNext()) {
			String vOutput=ite.next();
			driver.get("https://www.bing.com/");
			driver.findElement(By.name("q")).sendKeys(vOutput);
		}
		
		driver.quit();
	}

}
