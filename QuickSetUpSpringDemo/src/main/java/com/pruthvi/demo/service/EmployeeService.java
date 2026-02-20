package com.pruthvi.demo.service;

import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.CachePut;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;

import com.pruthvi.demo.dto.EmployeeDetail;
import com.pruthvi.demo.dto.EmployeeResponse;
import com.pruthvi.demo.exception.InvalidInputException;
import com.pruthvi.demo.mapper.EntityEmployeeMapper;
import com.pruthvi.demo.repo.EmployeeRepository;

@Service
public class EmployeeService {

	private EmployeeRepository employeeRepo;

	private EntityEmployeeMapper employeeMapper;

	public EmployeeService(EmployeeRepository employeeRepo, EntityEmployeeMapper employeeMapper) {
		this.employeeRepo = employeeRepo;
		this.employeeMapper = employeeMapper;
	}

	@Cacheable(cacheNames = "employeeDetails", key="#employeeId")
	public EmployeeResponse getEmployeeDetails(Long employeeId) throws InvalidInputException {
		var employeeResponse = new EmployeeResponse();
		if (employeeId == null) {
			throw new InvalidInputException("Employee ID cannot be null");
		}

		var employeeDetails = employeeRepo.findById(employeeId);
		if (employeeDetails.isPresent()) {
			employeeResponse.setStatus("Success");
			employeeResponse.setEmployee(employeeMapper.mapEntityEmployeeDetailtoEmployeeDetail(employeeDetails.get()));
		} else {
			throw new InvalidInputException("No Records Found");
		}
		return employeeResponse;
	}
	
	@CachePut(cacheNames = "employeeDetails",key="#result.employee.employeeId")
	public EmployeeResponse saveEmployeeDetails(EmployeeDetail employeeDetail) throws InvalidInputException {
		var employeeResponse = new EmployeeResponse();
		if (employeeDetail == null) {
			throw new InvalidInputException("Employee Details cannot be null");
		}
		var result = saveEmployeeDetail(employeeDetail);
		employeeResponse.setStatus("Success");
		employeeResponse.setMessage("Saved Successfully");
		employeeResponse.setEmployee(result);
		return employeeResponse;
	}
	
	public EmployeeDetail saveEmployeeDetail(EmployeeDetail employeeDetail) {
		employeeRepo.save(employeeMapper.mapEmployeeDetailstoEmployeeEntity(employeeDetail));
		return employeeDetail;
	}
	
	@CacheEvict(cacheNames = "employeeDetails", key = "#employeeId")
	public EmployeeResponse deleteEmployee(Long employeeId) throws InvalidInputException {
		var employeeResponse = new EmployeeResponse();
		employeeResponse.setStatus("Success");
		employeeResponse.setMessage("Deleted Successfully");
		if (employeeId == null) {
			throw new InvalidInputException("Employee ID cannot be null");
		} else if (employeeRepo.findById(employeeId).isEmpty()) {
			throw new InvalidInputException("No Records Found");
		}
		employeeRepo.deleteById(employeeId);
		return employeeResponse;
	}

}
