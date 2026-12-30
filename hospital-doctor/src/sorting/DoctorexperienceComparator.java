package sorting;

import com.xworkz.hospital.doctor.Doctor;

import java.util.Comparator;

public class DoctorexperienceComparator implements Comparator<Doctor> {
    @Override
    public int compare(Doctor o1, Doctor o2) {
        return o1.getExperience().compareTo(o2.getExperience());
    }
}
