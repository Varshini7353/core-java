package com.xworkz.hospital;

import com.xworkz.hospital.doctor.Doctor;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class MapRunner {

    public static void main(String[] args) {


                Map<String ,Integer> map = new HashMap<>();
                map.put("Baba", 1);
                map.put("Babi",2);
                map.put("Varsha",3);
                map.put("Abhi",4);
                map.put("Pavan",5);
                map.put("Sangeetha",6);
                map.put("Sowmya",7);
                map.put("Pallavi",8);
                map.put("Savitha",9);
                map.put("Soujanya",10);
                map.put("Daksha",11);
                map.put("Harsha",12);
                map.put("Nishanth",13);
                map.put("Sandeep",14);
                map.put("Raghu",15);
                map.put("Yogesh",16);
                map.put("Ruthu",17);
                map.put("Kavya", 18);
                map.put("Ajay", 19);
                map.put("Megha", 20);
                map.put("Rakesh", 21);
                map.put("Nisha", 22);
                map.put("Suresh", 23);
                map.put("Aishwarya", 24);
                map.put("Praveen", 25);
                map.put("Swathi", 26);
                map.put("Naveen", 27);
                map.put("Keerthi", 28);
                map.put("Harish", 29);
                map.put("Sahana", 30);
                map.put("Akash", 31);
                map.put("Bhavana", 32);
                map.put("Darshan", 33);
                map.put("Tejaswini", 34);
                map.put("Ramesh", 35);
                map.put("Shalini", 36);
                map.put("Girish", 37);
                map.put("Pallavi", 38);
                map.put("Vinay", 39);
                map.put("Shreya", 40);
                map.put("Mahesh", 41);
                map.put("Anusha", 42);
                map.put("Chandan", 43);
                map.put("Lakshmi", 44);
                map.put("Suraj", 45);
                map.put("Nandini", 46);
                map.put("Prakash", 47);
                map.put("Sowmya", 48);
                map.put("Mohan", 49);
                map.put("Rakshitha", 50);


                System.out.println(map);
                System.out.println(map.get("Baba"));
                System.out.println(map.get("Mohan"));
                System.out.println("Varsha");
                System.out.println("Nandini");



        Map<Integer, Doctor> map1 = new HashMap<>();

        map1.put(1, new Doctor(3, "Amith Javed", "Chairman", List.of("Surgery", "General Surgery"), "30 years", 20));
        map1.put(2, new Doctor(4, "Ramesh Kumar", "Cardiologist", List.of("Heart Surgery", "ECG"), "15 years", 25));
        map1.put(3, new Doctor(5, "Suresh Rao", "Neurologist", List.of("Brain Surgery", "Neuro"), "12 years", 18));
        map1.put(4, new Doctor(6, "Priya Sharma", "Dermatologist", List.of("Skin Care", "Cosmetology"), "10 years", 15));
        map1.put(5, new Doctor(7, "Kiran Kumar", "Orthopedic", List.of("Bone Surgery", "Joint Care"), "20 years", 22));
        map1.put(6, new Doctor(8, "Sneha Reddy", "Pediatrician", List.of("Child Care", "Vaccination"), "8 years", 12));
        map1.put(7, new Doctor(9, "Arjun Rao", "Dentist", List.of("Root Canal", "Dental Surgery"), "9 years", 14));
        map1.put(8, new Doctor(10, "Divya Shetty", "Gynecologist", List.of("Maternity", "Women's Health"), "16 years", 19));
        map1.put(9, new Doctor(11, "Manoj Kumar", "Surgeon", List.of("General Surgery", "Emergency Surgery"), "18 years", 21));
        map1.put(10, new Doctor(12, "Pooja Nair", "ENT Specialist", List.of("Ear Care", "Nose Care"), "7 years", 11));
        map1.put(11, new Doctor(13, "Rahul Verma", "Ophthalmologist", List.of("Eye Surgery", "Vision Care"), "14 years", 16));
        map1.put(12, new Doctor(14, "Ananya Rao", "Psychiatrist", List.of("Mental Health", "Counselling"), "11 years", 13));
        map1.put(13, new Doctor(15, "Vijay Kumar", "Urologist", List.of("Kidney Care", "Urology Surgery"), "17 years", 20));
        map1.put(14, new Doctor(16, "Deepa Gowda", "Oncologist", List.of("Cancer Care", "Chemotherapy"), "13 years", 17));
        map1.put(15, new Doctor(17, "Naveen Raj", "Radiologist", List.of("MRI", "CT Scan"), "6 years", 10));
        map1.put(16, new Doctor(18, "Kavya S", "Anesthesiologist", List.of("Anesthesia", "Pain Management"), "12 years", 15));
        map1.put(17, new Doctor(19, "Ajay Kumar", "Cardiologist", List.of("Heart Care", "Cardiac Surgery"), "22 years", 24));
        map1.put(18, new Doctor(20, "Megha Rao", "Dentist", List.of("Dental Care", "Braces"), "5 years", 9));
        map1.put(19, new Doctor(21, "Rakesh B", "Neurologist", List.of("Neuro Care", "Brain Surgery"), "19 years", 18));
        map1.put(20, new Doctor(22, "Nisha K", "Pediatrician", List.of("Child Care", "Newborn Care"), "8 years", 12));
        map1.put(21, new Doctor(23, "Sanjay M", "Surgeon", List.of("Plastic Surgery", "General Surgery"), "25 years", 26));
        map1.put(22, new Doctor(24, "Aishwarya P", "Dermatologist", List.of("Skin Treatment", "Laser Treatment"), "7 years", 14));
        map1.put(23, new Doctor(25, "Praveen R", "Orthopedic", List.of("Joint Replacement", "Bone Care"), "16 years", 20));
        map1.put(24, new Doctor(26, "Swathi N", "Gynecologist", List.of("Women's Health", "Maternity"), "10 years", 15));
        map1.put(25, new Doctor(27, "Harish S", "ENT Specialist", List.of("Ear Surgery", "Throat Care"), "9 years", 13));
        map1.put(26, new Doctor(28, "Sahana R", "Ophthalmologist", List.of("Eye Care", "Cataract Surgery"), "14 years", 17));
        map1.put(27, new Doctor(29, "Akash M", "Urologist", List.of("Kidney Care", "Urinary Health"), "11 years", 16));
        map1.put(28, new Doctor(30, "Bhavana K", "Oncologist", List.of("Cancer Treatment", "Radiation"), "20 years", 23));
        map1.put(29, new Doctor(31, "Darshan P", "Radiologist", List.of("X-Ray", "MRI"), "6 years", 10));
        map1.put(30, new Doctor(32, "Tejaswini S", "Psychiatrist", List.of("Counselling", "Mental Health"), "13 years", 15));

        System.out.println("----------------------------------------------");
        //size()
        System.out.println(map.size());
        //isEmpty() returns true if empty
        System.out.println(map1.isEmpty());
        //containsKey()
        System.out.println(map.containsKey(90));
        //containsValue()
        System.out.println(map.containsValue("Varsha"));
        //get
        //put
        //remove
        //putAll
        //clear


       System.out.println(map1);
        System.out.println(map1.get(28));
        System.out.println(map1.get(12));
        System.out.println(map1.get(5));

        java.util.Set<Map.Entry<Integer,Doctor>>entries = map1.entrySet();
        for(Map.Entry<Integer,Doctor>entry:entries){
            System.out.println(entry.getKey());
            System.out.println(entry.getValue());
        }
            }
        }

//basic methods of with example each

