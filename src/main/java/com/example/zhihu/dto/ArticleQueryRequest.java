package com.example.zhihu.dto;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class ArticleQueryRequest {
    private Integer page = 1;
    private Integer size = 10;
    private String keyword = "";
    private String status = "";
    private String sortBy = "publishTime";
    private String direction = "desc";
}
