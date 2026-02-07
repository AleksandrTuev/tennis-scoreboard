package com.dev.tennisscoreboard.mapper;

import com.dev.tennisscoreboard.dto.FinishedMatchDto;
import com.dev.tennisscoreboard.model.FinishedMatch;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

@Mapper (uses = PlayerMapper.class)
public interface FinishedMatchMapper extends Mappable<FinishedMatch, FinishedMatchDto> {
    FinishedMatchMapper INSTANCE = Mappers.getMapper(FinishedMatchMapper.class);
}
