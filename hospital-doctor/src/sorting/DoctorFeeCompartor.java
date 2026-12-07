package sorting;

import com.xworkz.hospital.doctor.Doctor;

import java.util.Comparator;

public class DoctorFeeCompartor implements Comparator<Doctor> {

    @Override
    public int compare(Doctor o1, Doctor o2) {
        return o1.getFee() - o2.getFee();
    }
}
