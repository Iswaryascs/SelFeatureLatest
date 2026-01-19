import org.openqa.selenium.By;
import org.openqa.selenium.devtools.DevTools;
import org.openqa.selenium.devtools.v138.network.Network;
import org.openqa.selenium.devtools.v138.network.model.Request;
import org.openqa.selenium.devtools.v138.network.model.Response;
import org.openqa.selenium.edge.EdgeDriver;

public class NetworkLogActivity {

	public static void main(String[] args) {
		
		EdgeDriver driver = new EdgeDriver();
		DevTools d = driver.getDevTools();
		d.createSession();
		
		d.send(Network.enable(java.util.Optional.empty(), java.util.Optional.empty(), java.util.Optional.empty(),
				java.util.Optional.empty()));
		
		d.addListener(Network.requestWillBeSent(), request ->
		{
			Request req = request.getRequest();
			System.out.println( req.getUrl());
			//System.out.println(req.getHeaders());
		});
		
		d.addListener(Network.responseReceived(), response ->
		{
			Response res = response.getResponse();
			if(res.getStatus().toString().startsWith("4"))
			{
				System.out.println(res.getStatus()+" is failing with status code"+res.getStatus());
			}
		});
		driver.manage().window().maximize();
		driver.get("https://rahulshettyacademy.com/angularAppdemo/");
		driver.findElement(By.cssSelector("button[routerlink='/library']")).click();
	}
	
	

}
