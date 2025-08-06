package seu.lab11.Model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Entity
public class Post {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    @NotNull(message = "The categoryId must be not null")
    @Column(columnDefinition = "int not null")
    private Integer categoryId;

    @NotEmpty(message = "The title must be not empty")
    @Column(columnDefinition = "varchar(25) not null")
    private String title;

    @NotEmpty(message = "The content must be not empty")
    @Column(columnDefinition = "varchar(200) not null")
    private String content;

    @NotNull(message = "The userId must be not null")
    @Column(columnDefinition = "int not null")
    private Integer userId;

    @Column(columnDefinition = "DATE DEFAULT CURRENT_DATE")
    private LocalDate publishDate;
}
