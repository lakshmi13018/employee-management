
package com.employee.management;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import java.util.ArrayList;

@Controller
public class EmployeeController {

    private ArrayList<Employee> employees = new ArrayList<>();

    // Display all employees
    @GetMapping("/")
    public String home(Model model) {
        model.addAttribute("employees", employees);
        return "index";
    }

    // Show add employee page
    @GetMapping("/add")
    public String addEmployeePage() {
        return "add";
    }

    // Save employee
    @PostMapping("/save")
    public String saveEmployee(@RequestParam int id,
                               @RequestParam String name,
                               @RequestParam String email,
                               @RequestParam String department,
                               @RequestParam double salary) {

        Employee employee = new Employee(
            id, name, email, department, salary
        );

        employees.add(employee);

        return "redirect:/";
    }

    // Delete employee
    @GetMapping("/delete/{id}")
    public String deleteEmployee(@PathVariable int id) {
        employees.removeIf(employee -> employee.getId() == id);
        return "redirect:/";
    }

    // Show edit page
    @GetMapping("/edit/{id}")
    public String editEmployee(@PathVariable int id, Model model) {

        for (Employee employee : employees) {
            if (employee.getId() == id) {
                model.addAttribute("employee", employee);
                return "edit";
            }
        }

        return "redirect:/";
    }

    // Update employee
    @PostMapping("/update")
    public String updateEmployee(@RequestParam int id,
                                 @RequestParam String name,
                                 @RequestParam String email,
                                 @RequestParam String department,
                                 @RequestParam double salary) {

        for (Employee employee : employees) {
            if (employee.getId() == id) {
                employee.setName(name);
                employee.setEmail(email);
                employee.setDepartment(department);
                employee.setSalary(salary);
                break;
            }
        }

        return "redirect:/";
    }
}

