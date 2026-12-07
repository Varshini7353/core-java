package com.xworkz.station;

import com.xworkz.station.sorting.*;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Runner {

    public static void main(String[] args) {

        List<RailwayStation> station = new ArrayList<>();

        station.add(new RailwayStation(1, "Tumkur Railway station", 600.00, "Tumkur", "Karnataka", 6));
        station.add(new RailwayStation(2, "Mysuru junction", 320.00, "Mysuru", "Karnataka", 8));
        station.add(new RailwayStation(3, "Hydrebad railway station", 400.00, "Hydrebad", "Andhra pradesh", 10));
        station.add(new RailwayStation(4, "Bangalore railway station", 900.00, "Banglore", "Karnataka", 12));
        station.add(new RailwayStation(5, "Chennai railway station", 800.00, "Chennai", "Tamil nadu", 13));

        for (RailwayStation stations : station) {
            System.out.println(stations);
        }

        System.out.println("Sorting based on id");
        Collections.sort(station);
        for (RailwayStation stations : station) {
            System.out.println(stations);
        }

        System.out.println("Sorting based on name");
        Collections.sort(station, new RailwayStationNameComparator());
        for (RailwayStation stations : station) {
            System.out.println(stations);
        }

        System.out.println("Sorting based on Parkingprice");
        Collections.sort(station, new RailwayStationParkingfeeComparator());
        for (RailwayStation stations : station) {
            System.out.println(stations);
        }

        System.out.println("Sorting based on station location");
        Collections.sort(station, new RailwayStationloctionComparator());
        for (RailwayStation stations : station) {
            System.out.println(stations);
        }

        System.out.println("Sorting based on state");
        Collections.sort(station, new RailwayStationStateComparator());
        for (RailwayStation stations : station) {
            System.out.println(stations);
        }

        System.out.println("Sorting base on no of platforms");
        Collections.sort(station, new RailwayStationPlatformsComparator());
        for (RailwayStation stations : station) {
            System.out.println(stations);
        }

        System.out.println("------------------------------------------------------------------------");


        List<AirportDto> airportDtos = new ArrayList<>();

        airportDtos.add(new AirportDto(1, "kempegowda International airport", "Banglore", 6));
        airportDtos.add(new AirportDto(2,"Chennai International airport","Chennai", 9));
        airportDtos.add(new AirportDto(3, "Indira Gandhi International Airport","Delhi",12));
        airportDtos.add(new AirportDto(4 ,"Rajiv Gandhi International airport","Hydrebad",10));

        for(AirportDto airportDto : airportDtos){
            System.out.println(airportDto);
        }

        System.out.println("Sorting based on id");
        Collections.sort(airportDtos);
        for (AirportDto airportDto : airportDtos){
            System.out.println(airportDto);
        }

        System.out.println("Sorting based on name");
        Collections.sort(airportDtos,new AirportNameCompator());
        for(AirportDto airportDto : airportDtos){
            System.out.println(airportDto);
        }

        System.out.println("Sorting based on address");
        Collections.sort(airportDtos,new AirportAddressComparator());
        for(AirportDto airportDto : airportDtos){
            System.out.println(airportDto);
        }

        System.out.println("Sorting based on number of platforms");
        Collections.sort(airportDtos, new AirportTerminalsCompartor());
        for(AirportDto airportDto : airportDtos){
            System.out.println(airportDto);
        }




    }
}