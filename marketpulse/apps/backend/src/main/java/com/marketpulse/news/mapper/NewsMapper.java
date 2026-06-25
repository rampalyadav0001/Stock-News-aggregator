package com.marketpulse.news.mapper;

import com.marketpulse.news.dto.NewsResponse;
import com.marketpulse.news.entity.News;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface NewsMapper {
    @Mapping(target = "market", source = "market.code")
    @Mapping(target = "source", source = "source.name")
    NewsResponse toResponse(News news);
}

