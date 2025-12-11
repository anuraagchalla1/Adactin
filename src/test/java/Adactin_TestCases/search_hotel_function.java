package Adactin_TestCases;

import org.testng.annotations.Test;

import Adactin_pageObjects.search_hotel;
//import BaseClass.base_class;

public class search_hotel_function extends loginFunction {
public search_hotel sh;

@Test
public void searchHotel() {
sh = new search_hotel(driver);
sh.setLocation();
System.out.println("is working");
log.info("Location is selected");
sh.setHotel();
log.info("Hotel is selected");
sh.setRoomType();
log.info("Room type is selected");
sh.setnoOfRooms();
log.info("No of rooms are selected");
sh.setcheckIn();
log.info("Check in date entered");
sh.setcheckOut();
log.info("Check out date entered");
sh.setAdults();
log.info("Adults per room selected");
sh.clickSubmit();
log.info("Submitted");
}
}