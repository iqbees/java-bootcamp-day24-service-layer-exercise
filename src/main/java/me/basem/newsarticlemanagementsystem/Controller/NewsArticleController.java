package me.basem.newsarticlemanagementsystem.Controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import me.basem.newsarticlemanagementsystem.Api.ApiResponse;
import me.basem.newsarticlemanagementsystem.Model.NewsArticle;
import me.basem.newsarticlemanagementsystem.Service.NewsArticleService;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.Errors;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/news-article")
@RequiredArgsConstructor
public class NewsArticleController {

    private final NewsArticleService newsArticleService;

    @GetMapping("/get")
    public ResponseEntity<List<NewsArticle>> getAllNewsArticles() {
        return ResponseEntity.status(200).body(newsArticleService.getAllNewsArticles());
    }

    @PostMapping("/add")
    public ResponseEntity<ApiResponse> addNewsArticle(@RequestBody @Valid NewsArticle newsArticle, Errors errors) {
        if (errors.hasErrors()) {
            String message = errors.getFieldError().getDefaultMessage();
            return ResponseEntity.status(400).body(new ApiResponse(message));
        }

        int status = newsArticleService.addNewsArticle(newsArticle);

        if (status == 1) {
            return ResponseEntity.status(400).body(new ApiResponse("isPublished should be false"));
        }

        if (status == 2) {
            return ResponseEntity.status(400).body(new ApiResponse("This ID is already in use by another article"));
        }

        return ResponseEntity.status(200).body(new ApiResponse("News article added successfully"));
    }

    @PutMapping("/update/{id}")
    public ResponseEntity<ApiResponse> updateNewsArticle(@PathVariable String id, @RequestBody @Valid NewsArticle newsArticle, Errors errors) {
        if (errors.hasErrors()) {
            String message = errors.getFieldError().getDefaultMessage();
            return ResponseEntity.status(400).body(new ApiResponse(message));
        }

        boolean isUpdated = newsArticleService.updateNewsArticle(id, newsArticle);

        if (isUpdated) {
            return ResponseEntity.status(200).body(new ApiResponse("News article updated successfully"));
        }

        return ResponseEntity.status(400).body(new ApiResponse("News article was not found with that ID"));
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<ApiResponse> deleteNewsArticle(@PathVariable String id) {
        boolean isDeleted = newsArticleService.deleteNewsArticle(id);

        if (isDeleted) {
            return ResponseEntity.status(200).body(new ApiResponse("News article deleted successfully"));
        }

        return ResponseEntity.status(400).body(new ApiResponse("News article was not found with that ID"));
    }

    @PutMapping("/publish/{id}")
    public ResponseEntity<ApiResponse> publishNewsArticle(@PathVariable String id) {
        int status = newsArticleService.publishNewsArticle(id);

        if (status == 1) {
            return ResponseEntity.status(400).body(new ApiResponse("Article is already published"));
        }

        if (status == 2) {
            return ResponseEntity.status(400).body(new ApiResponse("News article was not found with that ID"));
        }

        return ResponseEntity.status(200).body(new ApiResponse("News article published successfully"));
    }

    @GetMapping("/get-all-published")
    public ResponseEntity<?> getAllPublishedNewsArticles() {
        List<NewsArticle> publishedNewsArticles = newsArticleService.getAllPublishedNewsArticles();

        if (publishedNewsArticles.isEmpty()) {
            return ResponseEntity.status(400).body(new ApiResponse("There are no published news articles"));
        }

        return ResponseEntity.status(200).body(publishedNewsArticles);
    }

    @GetMapping("/get-by-category/{category}")
    public ResponseEntity<?> getNewsArticlesByCategory(@PathVariable String category) {
        if (!category.equalsIgnoreCase("politics")
                && !category.equalsIgnoreCase("sports")
                && !category.equalsIgnoreCase("technology")) {
            return ResponseEntity.status(400).body(new ApiResponse("Category should be either 'politics', 'sports', or 'technology'"));
        }

        List<NewsArticle> result = newsArticleService.getNewsArticlesByCategory(category);

        if (result.isEmpty()) {
            return ResponseEntity.status(400).body(new ApiResponse("There are no news articles with category=" + category));
        }

        return ResponseEntity.status(200).body(result);
    }
}