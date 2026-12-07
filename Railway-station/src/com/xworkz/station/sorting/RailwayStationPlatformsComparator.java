package com.xworkz.station.sorting;

import com.xworkz.station.RailwayStation;

import java.util.Comparator;

public class RailwayStationPlatformsComparator implements Comparator<RailwayStation> {
    @Override
    public int compare(RailwayStation o1, RailwayStation o2) {
        return o1.getNumberOfPlatforms()- o2.getNumberOfPlatforms();
    }
}
