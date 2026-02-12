package com.dev.tennisscoreboard.mapper;

import com.dev.tennisscoreboard.dto.MatchDto;
import com.dev.tennisscoreboard.model.Match;
import org.mapstruct.*;
import org.mapstruct.factory.Mappers;

@Mapper (uses = {PlayerMapper.class, ScoreMapper.class})
public interface MatchMapper extends Mappable<Match, MatchDto> {
    MatchMapper INSTANCE = Mappers.getMapper(MatchMapper.class);
}
