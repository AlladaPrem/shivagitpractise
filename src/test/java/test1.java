

import com.microsoft.playwright.Browser;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.Playwright;

public class test1 {
	public static void main(String[] args) {
		Playwright playwright = Playwright.create();

		Browser browser = playwright.chromium().launch();

		Page page = browser.newPage();
		page.navigate("file:///C:/Users/allad/OneDrive/Desktop/prem.html");
		page.fill("xpath=//*[@id='username']","premchand");
		System.out.println("prem");
		

	}

}
