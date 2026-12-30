package com.xworkz.station.sorting;

import com.xworkz.station.AirportDto;

import java.util.Comparator;

public class AirportAddressComparator implements Comparator<AirportDto> {

    @Override
    public int compare(AirportDto o1, AirportDto o2) {
        return o1.getAddress().compareTo(o2.getAddress());
    }
}
