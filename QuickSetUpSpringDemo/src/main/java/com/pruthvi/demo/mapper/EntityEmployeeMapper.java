package com.pruthvi.demo.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.NullValueMappingStrategy;
import org.mapstruct.NullValuePropertyMappingStrategy;
import org.springframework.stereotype.Component;

import com.pruthvi.demo.dto.EmployeeDetail;
import com.pruthvi.demo.dto.UserRegisterDetails;
import com.pruthvi.demo.entity.EmployeeEntity;
import com.pruthvi.demo.entity.UserInfo;

@Mapper(componentModel = "spring", nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.SET_TO_DEFAULT, 
			nullValueMappingStrategy = NullValueMappingStrategy.RETURN_DEFAULT)
@Component
public abstract class EntityEmployeeMapper {

	public abstract EmployeeDetail mapEntityEmployeeDetailtoEmployeeDetail(EmployeeEntity employee);

	public abstract EmployeeEntity mapEmployeeDetailstoEmployeeEntity(EmployeeDetail employeeDetail);

	@Mapping(target = "id", ignore = true)
	public abstract UserInfo mapUserRegisterDetailsToUserInfo(UserRegisterDetails userRegisterDetails);
}
