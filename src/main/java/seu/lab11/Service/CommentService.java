package seu.lab11.Service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import seu.lab11.Api.ApiExcpection;
import seu.lab11.Model.Comment;
import seu.lab11.Model.Post;
import seu.lab11.Model.User;
import seu.lab11.Repository.CommentRepository;
import seu.lab11.Repository.PostRepository;
import seu.lab11.Repository.UserRepository;

import java.time.LocalDate;
import java.util.List;

@Service
@RequiredArgsConstructor
public class CommentService {
    private final CommentRepository commentRepository;
    private final UserRepository userRepository;
    private final PostRepository postRepository;

    public List<Comment> getAllComments() {
        return commentRepository.findAll();
    }

    public void addComment(Comment comment) {
        if (comment.getCommentDate() == null) {
            comment.setCommentDate(LocalDate.now());
        }
        User user = userRepository.findUserById(comment.getUserId());
        if (user == null) {
            throw new ApiExcpection("There is no user associated with this comment");
        }
        Post post = postRepository.findPostById(comment.getPostId());
        if (post == null) {
            throw new ApiExcpection("There is no post associated with this comment");
        }
        commentRepository.save(comment);
    }

    public void updateComment(Integer id ,Comment comment) {
        Comment oldComment = commentRepository.findCommentById(id);
        if (oldComment == null) {
            throw new ApiExcpection("The comment does not exist");
        }
        oldComment.setContent(comment.getContent());
        //todo  " I want from user to change the content just "
    }

    public void deleteComment(Integer id) {
        Comment comment = commentRepository.findCommentById(id);
        if (comment == null) {
            throw new ApiExcpection("The comment does not exist");
        }
        commentRepository.delete(comment);
    }

    //Extra

    public List<Comment> getCommentsByPostIdAndUserId(Integer postId, Integer userId) {
        List<Comment> comments = commentRepository.findCommentsByPostIdAndUserId(postId, userId);
        if (comments.isEmpty()) {
            throw new ApiExcpection("The comment founds");
        }
        return comments;
    }
}
