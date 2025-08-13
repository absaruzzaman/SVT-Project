// Employee.java
package employee.management.system;

public class Employee {
    private String name, fname, dob, salary, address, phone, email, education, designation, empId;

    public Employee(String name, String fname, String dob, String salary, String address,
                    String phone, String email, String education, String designation, String empId) {
        this.name = name;
        this.fname = fname;
        this.dob = dob;
        this.salary = salary;
        this.address = address;
        this.phone = phone;
        this.email = email;
        this.education = education;
        this.designation = designation;
        this.empId = empId;
    }

    // Getters
    public String getName() { return name; }
    public String getFname() { return fname; }
    public String getDob() { return dob; }
    public String getSalary() { return salary; }
    public String getAddress() { return address; }
    public String getPhone() { return phone; }
    public String getEmail() { return email; }
    public String getEducation() { return education; }
    public String getDesignation() { return designation; }
    public String getEmpId() { return empId; }
}
