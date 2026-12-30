package com.xworkz.station;

import lombok.*;


@Getter
@Setter
@ToString
@AllArgsConstructor

public class RailwayStation implements Comparable<RailwayStation>{

    private int stationId;
    private String name;
    private double parkingPrice;
    private String stationLocation;
    private String state;
    private int numberOfPlatforms;


    @Override
    public int compareTo(RailwayStation station) {
        return this.stationId - station.stationId;
    }
}
