package se.iths.felix.dblab3del2;

import jakarta.transaction.Transactional;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import se.iths.felix.dblab3del2.model.Person;
import se.iths.felix.dblab3del2.model.Task;
import se.iths.felix.dblab3del2.repository.PersonRepository;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

@SpringBootApplication
public class DbLab3Del2Application implements CommandLineRunner {
    private final PersonRepository personRepository;

    public DbLab3Del2Application(PersonRepository personRepository) {
        this.personRepository = personRepository;
    }

    public static void main(String[] args) {
        SpringApplication.run(DbLab3Del2Application.class, args);
    }

    @Override
    public void run(String... args) throws Exception {
        boolean running = true;
        while (running) {
            String choice = IO.readln("""
                    
                    What do you want to do?
                    
                    1. Get all people
                    2. Get person by id
                    3. Save a new Person
                    4. Save a new Task
                    5. Delete person
                    6. Quit
                    
                    """);
            switch (choice) {
                case "1":
                    printPeopleList();
                    break;

                case"2":
                    getPersonById();
                    break;

                case "3":
                    saveNewPerson();
                    break;

                case"4":
                    saveNewTask();
                    break;

                case"5":
                    deletePerson();
                    break;

                case "6":
                    running = false;
                    break;
                default:
                    IO.println("Couldn't confirm request");
            }
        }
    }

    private void getPersonById(){
        Integer id = Integer.parseInt(IO.readln("Input person ID"));
        Person person = personRepository.findById(id).orElseThrow();
        IO.println(person.toString());
        for(Task t : person.getTasks()){
            IO.println(t.toString());
        }
    }

    private void deletePerson(){
        printPeopleList();
        Integer id = Integer.parseInt(IO.readln("Input person id"));
        Person person = personRepository.findById(id).orElseThrow();
        personRepository.delete(person);
    }

    private List<Person> getAllPersons() {
        return personRepository.findAll();
    }

    private void printPeopleList() {
        List<Person> people = getAllPersons();
        for (Person p : people) {
            IO.println(p.toString());
        }
    }

    public void savePesron(String firstName, String lastName, LocalDate dob, double income) {
        Person person = new Person(firstName,lastName,dob
        ,income);

        personRepository.save(person);
    }

    public void saveNewPerson() {

        String firstName = IO.readln("Input first name");
        String lastName = IO.readln("Input last name");
        LocalDate dob = LocalDate.parse(IO.readln("Input date of birth"));
        int income = Integer.parseInt(IO.readln("Input income"));

        savePesron(firstName, lastName, dob, income);

    }

    public void saveNewTask(){
        Integer id = Integer.parseInt(IO.readln("Input id for person"));
        if(personRepository.findById(id).isEmpty()){
            IO.println("Person with id: " + id + " was not found in database");
        }
        Optional<Person> person = personRepository.findById(id);
        String taskTitle = IO.readln("Input title for task");
        IO.println("Person selected for new task: " + person.get().toString());
        personAddTask(taskTitle,id);
        IO.println("Task saved");
    }

    @Transactional
    public void personAddTask(String taskTitle , Integer id){
        Person person = personRepository.findById(id).orElseThrow();
        Task task = new Task(taskTitle);
        person.addTask(task);
        personRepository.save(person);
    }
}
