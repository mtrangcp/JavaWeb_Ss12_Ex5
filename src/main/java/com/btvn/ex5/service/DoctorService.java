package com.btvn.ex5.service;

import com.btvn.ex5.model.Doctor;
import com.btvn.ex5.repository.DoctorRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class DoctorService {
    @Autowired
    private DoctorRepository repository;

    @Value("${app.image.path}")
    private String defaultAvatar;

    private void ensureAvatar(Doctor doctor) {
        if (doctor.getAvatar() == null || doctor.getAvatar().isEmpty()) {
            doctor.setAvatar(defaultAvatar);
        }
    }

    public List<Doctor> getAll() {
        return repository.findAll();
    }

    public void addDoctor(Doctor doctor) {
        ensureAvatar(doctor);
        repository.save(doctor);
    }

    public Doctor getById(String id) {
        return repository.findById(id).orElse(null);
    }

    public Doctor getByPhone(String phone) {
        return repository.findByPhone(phone).orElse(null);
    }

    public void update(Doctor doctor) {
        ensureAvatar(doctor);
        repository.update(doctor);
    }


}
