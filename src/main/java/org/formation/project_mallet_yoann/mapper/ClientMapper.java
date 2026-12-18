package org.formation.project_mallet_yoann.mapper;

import org.formation.project_mallet_yoann.dto.ClientCreateDto;
import org.formation.project_mallet_yoann.dto.ClientDto;
import org.formation.project_mallet_yoann.dto.ClientUpdateDto;
import org.formation.project_mallet_yoann.entity.Client;
import org.mapstruct.*;

@Mapper(componentModel = "spring", unmappedTargetPolicy = ReportingPolicy.ERROR)
public interface ClientMapper {

    @Mapping(target = "currentAccountId", source = "currentAccount.id")
    @Mapping(target = "savingAccountId", source = "savingAccount.id")
    ClientDto toDto(Client client);

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "currentAccount", ignore = true)
    @Mapping(target = "savingAccount", ignore = true)
    Client toEntity(ClientCreateDto dto);

    @BeanMapping(nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
    @Mapping(target = "id", ignore = true)
    @Mapping(target = "currentAccount", ignore = true)
    @Mapping(target = "savingAccount", ignore = true)
    void updateEntity(@MappingTarget Client entity, ClientUpdateDto dto);
}
