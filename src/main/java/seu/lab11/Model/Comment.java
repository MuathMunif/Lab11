package seu.lab11.Model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import java.time.LocalDate;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Entity
public class Comment {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @NotNull(message = "The userId must be not null")
    @Column(columnDefinition = "int not null")
    private Integer userId;


    @NotNull(message = "The postId must be not null")
    @Column(columnDefinition = "int not null")
    private Integer postId;

    @NotEmpty(message = "The content must be not empty")
    @Column(columnDefinition = "varchar(200) not null")
    private String content;

    @Column(columnDefinition = "DATE DEFAULT CURRENT_DATE")
    private LocalDate commentDate;
}
