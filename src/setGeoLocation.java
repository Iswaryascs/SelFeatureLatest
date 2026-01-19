import java.util.HashMap;
import java.util.Map;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.devtools.DevTools;
import org.openqa.selenium.edge.EdgeDriver;

public class setGeoLocation {

	public static void main(String[] args) {
		
		EdgeDriver driver = new EdgeDriver();
		DevTools d = driver.getDevTools();
		d.createSession();
		
		Map<String,Object> map = new HashMap<String,Object>();
		map.put("latitude", 40);
		map.put("longitude", 3);
		map.put("accuracy", 1);
		
	
		driver.executeCdpCommand("Emulation.setGeolocationOverride", map);
		driver.get("https://www.hotstar.com/");
		//driver.findElement(By.name("q")).sendKeys("netflix",Keys.ENTER);
		//driver.findElement(By.className("recaptcha-checkbox-border")).click();
		
		//driver.findElements(By.cssSelector(".GkAmnd")).get(0).click();	)
	}

}
