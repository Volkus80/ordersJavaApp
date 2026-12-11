package dev.volkus.rxorders.models;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.*;
import org.springframework.validation.annotation.Validated;

/**
 * @author Vladimir Kazakov
 */
@Entity
@Table(name = "Users")
@Getter
@Setter
@NoArgsConstructor(access = AccessLevel.PROTECTED)
@ToString(onlyExplicitlyIncluded = true)
@EqualsAndHashCode(onlyExplicitlyIncluded = true)
@Validated
public class User {

    @Builder
    public User(UserRole roleRef, String name, String login, String passHash) {
        this.roleRef = roleRef;
        this.name = name;
        this.login = login;
        this.passHash = passHash;
    }

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Setter(AccessLevel.NONE)
    @ToString.Include
    @EqualsAndHashCode.Include
    private int id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "role_id", nullable = false)
    @ToString.Exclude
    @EqualsAndHashCode.Exclude
    private UserRole roleRef;

    @NotBlank
    @Size(max = 255)
    @Column(name = "name", nullable = false)
    private String name;

    @NotBlank
    @Size(max = 255)
    @Column(name = "login", nullable = false, unique = true)
    private String login;

    @NotBlank
    @Size(max = 255)
    @Column(name = "pass_hash", nullable = false)
    private String passHash;

    @Transient
    public String getRoleName() {
        return roleRef != null ? roleRef.getName() : null;
    }

}
