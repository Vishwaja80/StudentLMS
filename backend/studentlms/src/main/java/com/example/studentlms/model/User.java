package com.example.studentlms.model;
import jakarta.persistence.*;

@Entity
public class User {
    @Id
@GeneratedValue(strategy = GenerationType.IDENTITY)
private Long id;

private String firstName;

private String lastName;

private String username;

@Column(unique = true)
private String email;

private String password;

private String role;
private String studentId;
private String facultyId;

public Long getId(){return id;}
public void setId(Long id){this.id=id;}

public String getFirstName() { return firstName; }
public void setFirstName(String firstName) { this.firstName = firstName; }

public String getLastName() { return lastName; }
public void setLastName(String lastName) { this.lastName = lastName; }

public String getUsername(){return username;}
public void setUsername(String username){this.username=username;}

public String getEmail() { return email; }
public void setEmail(String email) { this.email = email; }

public String getPassword(){return password;}
public void setPassword(String password){this.password=password;}

public String getRole(){return role;}
public void setRole(String role){this.role=role;}

public String getStudentId() { return studentId; }
public void setStudentId(String studentId) { this.studentId = studentId; }

public String getFacultyId() { return facultyId; }
public void setFacultyId(String facultyId) { this.facultyId = facultyId; }


}
