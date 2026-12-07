package com.xworkz.station.sorting;

import com.xworkz.station.AirportDto;

import java.util.Comparator;

public class AirportNameCompator implements Comparator<AirportDto> {
    @Override
    public int compare(AirportDto o1, AirportDto o2) {
        return o1.getAirportName().compareTo(o2.getAirportName());
    }
}
