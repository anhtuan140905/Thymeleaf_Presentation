package edu.fu.entities;

import jakarta.persistence.*;
import lombok.*;

import java.util.List;
import java.util.Set;

@Entity
@Table(name = "roles")
@Setter
@Getter
@NoArgsConstructor
@AllArgsConstructor
@Builder

public class Role {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;
    @Enumerated(EnumType.STRING)
    @Column(name = "role_name", nullable = false)
    private RoleName roleName;
    @Column(name = "role_description", nullable = false, columnDefinition = "NVARCHAR(500)")
    private String roleDescription;

    @OneToMany(mappedBy = "role")
    @ToString.Exclude
    private Set<User> users;
}
