package in.sal.person.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import in.sal.person.entity.Person;
import in.sal.person.repository.PersonRepository;

@Service
public class PersonService 
{
	@Autowired
	private PersonRepository repository;
	
	public List<Person> getAllData()
	{
		return repository.findAll();
	}
	
	public Person getById(int id)
	{
		 Optional<Person> person = repository.findById(id);
		 
		 if(person.isEmpty())
		 {
			 throw new RuntimeException("Id not found "+id); 
		 }
		 return person.get();
	}
	
	public Person savePerson(Person person)
	{
		return repository.save(person);
	}
	
	public void deleteById(int id)
	{
		repository.deleteById(id);
	}
}
