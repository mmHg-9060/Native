package com.example.firstproejct.repository;
import com.example.firstproejct.entity.Article;
import org.springframework.data.repository.CrudRepository;
public interface ArticleRepository extends CrudRepository<Article, Long> {

}
