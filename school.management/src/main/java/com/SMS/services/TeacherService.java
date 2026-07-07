package com.SMS.services;

import com.SMS.entities.Teacher;

import java.util.List;

public interface TeacherService {

    Teacher getTeacherById(String id);
    List<Teacher> getAllTeacher();
    Teacher saveTeacher( Teacher teacher);


}
