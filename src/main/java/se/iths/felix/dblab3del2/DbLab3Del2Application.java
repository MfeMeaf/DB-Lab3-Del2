package se.iths.felix.dblab3del2;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import se.iths.felix.dblab3del2.model.Person;
import se.iths.felix.dblab3del2.repository.PersonRepository;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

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
                    2. Save a new person
                    3. Quit
                    
                    """);
            switch (choice) {
                case "1", "get":
                    printPeopleList();
                    break;

                case "2", "save":
                    saveNewPerson();
                    break;

                case "3", "quit":
                    running = false;
                    break;
                default:
                    IO.println("Couldn't confirm request");
            }
        }
    }

    private static List<Person> getAllPersons() {
        List<Person> people = new ArrayList<>();

        return people;
    }

    private static void printPeopleList() {
        List<Person> people = getAllPersons();
        for (Person p : people) {
            IO.println(p.toString());
        }
    }

    public static int savePesron(String firstName, String lastName, LocalDate dob, double income) {
        int rows = 0;

        String sql = """
                Insert INTO people 
                (first_name, last_name, dob,income)
                VALUES(?,?,?,?)
                """;

        try (Connection conn = DatabaseManager.getInstance().getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, firstName);
            stmt.setString(2, lastName);
            stmt.setDate(3, java.sql.Date.valueOf(dob));
            stmt.setDouble(4, income);
            rows = stmt.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();

        }
        return rows;
    }

    public static void saveNewPerson() {

        String firstName = IO.readln("Input first name");
        String lastName = IO.readln("Input last name");
        LocalDate dob = LocalDate.parse(IO.readln("Input date of birth"));
        int income = Integer.parseInt(IO.readln("Input income"));

        savePesron(firstName, lastName, dob, income);

    }
}
