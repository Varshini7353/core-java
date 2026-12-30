package com.xworkz.station;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

@ToString
@Getter
@Setter
@AllArgsConstructor
public class HotelRoomsDto implements Comparable<HotelRoomsDto> {

    private int roomId;
    private  int roomNo;
    private String roomName;
    private double price;
    private String address;


    @Override
    public int compareTo(HotelRoomsDto o) {
        return this.roomId - o.roomId  ;
    }
}
