package org.example.springbootcrudweb.springbootcrud.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.JoinTable;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.Table;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import org.example.springbootcrudweb.springbootcrud.validation.OnCreate;
import org.example.springbootcrudweb.springbootcrud.validation.OnUpdate;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;

import java.util.Collection;
import java.util.HashSet;
import java.util.Set;

@Entity
@Table(name = "users")
public class User implements UserDetails {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(groups = {OnCreate.class, OnUpdate.class}, message = "Name field is required")
    @Size(groups = {OnCreate.class, OnUpdate.class}, min = 2, max = 50, message = "The name must contain between 2 and 50 characters")
    @Column(name = "name", nullable = false)
    private String name;

    @NotBlank(groups = {OnCreate.class, OnUpdate.class}, message = "Last name field is required")
    @Size(groups = {OnCreate.class, OnUpdate.class}, min = 2, max = 50, message = "The last name must contain between 2 and 50 characters")
    @Column(name = "last_name", nullable = false)
    private String lastName;

    @NotBlank(groups = {OnCreate.class, OnUpdate.class}, message = "Email field is required")
    @Email(groups = {OnCreate.class, OnUpdate.class}, message = "Enter a valid email address")
    @Size(groups = {OnCreate.class, OnUpdate.class}, max = 100, message = "The email must not exceed 100 characters")
    @Column(name = "email", nullable = false, unique = true)
    private String email;

    @NotBlank(groups = OnCreate.class, message = "Password field is required")
    @Size(max = 250, groups = {OnCreate.class, OnUpdate.class})
    @Column(name = "password", nullable = false)
    private String password;

    @ManyToMany(fetch = FetchType.LAZY)
    @JoinTable(
            name = "users_roles",
            joinColumns = @JoinColumn(name = "user_id"),
            inverseJoinColumns = @JoinColumn(name = "role_id")
    )
    private Set<Role> roles = new HashSet<>();

    public User() {}

    public User(String name, String lastName, String email, String password) {
        this.name = name;
        this.lastName = lastName;
        this.email = email;
        this.password = password;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getLastName() { return lastName; }
    public void setLastName(String lastName) { this.lastName = lastName; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    @Override
    public String getPassword() { return password; }
    public void setPassword(String password) { this.password = password; }

    public Set<Role> getRoles() { return roles; }
    public void setRoles(Set<Role> roles) { this.roles = roles; }

    @Override
    public Collection<? extends GrantedAuthority> getAuthorities() {
        return roles;
    }

    @Override
    public String getUsername() {
        return email;
    }

    @Override
    public boolean isAccountNonExpired() {
        return true;
    }

    @Override
    public boolean isAccountNonLocked() {
        return true;
    }

    @Override
    public boolean isCredentialsNonExpired() {
        return true;
    }

    @Override
    public boolean isEnabled() {
        return true;
    }
}