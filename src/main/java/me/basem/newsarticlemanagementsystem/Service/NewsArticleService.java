package me.basem.newsarticlemanagementsystem.Service;

import me.basem.newsarticlemanagementsystem.Model.NewsArticle;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Service
public class NewsArticleService {

    private final List<NewsArticle> newsArticles = new ArrayList<>();

    public List<NewsArticle> getAllNewsArticles() {
        return newsArticles;
    }

    public int addNewsArticle(NewsArticle newsArticle) {
        if (newsArticle.isPublished()) {
            return 1; // is published should be false
        }

        for (NewsArticle article : newsArticles) {
            if (article.getId().equals(newsArticle.getId())) {
                return 2; // article already exists with that ID
            }
        }

        newsArticles.add(newsArticle);
        return 3; // successful
    }

    public boolean updateNewsArticle(String id, NewsArticle newsArticle) {
        for (int i = 0; i < newsArticles.size(); i++) {
            if (newsArticles.get(i).getId().equals(id)) {
                newsArticles.set(i, newsArticle);
                return true;
            }
        }
        return false;
    }

    public boolean deleteNewsArticle(String id) {
        for (int i = 0; i < newsArticles.size(); i++) {
            if (newsArticles.get(i).getId().equals(id)) {
                newsArticles.remove(i);
                return true;
            }
        }
        return false;
    }

    public int publishNewsArticle(String id) {
        for (NewsArticle article : newsArticles) {
            if (article.getId().equals(id)) {
                if (article.isPublished()) {
                    return 1; // already published
                }

                article.setPublished(true);
                article.setPublishDate(LocalDate.now());
                return 2; // successful
            }
        }
        return 3; // not found
    }

    public List<NewsArticle> getAllPublishedNewsArticles() {
        List<NewsArticle> publishedNewsArticles = new ArrayList<>();

        for (NewsArticle article : newsArticles) {
            if (article.isPublished()) {
                publishedNewsArticles.add(article);
            }
        }

        return publishedNewsArticles;
    }

    public List<NewsArticle> getNewsArticlesByCategory(String category) {
        List<NewsArticle> result = new ArrayList<>();

        for (NewsArticle article : newsArticles) {
            if (article.getCategory().equalsIgnoreCase(category)) {
                result.add(article);
            }
        }

        return result;
    }
}