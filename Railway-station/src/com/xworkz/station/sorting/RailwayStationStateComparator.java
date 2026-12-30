package com.xworkz.station.sorting;

import com.xworkz.station.RailwayStation;

import java.util.Comparator;

public class RailwayStationStateComparator implements Comparator<RailwayStation> {

    @Override
    public int compare(RailwayStation o1, RailwayStation o2) {
        return o1.getState().compareTo(o2.getState());
    }
}
