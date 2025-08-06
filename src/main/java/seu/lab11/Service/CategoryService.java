package seu.lab11.Service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import seu.lab11.Api.ApiExcpection;
import seu.lab11.Model.Category;
import seu.lab11.Repository.CategoryRepository;

import java.util.List;

@Service
@RequiredArgsConstructor
public class CategoryService {
    private final CategoryRepository categoryRepository;


    public List<Category> getAllCategory(){
        return categoryRepository.findAll();
    }

    public void addCategory(Category category){
        categoryRepository.save(category);
    }

    public void updateCategory(Integer id ,Category category){
        Category category1 = categoryRepository.findCategoryById(id);
        if(category1 == null){
            throw new ApiExcpection("Category not found");
        }
        category1.setName(category.getName());
        categoryRepository.save(category1);
    }

    public void deleteCategory(Integer id){
        Category category = categoryRepository.findCategoryById(id);
        if(category == null){
            throw new ApiExcpection("Category not found");
        }
        categoryRepository.delete(category);
    }

    public Category getCategoryByName(String categoryName){
        Category category = categoryRepository.findCategoryByName(categoryName);
        if(category == null){
            throw new ApiExcpection("Category not found");
        }
        return category;
    }

}
