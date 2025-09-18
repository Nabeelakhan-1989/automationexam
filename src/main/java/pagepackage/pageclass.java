package pagepackage;

import java.net.HttpURLConnection;
import java.net.URI;
import java.util.ArrayList;
import java.util.List;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class pageclass {
	WebDriver driver;
	 @FindBy(xpath = "/html/body/div[1]/header/div[2]/div/div/div/div/div/div[1]/a/img")  
	 WebElement logo;  
	 @FindBy(xpath="//*[@id=\"launchevent\"]/div/div/div[1]/button")
	    WebElement cl;
	 @FindBy(tagName = "a") List<WebElement> allLinks;
	 @FindBy(xpath = "/html/body/div[1]/header/div[2]/div/div/div/div/div/div[3]/nav/div/ul/li[3]/a") 
	 WebElement course;
	 @FindBy(xpath = "/html/body/div[1]/header/div[2]/div/div/div/div/div/div[3]/nav/div/ul/li[4]/a") 
	 WebElement aboutus;
	
	@FindBy(xpath="//*[@id=\"menu-item-82\"]/a")
	WebElement ourprofile;

	@FindBy(linkText="Careers")
	WebElement career;
	
	
	 public pageclass(WebDriver driver) 
	    {
	        this.driver = driver;
	        PageFactory.initElements(driver, this);
	    }
	  public void LogoPresent() 
	    {
	        boolean l = logo.isDisplayed();
	        System.out.println(l ? "Logo is present on the page" : "Logo is NOT present on the page");      
	       
	    }
	  public void closewindow()
		{
			cl.click();
		}

	    public void BrokenLinks() 
	    {
	    	System.out.println("all the link present on that page is: "+allLinks.size());
	        for (WebElement link : allLinks) 
	        {
	        	
	            String url = link.getDomAttribute("href");
	           
	        
	            if (url != null && !url.isEmpty()) 
	            {
	                try 
	                {
	                	java.net.URI ob= URI(url);
	                	HttpURLConnection con = (HttpURLConnection) ob.toURL().openConnection();
	                    if (con.getResponseCode() == 400) 
	                    {
	                        System.out.println("Broken link is present: " + url);
	                    } 
	                    else
	                    {
	                        System.out.println("Working link: " + url);
	                    }
	               
	                }
	                catch (Exception e) 
	                {
	                    System.out.println("checked links: " + url);
	                    
	                }
	            }
	        }
	    
	        System.out.println("Broken link checked.");                                  
	    }

	  
	    private java.net.URI URI(String url) {
			
			return null;
		}


	  
	    public void clickfindcourse()
	    {
	    	course.click();
	    	System.out.println("find course clicked");
	    }

	    public void verifytitle()
	    {
	    	ArrayList<String>windowdetails=new ArrayList<String>(driver.getWindowHandles());
	    	driver.switchTo().window(windowdetails.get(1));
	    	System.out.println("The title of next tab is :"+driver.getTitle());
	    
	    }
	    public void closeandback()
	    {
	    	ArrayList<String>windowdetails=new ArrayList<String>(driver.getWindowHandles());
	    	driver.close();
	    	driver.switchTo().window(windowdetails.get(0));
	    	System.out.println("Back to main page");
	    	System.out.println("The title of main page is:"+driver.getTitle());
	    }
	    public void mouseaboutus()
	    {
	    	
	    	Actions act=new Actions(driver);
	    	act.moveToElement(aboutus).perform();
	    	System.out.println("mouse hover to 'About Us'");
	    	ourprofile.click();
	    	System.out.println("Our profile clicked");
	    	
	    }
	    public void scroolandclickcareer()
	    {
	    	
			        JavascriptExecutor js = (JavascriptExecutor) driver;
			        js.executeScript("window.scrollTo(0, document.body.scrollHeight)");
			        System.out.println("Scroll Down to bottom Area");
			        career.click();
			        System.out.println("'Careers' link clicked successfully.");                    
			    }
	    }

