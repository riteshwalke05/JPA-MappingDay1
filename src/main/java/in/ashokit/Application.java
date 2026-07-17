package in.ashokit;

import java.util.Arrays;
import java.util.List;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ConfigurableApplicationContext;

import in.ashokit.entity.Address;
import in.ashokit.entity.Employee;
import in.ashokit.repository.EmpRepository;

@SpringBootApplication
public class Application {

	public static void main(String[] args) {
		ConfigurableApplicationContext run = SpringApplication.run(Application.class, args);

		Employee e = new Employee();
		e.setEmpId(1);
		e.setEmpname("Rohan");
		e.setEmpSal(4000.0);

		Address a1 = new Address();

		a1.setCity("Nagpur");
		a1.setCountry("India");
		a1.setEmp(e);

		Address a2 = new Address();

		a2.setCity("Ramnagar");
		a2.setCountry("India");
		a2.setEmp(e);

		List<Address> AddressList = Arrays.asList(a1, a2);
		e.setAddr(AddressList);

		EmpRepository bean = run.getBean(EmpRepository.class);
		bean.save(e);

		System.out.println("Recored Inserted...........");
	}

}
