package com.xworkz.hospital.doctor;

import lombok.*;

import java.util.Comparator;
import java.util.List;

@Getter
@Setter
@ToString
@AllArgsConstructor
@NoArgsConstructor

public class Doctor implements Comparable<Doctor> {

        private int doctorId;
        private String doctorName;
        private String designation;
        private List<String> specialization;
        private String experience;
        private int fee;



    @Override
    public int compareTo(Doctor doctor) {

        return this.doctorId - doctor.doctorId;
    }
}
