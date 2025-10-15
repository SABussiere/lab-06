package com.example.listycity;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class CityListTest {

    private CityList mockCityList() {
        CityList cityList = new CityList();
        cityList.add(mockCity());

        return cityList;
    }

    private City mockCity() {
        return new City("Edmonton", "Alberta");
    }

    @Test
    public void testAdd() {
        CityList cityList = mockCityList();
        assertEquals(1, cityList.getCities().size());
        City city = new City("Regina", "Saskatchewan");
        cityList.add(city);
        assertEquals(2, cityList.getCities().size());
        assertTrue(cityList.getCities().contains(city));
    }

    @Test
    public void testAddException() {
        CityList cityList = mockCityList();
        City city = new City("Yellowknife", "Northwest Territories");
        cityList.add(city);
        assertThrows(IllegalArgumentException.class, () -> {
            cityList.add(city);
        });
    }

    @Test
    public void testGetCities() {
        CityList cityList = mockCityList();
        // This line checks if the first city in the cityList (retrieved by cityList.getCities().get(0))
        // is the same as the city returned by mockCity()
        assertEquals(0, mockCity().compareTo(cityList.getCities().get(0)));

        // This pushes down the original city
        City city = new City("Charlottetown", "Prince Edward Island");
        cityList.add(city);

        // Now the original city should be at position 1
        assertEquals(0, city.compareTo(cityList.getCities().get(0)));
        assertEquals(0, mockCity().compareTo(cityList.getCities().get(1)));
    }

    @Test
    public void testHasCity() {
        CityList cityList = mockCityList();

        // Default City
        City city = cityList.getCities().get(0);

        // City not within the list
        City newCity = new City("Vancouver", "British Columbia");

        // Checks if the default city is in the cityList
        assertTrue(cityList.hasCity(city));

        // Checks if the city that is not supposed to be in the list is indeed not there
        assertFalse(cityList.hasCity(newCity));
    }

    @Test
    public void testDelete() {
        CityList cityList = mockCityList();

        // Confirm cityList only contains the default city
        assertEquals(1, cityList.getCities().size());

        // Default city
        City city = cityList.getCities().get(0);

        // Remove the default city from the list
        cityList.delete(city);

        // Check if the default city was actually removed
        assertEquals(0, cityList.getCities().size());
    }

    @Test
    public void testDeleteException() {
        CityList cityList = mockCityList();

        // New city not within the list
        City city = new City("Airdrie", "Alberta");

        // Check to see if the exception throws when giving a city that is not in the list
        assertThrows(IllegalArgumentException.class, () -> {
            cityList.delete(city);
        });
    }

    @Test
    public void testCountCities() {
        CityList cityList = mockCityList();

        // Checks if the size it returns is 1
        assertEquals(1, cityList.countCities());

        // Creating new cities to expand the size of the list
        City city = new City("Toronto", "Ontario");
        City otherCity = new City("Calgary", "Alberta");
        cityList.add(city);
        cityList.add(otherCity);

        // Checks if the size it returns is 3
        assertEquals(3, cityList.countCities());
    }
}
