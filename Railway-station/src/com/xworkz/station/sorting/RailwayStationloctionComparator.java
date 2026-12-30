package com.xworkz.station.sorting;

import com.xworkz.station.RailwayStation;

import java.util.Comparator;

public class RailwayStationloctionComparator implements Comparator<RailwayStation> {

    @Override
    public int compare(RailwayStation o1, RailwayStation o2) {
        return o1.getStationLocation().compareTo(o2.getStationLocation());
    }
}
