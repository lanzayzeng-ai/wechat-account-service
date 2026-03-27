package com.example.zhihu.dto;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class SystemConfigRequest {
    @NotBlank
    private String cron;

    @Min(1)
    @Max(100)
    private Integer crawlCount;
}
