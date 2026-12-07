package se.iths.felix.dblab3del2.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import se.iths.felix.dblab3del2.model.Person;

public interface PersonRepository extends JpaRepository<Person, Integer> {
}
