package com.xworkz.station.sorting;

import com.xworkz.station.HotelRoomsDto;

import java.util.Comparator;

public class HotelRoomPriceComparator implements Comparator<HotelRoomsDto> {

    @Override
    public int compare(HotelRoomsDto o1, HotelRoomsDto o2) {
        return (int) (o1.getPrice()-o2.getPrice());
    }
}
