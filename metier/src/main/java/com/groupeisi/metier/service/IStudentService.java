package com.groupeisi.metier.service;

import com.groupeisi.common.dto.Student;

import java.util.List;

public interface IStudentService {
    Student save(Student student);
    Student get(String matricule);
    List<Student> getAll();
}
