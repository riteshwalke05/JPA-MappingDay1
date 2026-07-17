package in.ashokit.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;

@Entity
public class Address {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Integer AddrId;
	private String City;
	private String Country;

	@ManyToOne
	@JoinColumn(name = "Emp_id")
	private Employee emp;

	public Address() {

	}

	public Address(Integer addrId, String city, String country, Employee emp) {
		super();
		this.AddrId = addrId;
		this.City = city;
		this.Country = country;
		this.emp = emp;
	}

	public Integer getAddrId() {
		return AddrId;
	}

	public void setAddrId(Integer addrId) {
		AddrId = addrId;
	}

	public String getCity() {
		return City;
	}

	public void setCity(String city) {
		City = city;
	}

	public String getCountry() {
		return Country;
	}

	public void setCountry(String country) {
		Country = country;
	}

	public Employee getEmp() {
		return emp;
	}

	public void setEmp(Employee emp) {
		this.emp = emp;
	}

	@Override
	public String toString() {
		return "Address [AddrId=" + AddrId + ", City=" + City + ", Country=" + Country + ", emp=" + emp + "]";
	}

}
