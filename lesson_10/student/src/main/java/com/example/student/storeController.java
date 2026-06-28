package com.example.student;
@requestMapping("/store")
public class storeController {
private final storeRepository repository;
public storeController(storeRepository repository) {  
    this.repository = repository;
@GetMapping("/all")
public Iterable<store> getAllItems() {
    return repository.findAll();
}
@PostMapping("/add")
public String addItem(@RequestBody store item) {
    repository.save(item);
    return "item saved";
}
@GetMapping("/item/{code}")
public store getItemByCode(@PathVariable String code) {
    return repository.findById(code).orElse(null);}

    @deleteMapping("/delete/{code}")
public void deleteItemByCode(@PathVariable String code) {
    repository.deleteById(code);
}
@updateMapping("/update/{code}")
public String updateItemByCode(@PathVariable String code, @RequestBody store item) {
    if (repository.existsById(code)) {
        repository.save(item);
        return "item updated";
    } else {
        return "item not found";
    }
}