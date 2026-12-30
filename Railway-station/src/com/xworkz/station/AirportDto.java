package com.xworkz.station;

import lombok.*;

@Getter
@Setter
@ToString
@AllArgsConstructor

public class AirportDto implements Comparable<AirportDto>{

    private int id;
    private String airportName;
    private String address;
    private int noOfTerminals;


    @Override
    public int compareTo(AirportDto airportDto) {
        return this.id - airportDto.id;
    }
}
