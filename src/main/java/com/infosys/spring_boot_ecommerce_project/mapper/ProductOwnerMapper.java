package com.infosys.spring_boot_ecommerce_project.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.ReportingPolicy;

import com.infosys.spring_boot_ecommerce_project.dto.ProductOwnerRequest;
import com.infosys.spring_boot_ecommerce_project.entity.ProductOwner;


@Mapper(componentModel = "spring", unmappedTargetPolicy = ReportingPolicy.IGNORE)
public interface ProductOwnerMapper {
	
	 @Mapping(target = "id", ignore = true)
    ProductOwner toEntity(ProductOwnerRequest dto);
}
