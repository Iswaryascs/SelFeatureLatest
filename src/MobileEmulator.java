import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.devtools.DevTools;
import org.openqa.selenium.devtools.v138.emulation.Emulation;
import org.openqa.selenium.edge.EdgeDriver;

public class MobileEmulator {

	public static void main(String[] args) {
		
		EdgeDriver driver = new EdgeDriver();
		
		//1.Initialize DevTool Object
		DevTools devTools = driver.getDevTools();
		
		//2.Create Session
		devTools.createSession();
		
		//3.Send Commands to CDP Methods
		devTools.send(Emulation.setDeviceMetricsOverride(600, 1000, 50, true, java.util.Optional.empty(), java.util.Optional.empty(),
				java.util.Optional.empty(), java.util.Optional.empty(), java.util.Optional.empty(),
				java.util.Optional.empty(), java.util.Optional.empty(), java.util.Optional.empty(),
				java.util.Optional.empty(), java.util.Optional.empty()));
		driver.get("https://rahulshettyacademy.com/angularAppdemo/");
		driver.findElement(By.className("navbar-toggler-icon")).click();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(3));
		driver.findElement(By.linkText("Library")).click();
		
		

	}

}
