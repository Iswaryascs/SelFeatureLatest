import java.io.IOException;
import java.awt.*;
import java.awt.datatransfer.StringSelection;
import java.awt.event.KeyEvent;

import org.openqa.selenium.By;
import org.openqa.selenium.edge.EdgeDriver;

public class FileUploadAutoIT {

	@SuppressWarnings("deprecation")
	public static void main(String[] args) throws IOException, InterruptedException, AWTException {
		// TODO Auto-generated method stub

		EdgeDriver driver = new EdgeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.adobe.com/in/acrobat/online/pdf-to-jpg.html");
		Thread.sleep(3000);
		driver.findElement(By.cssSelector("[class*='verb-cta-label']")).click();
		//driver.findElement(By.id("file-upload")).sendKeys("C:\\\\Users\\\\i.chandra.sekar\\\\Documents\\\\FileUploadScript.exe");
		Thread.sleep(7000);
		//To call exec file
		//Runtime.getRuntime().exec("C:\\Users\\i.chandra.sekar\\Documents\\FileUploadScript.exe");
		//driver.findElement(By.xpath("//input[@id='file-submit']")).click();
		// Use the Robot class to handle the dialog

        Robot robot = new Robot();

        String filePath = "C:\\Users\\i.chandra.sekar\\OneDrive - Accenture\\CIO Skill\\Reverse KT preparation.pdf";



        // Copy the file path to the clipboard

        StringSelection selection = new StringSelection(filePath);

        Toolkit.getDefaultToolkit().getSystemClipboard().setContents(selection, null);



        // Paste the file path

        robot.keyPress(KeyEvent.VK_CONTROL);

        robot.keyPress(KeyEvent.VK_V);

        robot.keyRelease(KeyEvent.VK_V);

        robot.keyRelease(KeyEvent.VK_CONTROL);



        // Press Enter to upload the file

        robot.keyPress(KeyEvent.VK_ENTER);

        robot.keyRelease(KeyEvent.VK_ENTER);


	}

}
