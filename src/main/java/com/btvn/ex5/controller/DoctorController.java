package com.btvn.ex5.controller;

import com.btvn.ex5.model.Doctor;
import com.btvn.ex5.service.DoctorService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

import java.util.Collections;
import java.util.List;

@Controller
@RequestMapping("/doctors")
public class DoctorController {
    @Autowired
    private DoctorService doctorService;

    @Value("${app.name}")
    private String appName;

    @GetMapping
    public String list(Model model) {
        model.addAttribute("doctors", doctorService.getAll());
        model.addAttribute("appName", appName);
        return "doctor-list";
    }

    @GetMapping("/search")
    public String search(@RequestParam("phone") String phone, Model model) {
        Doctor doctor = doctorService.getByPhone(phone);
        List<Doctor> results = (doctor != null) ? List.of(doctor) : Collections.emptyList();

        model.addAttribute("doctors", results);
        model.addAttribute("appName", appName);
        return "doctor-list";
    }

    @GetMapping("/add")
    public String addForm(Model model) {
        model.addAttribute("doctor", new Doctor());
        return "doctor-form";
    }

    @GetMapping("/edit/{id}")
    public String editForm(@PathVariable("id") String id, Model model) {
        Doctor doctor = doctorService.getById(id);
        model.addAttribute("doctor", doctor);
        return "doctor-form";
    }

    @PostMapping("/save")
    public String save(@Valid @ModelAttribute("doctor") Doctor doctor, BindingResult result) {
        if (result.hasErrors()) return "doctor-form";

        if (doctorService.getById(doctor.getId()) != null) {
            doctorService.update(doctor);
        } else {
            doctorService.addDoctor(doctor);
        }
        return "redirect:/doctors";
    }
}
