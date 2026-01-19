import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.devtools.DevTools;
import org.openqa.selenium.devtools.v138.fetch.Fetch;
import org.openqa.selenium.edge.EdgeDriver;

public class NetworkMocking {

	public static void main(String[] args) throws InterruptedException {
		
		EdgeDriver driver = new EdgeDriver();
		DevTools devTools = driver.getDevTools();
		devTools.createSession();
		devTools.send(Fetch.enable(java.util.Optional.empty(), java.util.Optional.empty()));
		devTools.addListener(Fetch.requestPaused(), request ->
		{
			if(request.getRequest().getUrl().contains("shetty"))
			{
				String mockUrl = request.getRequest().getUrl().replace("=shetty", "=BadGuy");
				System.out.println(mockUrl);
				
				devTools.send(Fetch.continueRequest(request.getRequestId(), java.util.Optional.of(mockUrl), java.util.Optional.empty(), 
						java.util.Optional.empty(), java.util.Optional.empty(), java.util.Optional.empty()));
			}
			else
			{
				devTools.send(Fetch.continueRequest(request.getRequestId(), java.util.Optional.of(request.getRequest().getUrl()), java.util.Optional.empty(), 
						java.util.Optional.empty(), java.util.Optional.empty(), java.util.Optional.empty()));
			}
					
		});
		driver.manage().window().maximize();
		driver.get("https://rahulshettyacademy.com/angularAppdemo/");
		driver.findElement(By.cssSelector("button[routerlink='/library']")).click();
		
		//Thread.sleep(3000);
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(3));
		System.out.println(driver.findElement(By.cssSelector("p")).getText());

	}

}
