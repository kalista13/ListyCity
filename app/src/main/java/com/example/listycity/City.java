package com.example.listycity;

import androidx.annotation.NonNull;

/**
 * This is a class that defines a City.
 */
public class City implements Comparable<City>{
    private String city;
    private String province;
    City(String city, String province){
        this.city = city;
        this.province = province;
    }
    String getCityName(){
        return this.city;
    }
    String getProvinceName(){
        return this.province;
    }
    //@Override
    //public int compareTo(@NonNull City o){
      //  return this.city.compareTo(o.getCity());
    //}
    /**This method sorts the list of cities
     *
     */

    @Override
    public int compareTo(City city) {
//        City city = (City) o;
        return this.city.compareTo(city.getCityName()); // this.city refers to the city name
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        City city = (City) obj;
        return this.city.equals(city.getCityName()) &&
                this.province.equals(city.getProvinceName());
    }

    @Override
    public int hashCode() {
        return city.hashCode() + province.hashCode();
    }
}

