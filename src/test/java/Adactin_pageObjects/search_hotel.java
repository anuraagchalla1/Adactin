package Adactin_pageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.Select;

public class search_hotel {
	public static WebDriver driver;
	public Select sc;
	public search_hotel(WebDriver dr) {
		this.driver=dr;
		PageFactory.initElements(dr, this);
	}
	@FindBy(id="location")
	WebElement place;
	
	@FindBy(id="hotels")
	WebElement hotel;
	
	@FindBy(id="room_type")
	WebElement type;
	
	@FindBy(id="room_nos")
	WebElement noOfRooms;
	
	@FindBy(id="datepick_in")
	WebElement checkIn;
	
	@FindBy (id="datepick_out")
	WebElement checkOut;
	
	@FindBy(id="adult_room")
	WebElement AdultRoom;
	
	@FindBy(id="Submit")
	WebElement search_button;
	
	public void setLocation() {
		sc= new Select(place);
		sc.selectByIndex(2);
	}
	public void setHotel() {
		sc= new Select(hotel);
		sc.selectByIndex(3);
	}
	public void setRoomType() {
		sc= new Select(type);
		sc.selectByIndex(1);
	}
	public void setnoOfRooms() {
		sc= new Select(noOfRooms);
		sc.selectByIndex(3);
	}
	public void setcheckIn() {
		checkIn.sendKeys("30/11/2025");
	}
	public void setcheckOut() {
		checkIn.sendKeys("01/12/2025");
	}
	public void setAdults() {
		sc= new Select(AdultRoom);
		sc.selectByIndex(1);
	}
	public void clickSubmit() {
		search_button.click();
	}
}

