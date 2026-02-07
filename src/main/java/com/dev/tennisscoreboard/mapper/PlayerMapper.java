package com.dev.tennisscoreboard.mapper;

import com.dev.tennisscoreboard.dto.PlayerDto;
import com.dev.tennisscoreboard.model.Player;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

@Mapper
public interface PlayerMapper extends Mappable<Player, PlayerDto> {
    PlayerMapper INSTANCE = Mappers.getMapper(PlayerMapper.class);

//    @Override
//    PlayerDto toDto(Player player);
}
