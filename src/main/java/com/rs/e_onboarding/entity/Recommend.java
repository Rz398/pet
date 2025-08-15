package com.rs.e_onboarding.entity;

import lombok.Data;

import java.time.LocalDateTime;

@Data
public class Recommend {
    private Long id;
    private String userId;         // 对应数据库 user_id
    private String content;        // 动态内容 VARCHAR(2000)
    private String topic;          // 话题
    private String location;       // 位置
    private LocalDateTime createTime;
    private LocalDateTime updateTime;
//    private List<RecommendImage> images;
}
