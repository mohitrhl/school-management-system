package com.SMS.controller;

import com.SMS.entities.Teacher;
import com.SMS.services.TeacherService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("api/v1/teachers")
@RequiredArgsConstructor
public class TeacherController {

    private final TeacherService teacherService;

    @GetMapping
    public List<Teacher> getAllTeacher(){
        return teacherService.getAllTeacher();
    }

    @GetMapping
    public Teacher getTeacherById(@PathVariable String id){
        return teacherService.getTeacherById(id);
    }

    @PostMapping
    public Teacher createTeachers(@RequestBody Teacher teacher){
        return teacherService.saveTeacher(teacher);
    }
}
