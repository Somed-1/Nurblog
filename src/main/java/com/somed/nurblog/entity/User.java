package com.somed.nurblog.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.hibernate.annotations.CreationTimestamp;

import java.time.LocalDateTime;
import java.util.HashSet;
import java.util.Set;

@Entity
@Table(name = "users")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class User {
    @Id
    private String keycloakId;

    private String profileImageUrl; // TODO: replace

    @CreationTimestamp
    private LocalDateTime createdAt;

    @OneToMany(mappedBy = "author")
    private Set<Post> posts = new HashSet<>();
}
