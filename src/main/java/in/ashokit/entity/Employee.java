package in.ashokit.entity;

import java.util.List;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;

@Entity
public class Employee {
	@Id
	private Integer EmpId;
	private String Empname;
	private Double EmpSal;

	@OneToMany(mappedBy = "emp", cascade = CascadeType.ALL)
	private List<Address> Addr;

	public Employee() {

	}

	public Employee(Integer empId, String empname, Double empSal, List<Address> addr) {
		super();
		EmpId = empId;
		Empname = empname;
		EmpSal = empSal;
		Addr = addr;
	}

	public Integer getEmpId() {
		return EmpId;
	}

	public void setEmpId(Integer empId) {
		EmpId = empId;
	}

	public String getEmpname() {
		return Empname;
	}

	public void setEmpname(String empname) {
		Empname = empname;
	}

	public Double getEmpSal() {
		return EmpSal;
	}

	public void setEmpSal(Double empSal) {
		EmpSal = empSal;
	}

	public List<Address> getAddr() {
		return Addr;
	}

	public void setAddr(List<Address> addr) {
		Addr = addr;
	}

	@Override
	public String toString() {
		return "Employee [EmpId=" + EmpId + ", Empname=" + Empname + ", EmpSal=" + EmpSal + ", Addr=" + Addr + "]";
	}

}
