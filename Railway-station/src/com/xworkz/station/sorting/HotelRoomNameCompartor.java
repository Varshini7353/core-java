package com.xworkz.station.sorting;

import com.xworkz.station.HotelRoomsDto;

import java.util.Comparator;

public class HotelRoomNameCompartor implements Comparator<HotelRoomsDto> {
    @Override
    public int compare(HotelRoomsDto o1, HotelRoomsDto o2) {
        return o1.getRoomName().compareTo(o2.getRoomName());
    }
}
