package com.example.reactive_student_management;

import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;

import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

@Service 
public class StudentService {
    private final StudentRepository studentRepository;
    private final WebClient webClient=WebClient.create("https://jsonplaceholder.typicode.com");

    public StudentService(StudentRepository studentRepository){
        this.studentRepository=studentRepository;
    }

    public Mono<Student> addStudent(Student student){
        student.setId(null);
        return studentRepository.save(student);

    }
    public Flux<Student> AllStudent(){
        return studentRepository.findAll();
        
    }

    public Mono<Student> StudentById(Integer id){
        return studentRepository.findById(id);
    }

    public Mono<Student> EditStudent(Integer id,Student student){
        return studentRepository.findById(id).flatMap(S->{
            S.setName(student.getName());
            S.setEmail(student.getEmail());
            S.setCourse(student.getCourse());
            return studentRepository.save(S);
        });
    }

    public Mono<Void> deleteStudent(Integer id){
        return studentRepository.deleteById(id);

    }
    
}
