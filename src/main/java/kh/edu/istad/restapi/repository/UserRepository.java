package kh.edu.istad.restapi.repository;


import kh.edu.istad.restapi.modal.User;
import org.springframework.data.jpa.repository.JpaRepository;


import java.util.ArrayList;
import java.util.List;
import java.util.UUID;


public interface UserRepository extends JpaRepository<User, UUID> {


    List<User> id(UUID id);
}
