package org.example.springbootcrudweb.springbootcrud.repository;

import org.example.springbootcrudweb.springbootcrud.model.Role;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface RoleRepository extends JpaRepository<Role, Long> {

    Optional<Role> findByName(String name);


}
