package se.iths.felix.dblab3del2.model;

import jakarta.persistence.*;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Entity
public class Person {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(nullable = false, length = 60)
    private String firstName;

    @Column(nullable = false, length = 60)
    private String lastName;

    @Column(nullable = false, length = 60)
    private LocalDate dob;

    @Column(nullable = false, length = 60)
    private double income;

    @OneToMany(mappedBy = "person", fetch = FetchType.EAGER, cascade = CascadeType.ALL)
    private List<Task> tasks;

    public Person() {

    }

    public Person(String firstName, String lastName, LocalDate dob, double income) {
        this.firstName = firstName;
        this.lastName = lastName;
        this.dob = dob;
        this.income = income;
        tasks = new ArrayList<>();
    }

    public String getFirstName() {
        return firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public LocalDate getDob() {
        return dob;
    }

    public double getIncome() {
        return income;
    }

    public List<Task> getTasks(){
        return tasks;
    }

    public void addTask(Task task){
        tasks.add(task);
        task.setPerson(this);
    }

    @Override
    public String toString() {
        return id + " " + firstName + " " + lastName + " " + dob;
    }
}
