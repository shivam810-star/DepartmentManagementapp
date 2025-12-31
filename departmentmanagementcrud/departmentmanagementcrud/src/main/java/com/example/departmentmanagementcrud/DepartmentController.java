package com.example.departmentmanagementcrud;


import org.springframework.web.bind.annotation.*;

import java.util.List;

@CrossOrigin(origins = "*")
@RestController
@RequestMapping("/departments")
public class DepartmentController {

    private final DepartmentRepository repo;

    public DepartmentController(DepartmentRepository repo) {
        this.repo = repo;
    }

    // GET all departments
    @GetMapping
    public List<Department> getAllDepartments() {
        return repo.findAll();
    }

    // POST add department
    @PostMapping
    public String addDepartment(@RequestBody Department department) {
        repo.save(department);
        return "Department added successfully";
    }

    // DELETE department
    @DeleteMapping("/{id}")
    public String deleteDepartment(@PathVariable int id) {
        if (repo.existsById(id)) {
            repo.deleteById(id);
            return "Department deleted successfully";
        }
        return "Department not found";
    }

    // PUT update department
    @PutMapping("/{id}")
    public String updateDepartment(@PathVariable int id,
                                   @RequestBody Department updatedDepartment) {

        return repo.findById(id)
                .map(dept -> {
                    dept.setDepartmentCode(updatedDepartment.getDepartmentCode());
                    dept.setDepartmentName(updatedDepartment.getDepartmentName());
                    repo.save(dept);
                    return "Department updated successfully";
                })
                .orElse("Department not found");
    }
}
