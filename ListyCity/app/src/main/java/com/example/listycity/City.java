package com.example.listycity;

/**
 * This class defines a City with a name and province. It provides methods to retrieve the city
 * name and province name.
 *
 * @author Spencer Bussiere
 */
public class City implements Comparable<City>{
    private String city;
    private String province;

    /**
     * Constructs a City object with the specified city name and province name.
     *
     * @param city The name of the city.
     * @param province The name of the province.
     */
    public City(String city, String province) {
        this.city = city;
        this.province = province;
    }

    /**
     * Returns the name of the city.
     *
     * @return The city name
     */
    public String getCityName() {
        return this.city;
    }

    /**
     * Returns the name of the province.
     *
     * @return The province name
     */
    public String getProvince() {
        return this.province;
    }

    @Override
    public int compareTo(City o) {
        return this.city.compareTo(o.getCityName()); // this.city refers to the city name
    }
}
