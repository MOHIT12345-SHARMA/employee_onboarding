package com.emp.employee_onboarding.repository;

import com.emp.employee_onboarding.model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.*;

public interface UserRepo extends JpaRepository<User, Long> {

    // basic find methods
    Optional<User> findByEmail(String email);
    List <User> findByFirstName(String firstName);
    List<User> findByLastName(String lastName);
    Optional<User> findByEmailAndPassword(String email, String password);

    // exist check
    boolean existsByEmail(String email);
    boolean existsByFirstName(String firstName);

    // containing
    List<User> findByFirstNameContaining(String keyword);
    List<User> findByLastNameContaining(String keyword);
    List<User> findByEmailContaining(String keyword);


    // MULTIPLE CONDITIONS


    List<User> findByFirstNameAndLastName(String firstName, String lastName);

    List<User> findByFirstNameOrLastName(String firstName, String lastName);



    // BOOLEAN FIELD

    List<User> findByIsEmployer(boolean isEmployer);
    long countByIsEmployer(boolean isEmployer);


    // SORTING

    List<User> findByOrderByFirstNameAsc();
    List<User> findByOrderByFirstNameDesc();


    // COUNT

    long countByFirstName(String firstName);
    long countByEmailContaining(String domain);

    // DELETE

    void deleteByEmail(String email);
    void deleteByIsEmployer(boolean isEmployer);


    // CUSTOM JPQL QUERIES

    @Query("SELECT u FROM User u WHERE u.email = :email")
    Optional<User> getUserByEmail(@Param("email") String email);

    @Query("SELECT u FROM User u WHERE u.firstName LIKE %:name%")
    List<User> searchByFirstName(@Param("name") String name);

    @Query("SELECT u FROM User u WHERE u.isEmployer = true")
    List<User> findAllEmployers();



    @Query(
            value = "SELECT * FROM users WHERE email LIKE %?1%",
            nativeQuery = true
    )
    List<User> searchEmailNative(String email);



}
