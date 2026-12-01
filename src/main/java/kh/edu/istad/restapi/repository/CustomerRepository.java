package kh.edu.istad.restapi.repository;

import kh.edu.istad.restapi.modal.Customer;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CustomerRepository extends JpaRepository<Customer, Integer> {


}
