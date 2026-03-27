package com.example.zhihu.controller;

import com.example.zhihu.entity.Article;
import com.example.zhihu.repository.ArticleRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/public/articles")
@RequiredArgsConstructor
public class PublicArticleController {
    private final ArticleRepository articleRepository;

    @GetMapping
    @Cacheable(value = "publicArticles", key = "#page + '-' + #size + '-' + #sortBy + '-' + #direction + '-' + #keyword")
    public Page<Article> page(
            @RequestParam(defaultValue = "1") int page,
            @RequestParam(defaultValue = "10") int size,
            @RequestParam(defaultValue = "publishTime") String sortBy,
            @RequestParam(defaultValue = "desc") String direction,
            @RequestParam(defaultValue = "") String keyword) {
        Sort sort = Sort.by("asc".equalsIgnoreCase(direction) ? Sort.Direction.ASC : Sort.Direction.DESC, sortBy);
        return articleRepository.findByStatusAndTitleContainingIgnoreCase("ONLINE", keyword, PageRequest.of(page - 1, size, sort));
    }

    @GetMapping("/{id}")
    @Cacheable(value = "publicArticleDetail", key = "#id")
    public Article detail(@PathVariable Long id) {
        return articleRepository.findById(id).orElseThrow();
    }
}
