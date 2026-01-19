import java.time.Duration;
import java.util.HashMap;
import java.util.Map;

import org.openqa.selenium.By;
import org.openqa.selenium.devtools.DevTools;
import org.openqa.selenium.edge.EdgeDriver;

public class CdpCommandTest {

	public static void main(String[] args) {
		
		EdgeDriver driver = new EdgeDriver();
		
		DevTools d = driver.getDevTools();
		d.createSession();
		
		Map map = new HashMap();
		map.put("width", 600);
		map.put("height", 1000);
		map.put("deviceScaleFactor", 50);
		map.put("mobile", true);
		driver.executeCdpCommand("Emulation.setDeviceMetricsOverride",map );
		
		driver.get("https://rahulshettyacademy.com/angularAppdemo/");
		driver.findElement(By.className("navbar-toggler-icon")).click();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(3));
		driver.findElement(By.linkText("Library")).click();

	}

}
