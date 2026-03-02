package az.market.market3.entity;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.*;


import java.math.BigDecimal;
import java.util.List;

@Entity
@Table(name = "users")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class User {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String fullName;

    @Column(unique = true)
    private String email;

    private BigDecimal balance;

    @OneToMany(mappedBy = "user")
    @JsonIgnore
    private List<Order> orders;

    private String password;

    @Enumerated(EnumType.STRING)
    private Role role;


}
