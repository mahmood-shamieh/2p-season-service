    package agency.twoPdigital.vod.mappers;

    import agency.twoPdigital.vod.entities.ShowEntity;
    import agency.twoPdigital.vod.models.PageModel;
    import agency.twoPdigital.vod.models.ShowModel;
    import org.mapstruct.Mapper;
    import org.mapstruct.Mapping;
    import org.mapstruct.factory.Mappers;
    import org.springframework.data.domain.Page;

    @Mapper(componentModel = "spring")
    public interface ShowMapper {
        ShowMapper INSTANCE = Mappers.getMapper(ShowMapper.class);
        ShowModel toModel(ShowEntity entity);

        ShowEntity toEntity(ShowModel model);

        @Mapping(target = "content", source = "content")
        @Mapping(target = "pageNumber", source = "number")
        @Mapping(target = "pageSize", source = "size")
        @Mapping(target = "totalElements", source = "totalElements")
        @Mapping(target = "totalPages", source = "totalPages")
        @Mapping(target = "last", source = "last")
        @Mapping(target = "empty", source = "empty")
        PageModel<ShowModel> toPageModel(Page<ShowModel> page);
    }
