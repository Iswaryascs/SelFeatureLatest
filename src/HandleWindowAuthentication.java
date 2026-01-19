import org.openqa.selenium.By;
import org.openqa.selenium.edge.EdgeDriver;

public class HandleWindowAuthentication {

	public static void main(String[] args) {


		EdgeDriver driver = new EdgeDriver();
		driver.get("https://admin:admin@the-internet.herokuapp.com/");
		driver.findElement(By.linkText("Basic Auth")).click();
		
	}

}
