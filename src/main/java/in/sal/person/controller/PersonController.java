package in.sal.person.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import in.sal.person.entity.Person;
import in.sal.person.service.PersonService;

@RestController
@RequestMapping("/persons")
public class PersonController 
{
	@Autowired
	private PersonService service;
	
	@GetMapping
	public List<Person> allData()
	{
		return service.getAllData();
	}
	
	@GetMapping("/{id}")
	public Person byId(@PathVariable int id)
	{
		return service.getById(id);
	}
	
	@PostMapping
	public Person create(@RequestBody Person person)
	{
		return service.savePerson(person);
	}
	
	@PutMapping("/{id}")
	public Person update(@PathVariable int id,@RequestBody Person person)
	{
		person.setId(id);
		return service.savePerson(person);
	}
	
	@DeleteMapping("/{id}")
	public void delete(@PathVariable int id)
	{
		service.deleteById(id);
	}
}
