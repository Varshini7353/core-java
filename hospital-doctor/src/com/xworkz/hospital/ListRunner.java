package com.xworkz.hospital;

import com.xworkz.hospital.doctor.Doctor;
import sorting.DoctorDesignationComparator;
import sorting.DoctorFeeCompartor;
import sorting.DoctorNameComparator;
import sorting.DoctorexperienceComparator;

import java.security.Principal;
import java.util.*;

public class ListRunner {


        public static void main(String[] args) {


            List<Doctor> doctors = new LinkedList<>();

            doctors.add(new Doctor(3, "Amith javed","Chairman",List.of("Surgery","Genral Surgery"),"30 years",20));
            doctors.add(new Doctor(2,"Dr.Mohan keshavamurthy", "Principal Director Urology", List.of("Organ Transplant,Kidney Transplant"),"37 years", 1800));
            doctors.add(new Doctor(1,"Dr.Narayan Hulse", "Principal Director Orthopaedics",List.of("Orthopedics","Orthopedics and joint Replacement"),"25 years",1100 ));
            doctors.add(new Doctor(12,"Dr.Ramachandra C", "Principal director Surgical Oncology", List.of("Oncology","Surgical Oncology", "Robotic Surgery"),"38 years",1800));
            doctors.add(new Doctor(5,"Dr Muruli R Chakravarthy","Senior Director Anaesthesia", List.of("Support specialities","Anaesthesia"),"34 years",900  ));
            doctors.add(new Doctor(10,"Dr Amith Kulkarni", "Director Nuerology",List.of("Neurology"),"20 years", 1200));
            doctors.add(new Doctor(7,"Dr. Deshpande Vasudevarao Rajakumar","Director Neuro surgery",List.of("Neurosurgery"),"31 years",1200));
            doctors.add(new Doctor(8,"Dr Garud Suresh Chandan","Director Critical care", List.of("Support Specialities"),"23 years",1150));
            doctors.add(new Doctor(6,"Dr.Jayaprakash Shenthar","Director cardiology",List.of("Cardiac Science"),"36 Years",1150));
            doctors.add(new Doctor(9,"Dr.Krishna Chaitanya N", "Director Neurosurgery",List.of("Neurosurgery"),"16 years",850));
            doctors.add(new Doctor(11,"Dr.Rajpal Singh R L","Director Cardiology",List.of("Cardiac Sciences"),"26 years",1200 ));
            doctors.add(new Doctor(4,"Dr.Ravindra B S","Director and Hod Gastroenterology",List.of("Gastroenterology and Hepatobiliary Sciences"),"20 years",1200));



           // doctors.get(16);
            //System.out.println(doctors);

            for(Doctor doctor:doctors) {

                System.out.println(doctor);
            }

            System.out.println("Sorting based on id");

            Collections.sort(doctors);
            for(Doctor doctor:doctors){
                System.out.println(doctor);
            }

            System.out.println("Sorting based on name");

            Collections.sort(doctors, new DoctorNameComparator());
            for(Doctor doctor : doctors){
                System.out.println(doctor);
            }

            System.out.println("Sorting based on designation");

            Collections.sort(doctors, new DoctorDesignationComparator());
            for(Doctor doctor : doctors){
                System.out.println(doctor);
            }

            System.out.println("Sorting based on fee");

            Collections.sort(doctors , new DoctorexperienceComparator());
            for(Doctor doctor : doctors){
                System.out.println(doctor);
            }

            System.out.println("Sorting based on fee");

            Collections.sort(doctors, new DoctorFeeCompartor());
            for (Doctor doctor : doctors){
                System.out.println(doctor);
            }





        }
    }

