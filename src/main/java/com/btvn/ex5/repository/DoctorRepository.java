package com.btvn.ex5.repository;

import com.btvn.ex5.model.Doctor;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Repository
public class DoctorRepository {
    private List<Doctor> doctors = new ArrayList<>();

    public List<Doctor> findAll() { return doctors; }

    public void save(Doctor doctor) { doctors.add(doctor); }

    public Optional<Doctor> findById(String id) {
        return doctors.stream().filter(d -> d.getId().equals(id)).findFirst();
    }

    public Optional<Doctor> findByPhone(String phone) {
        return doctors.stream().filter(d -> d.getPhone().equals(phone)).findFirst();
    }

    public void update(Doctor doctor) {
        for (int i = 0; i < doctors.size(); i++) {
            if (doctors.get(i).getId().equals(doctor.getId())) {
                doctors.set(i, doctor);
                break;
            }
        }
    }
}
