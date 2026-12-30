package com.xworkz.fortis.doctor;

import java.util.Arrays;
import java.util.List;

import lombok.*;

@ToString
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter

public class Doctor {

    private int doctorId;
    private String doctorName;
    private String designation;
    private List<String> specialization;
    private String experience;
    private int fee;



   }