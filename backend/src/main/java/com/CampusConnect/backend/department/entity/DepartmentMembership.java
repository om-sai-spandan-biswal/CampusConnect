package com.CampusConnect.backend.department.entity;

import com.CampusConnect.backend.user.entity.User;
import jakarta.persistence.*;

import lombok.Getter;
import lombok.Setter;
import lombok.NoArgsConstructor;

import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import java.time.Instant;


@Entity
@Table(
        name = "department_memberships",
        uniqueConstraints = {
                @UniqueConstraint(
                        name = "uk_user_department",
                        columnNames = {"user_id", "department_id"}
                )
        }
)
@Getter
@Setter
@NoArgsConstructor
public class DepartmentMembership {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id", nullable = false)
    private User user;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "department_id", nullable = false)
    private Department department;
}
