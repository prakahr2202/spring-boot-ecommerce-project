package com.infosys.spring_boot_ecommerce_project.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;


import com.infosys.spring_boot_ecommerce_project.dto.UserRequest;
import com.infosys.spring_boot_ecommerce_project.entity.User;



@Mapper(componentModel = "spring")
public interface UserMapper {


	 @Mapping(target = "id", ignore = true)
     User toEntity( UserRequest userRequest);
}
