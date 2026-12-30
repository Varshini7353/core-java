package com.xworkz.fortis.doctor;

import java.util.List;

public interface HospitalRules {

    boolean addDoctor(Doctor doctor);

    void getAllDoctors();

    Doctor getDoctorById(int id);


    boolean updateDoctorFeesByName(int newFees,String doctorName);

    List<String> getSpecilizationbyDoctoryName(String name);
}