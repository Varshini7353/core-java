package com.xworkz.station.sorting;

import com.xworkz.station.HotelRoomsDto;

import java.util.Comparator;

public class HotelAddressComparator implements Comparator<HotelRoomsDto> {


    @Override
    public int compare(HotelRoomsDto o1, HotelRoomsDto o2) {
        return o1.getAddress().compareTo(o2.getAddress());
    }
}
