package com.example;

@restController
@requestMapping("/students")
public class studentController {
private final studentRepository repository;
public studentController(studentRepository repository) {  
    this.repository = repository;
}

 @GetMapping("/all")
public Iterable<Student> getAllStudents() {
    return repository.findAll();
}

@PostMapping("/add")
public String addStudent(@RequestBody Student student) {
    repository.save(student);
    return "student saved";
}
@GetMapping("/student/{id}")
public Student getStudentById(@PathVariable String id) {
    return repository.findById(id).orElse(null);
}
@deleteMapping("/delete/{id}")
public String deleteStudentById(@PathVariable String id) {
    repository.deleteById(id);
    return "student deleted";

}
}