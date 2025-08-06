package seu.lab11.Controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.Errors;
import org.springframework.web.bind.annotation.*;
import seu.lab11.Api.ApiResponse;
import seu.lab11.Model.Post;
import seu.lab11.Service.PostService;

import java.time.LocalDate;
import java.util.Objects;

@RestController
@RequestMapping("/api/v1/post")
@RequiredArgsConstructor
public class PostController {
    private final PostService postService;

    @GetMapping("/get")
    public ResponseEntity<?> getAllPost(){
        return ResponseEntity.status(200).body(postService.getAllPosts());
    }

    @PostMapping("/add")
    public ResponseEntity<?> addPost(@Valid@RequestBody Post post , Errors errors){
        if(errors.hasErrors()){
            return ResponseEntity.status(400).body(new ApiResponse(Objects.requireNonNull(errors.getFieldError()).getDefaultMessage()));
        }
        postService.addPost(post);
        return ResponseEntity.status(200).body(new ApiResponse("Post added successfully"));
    }

    @PutMapping("/update/{id}")
    public ResponseEntity<?> updatePost(@PathVariable Integer id , @Valid@RequestBody Post post , Errors errors){
        if(errors.hasErrors()){
            return ResponseEntity.status(400).body(new ApiResponse(Objects.requireNonNull(errors.getFieldError()).getDefaultMessage()));
        }
        postService.updatePost(id, post);
        return ResponseEntity.status(200).body(new ApiResponse("Post updated successfully"));
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<?> deletePost(@PathVariable Integer id){
        postService.deletePost(id);
        return ResponseEntity.status(200).body(new ApiResponse("Post deleted successfully"));
    }

    //Extra

    @GetMapping("/get-all-post-by-title/{title}")
    public ResponseEntity<?> getAllPostByTitle(@PathVariable String title){
        return ResponseEntity.status(200).body(postService.getAllPostByTitle(title));
    }

    @GetMapping("/get-posts-by-category-id/{categoryId}")
    public ResponseEntity<?> getAllPostsByCategoryId(@PathVariable Integer categoryId){
        return ResponseEntity.status(200).body(postService.getAllPostByCategoryId(categoryId));
    }

    @GetMapping("/get-posts-by-userId/{userId}")
    public ResponseEntity<?> getAllPostsByUserId(@PathVariable Integer userId){
        return ResponseEntity.status(200).body(postService.getPostsByUserId(userId));
    }

    @GetMapping("/get-posts-by-date-before/{date}")
    public ResponseEntity<?> getAllPostsByDateBefore(@PathVariable LocalDate date){
        return ResponseEntity.status(200).body(postService.getPostsByDateBefore(date));
    }
}
