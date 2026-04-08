package com.example.firstproejct.dto;

import com.example.firstproejct.entity.Article;
import lombok.AllArgsConstructor;
import lombok.ToString;

@AllArgsConstructor
@ToString
public class ArticleForm {
    private Long id;
    private String title;   // 제목을 담을 그릇
    private String content; // 내용을 담을 그릇


    public Article toEntity() {
        return new Article(id, title, content);
    }
}