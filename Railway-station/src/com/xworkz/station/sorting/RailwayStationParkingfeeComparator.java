package com.xworkz.station.sorting;

import com.xworkz.station.RailwayStation;

import java.util.Comparator;

public class RailwayStationParkingfeeComparator implements Comparator<RailwayStation> {


    @Override
    public int compare(RailwayStation o1, RailwayStation o2) {
        return(int)  (o1.getParkingPrice()-o2.getParkingPrice());
    }
}
