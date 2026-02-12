package com.dev.tennisscoreboard.mapper;

import com.dev.tennisscoreboard.dto.ScoreDto;
import com.dev.tennisscoreboard.score.Score;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

@Mapper
public interface ScoreMapper extends Mappable<Score, ScoreDto>{
    ScoreMapper INSTANCE = Mappers.getMapper(ScoreMapper.class);
}
