package com.dev.tennisscoreboard.mapper;

import com.dev.tennisscoreboard.dto.MatchDto;
import com.dev.tennisscoreboard.model.Match;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

// Указываем, что MatchMapper использует PlayerMapper для маппинга вложенных игроков
@Mapper (uses = PlayerMapper.class)
public interface MatchMapper extends Mappable<Match, MatchDto> {
    MatchMapper INSTANCE = Mappers.getMapper(MatchMapper.class);
}
