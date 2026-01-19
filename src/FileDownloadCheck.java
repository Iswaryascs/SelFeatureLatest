import java.io.File;
import java.util.HashMap;

import org.openqa.selenium.By;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.edge.EdgeOptions;

public class FileDownloadCheck {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		String downloadPath = System.getProperty("user.dir");
		
		HashMap<String, Object> edgePrefs = new HashMap<String, Object>();
		edgePrefs.put("profile.default_content_settings.popups", 0);
		edgePrefs.put("download.default_directory", downloadPath);
		
		EdgeOptions options = new EdgeOptions();
		options.setExperimentalOption("prefs", edgePrefs);
        EdgeDriver driver = new EdgeDriver(options);

        driver.manage().window().maximize();
        driver.get("https://rahulshettyacademy.com/upload-download-test/index.html");
        Thread.sleep(3000);
        driver.findElement(By.xpath("//button[@id='downloadButton']")).click();
        Thread.sleep(5000);

        File f=new File(downloadPath+"/download.xlsx");

        if(f.exists())
        {
        	System.out.println("File Found");
			
			  if(f.delete()); { System.out.println("File Deleted"); }
        }
	}

}
