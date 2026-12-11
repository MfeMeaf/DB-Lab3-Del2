package se.iths.felix.dblab3del2.model;

import jakarta.persistence.*;

import java.util.Optional;

@Entity
//@Table(name = "Task")
public class Task {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column( nullable = false, length = 250)
    private String title;

    @ManyToOne
    private Person person;

    public Task(){}

    public Task(String title){
        this.title = title;
    }

    public String getTitle(){
        return this.title;
    }

    public void setPerson(Person person){
        this.person = person;
    }

    public String toString(){
        return "Id: " + id + " | Title: " + title;
    }
}
