package test.midterm2.mapper;



import org.mapstruct.*;
import test.midterm2.dto.TagDto;
import test.midterm2.entity.Tag;


@Mapper(componentModel = "spring")
public interface TagMapper {


    @Mapping(target = "tasks", ignore = true)
    Tag toEntity(TagDto dto);


    TagDto toResponse(Tag tag);


    @BeanMapping(nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
    @Mapping(target = "tasks", ignore = true)
    void updateEntity(TagDto dto, @MappingTarget Tag tag);
}
