package in.ashokit.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import in.ashokit.entity.Address;

public interface AddrRepository extends JpaRepository<Address,Integer>{
	

}
