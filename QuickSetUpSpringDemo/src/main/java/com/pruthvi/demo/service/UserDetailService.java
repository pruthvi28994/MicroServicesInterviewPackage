package com.pruthvi.demo.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import com.pruthvi.demo.entity.UserPrinciple;
import com.pruthvi.demo.repo.UserDetailsRepo;


@Service
public class UserDetailService implements UserDetailsService {

	@Autowired
	private UserDetailsRepo usersRepo;
	
	@Override
	public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
		var usersInfo = usersRepo.findByEmail(username);
		if(usersInfo.isEmpty()) {
			throw new UsernameNotFoundException(username +" was not found");
		}
		return new UserPrinciple(usersInfo.get());
	}	
}
