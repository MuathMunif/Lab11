package seu.lab11.Model;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Entity
public class User {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @NotEmpty(message = "The name must be not Empty")
    @Size(min = 5, message = "The name must be more than 4 ")
    @Column(columnDefinition = "varchar(20) not null unique")
    private String username;

    @NotEmpty(message = "The password must be not empty")
    @Column(columnDefinition = "varchar(30)")
    private String password;

    @NotEmpty(message = "The email must be not empty")
    @Email(message = "The email must be valid email ")
    @Column(columnDefinition = "varchar(30) not null unique")
    private String email;

    @Column(columnDefinition = "DATE DEFAULT CURRENT_DATE")
   private LocalDate registrationDate;
}
