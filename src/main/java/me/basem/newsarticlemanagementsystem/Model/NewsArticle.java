package me.basem.newsarticlemanagementsystem.Model;

import com.fasterxml.jackson.annotation.JsonFormat;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.PastOrPresent;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;

import java.time.LocalDate;

@Data
@AllArgsConstructor
public class NewsArticle {

    @NotEmpty(message = "ID should be not empty")
    private String id;

    @NotEmpty(message = "Title should be not empty")
    @Size(max = 100, message = "Title should be at most 100 characters")
    private String title;

    @NotEmpty(message = "Author should be not empty")
    @Size(min = 5, max = 20, message = "Author should be between 5 and 20 characters long")
    private String author;

    @NotEmpty(message = "Content should be not empty")
    @Size(min = 201, message = "Content should be more than 200 characters")
    private String content;

    @NotEmpty(message = "Category should be not empty")
    @Pattern(
            regexp = "^(politics|sports|technology)$",
            flags = Pattern.Flag.CASE_INSENSITIVE,
            message = "Category should be either 'politics', 'sports', or 'technology'"
    )
    private String category;

    @NotEmpty(message = "Image URL should be not empty")
    @Pattern(
            regexp = "^(https?://).*\\.(png|jpe?g|gif|webp|svg|bmp)(\\?.*)?$",
            flags = Pattern.Flag.CASE_INSENSITIVE,
            message = "Must be a valid image URL ending with .png, .jpg, .jpeg, .gif, .webp, .svg, or .bmp"
    )
    private String imageUrl;

    // since it's primitive boolean it will be false by default
    private boolean isPublished;

    @JsonFormat(pattern = "yyyy-MM-dd")
    @PastOrPresent
    private LocalDate publishDate;
}