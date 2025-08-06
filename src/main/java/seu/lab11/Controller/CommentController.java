package seu.lab11.Controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.Errors;
import org.springframework.web.bind.annotation.*;
import seu.lab11.Api.ApiResponse;
import seu.lab11.Model.Comment;
import seu.lab11.Service.CommentService;

import java.util.Objects;

@RestController
@RequestMapping("/api/v1/comment")
@RequiredArgsConstructor
public class CommentController {
    private final CommentService commentService;

    @GetMapping("/get")
    public ResponseEntity<?> getAllComment() {
        return ResponseEntity.status(200).body(commentService.getAllComments());
    }

    @PostMapping("/add")
    public ResponseEntity<?> addComment(@Valid @RequestBody Comment comment , Errors errors) {
        if (errors.hasErrors()) {
            return ResponseEntity.status(400).body(Objects.requireNonNull(errors.getFieldError()).getDefaultMessage());
        }
        commentService.addComment(comment);
        return ResponseEntity.status(200).body(new ApiResponse("The comment has been added successfully"));
    }

    @PutMapping("/update/{id}")
    public ResponseEntity<?> updateComment(@PathVariable Integer id, @Valid@RequestBody Comment comment , Errors errors) {
        if (errors.hasErrors()) {
            return ResponseEntity.status(400).body(Objects.requireNonNull(errors.getFieldError()).getDefaultMessage());
        }
        commentService.updateComment(id, comment);
        return ResponseEntity.status(200).body(new ApiResponse("The comment has been updated successfully"));
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<?> deleteComment(@PathVariable Integer id) {
        commentService.deleteComment(id);
        return ResponseEntity.status(200).body(new ApiResponse("Comment has been deleted successfully"));
    }

    //Extra

    @GetMapping("/get-comments-by-postId-userId/{postId}/{userId}")
    public ResponseEntity<?> getCommentsByPostIdAndUserId(@PathVariable Integer postId, @PathVariable Integer userId) {
        return ResponseEntity.status(200).body(commentService.getCommentsByPostIdAndUserId(postId, userId));
    }


}
