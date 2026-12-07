package com.xworkz.fortis;

import com.xworkz.fortis.doctor.Doctor;

import java.util.ArrayList;
import java.util.List;

public class ListRunner {

    public static void main(String[] args) {

        List<Doctor> doctors = new ArrayList<>();

        doctors.add(new Doctor(1, "Amith javed","Chairman",List.of("Surgery","Genral Surgery"),"30 years",20));

        System.out.println(doctors);
    }
}
