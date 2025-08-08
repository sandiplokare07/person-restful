package in.sal.person.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import in.sal.person.entity.Person;

public interface PersonRepository extends JpaRepository<Person, Integer>{

}
