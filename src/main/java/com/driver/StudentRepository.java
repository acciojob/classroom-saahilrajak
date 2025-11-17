package com.driver;

import java.util.*;

import org.springframework.stereotype.Repository;

@Repository
public class StudentRepository {

    private HashMap<String, Student> studentMap;
    private HashMap<String, Teacher> teacherMap;
    private HashMap<String, List<String>> teacherStudentMapping;

    public StudentRepository(){
        this.studentMap = new HashMap<String, Student>();
        this.teacherMap = new HashMap<String, Teacher>();
        this.teacherStudentMapping = new HashMap<String, List<String>>();
    }

    public void saveStudent(Student student){
          studentMap.put(student.getName(),student);
    }

    public void saveTeacher(Teacher teacher){
          teacherMap.put(teacher.getName(),teacher);
    }

    public void saveStudentTeacherPair(String student, String teacher){
        if(studentMap.containsKey(student) && teacherMap.containsKey(teacher)){
             List<String> studentsList = teacherStudentMapping.getOrDefault(teacher, new ArrayList<>());
             if(!studentsList.contains(student)){
                 studentsList.add(student);
             }
             teacherStudentMapping.put(teacher,studentsList);
        }
    }

    public Student findStudent(String student){
//        if(!student.contains(student)){
//            return new Student();
//        }
        return studentMap.get(student);
    }

    public Teacher findTeacher(String teacher){
        return teacherMap.get(teacher);
    }

    public List<String> findStudentsFromTeacher(String teacher){
        List<String> studentTeacherList = new ArrayList<>();
        studentTeacherList = teacherStudentMapping.getOrDefault(teacher,new ArrayList<>());
        return studentTeacherList;
    }

    public List<String> findAllStudents(){
        List<String> allStudents = new ArrayList<>();
        allStudents.addAll(studentMap.keySet());
        return allStudents;
    }

    public void deleteTeacher(String teacher){
        if(!teacherMap.containsKey(teacher)){
            return;
        }
        if(teacherStudentMapping.containsKey(teacher)){
            List<String> students = teacherStudentMapping.get(teacher);
            for(String student : students){
                studentMap.remove(student);
            }
            teacherStudentMapping.remove(teacher);
        }

        teacherMap.remove(teacher);
    }
    public void deleteAllTeachers(){
        Set<String> studentsToRemove = new HashSet<>();

        for(String teacher : teacherStudentMapping.keySet()){
            studentsToRemove.addAll(teacherStudentMapping.get(teacher));
        }

        for(String student : studentsToRemove){
            studentMap.remove(student);
        }

        teacherMap.clear();
        teacherStudentMapping.clear();
    }
}