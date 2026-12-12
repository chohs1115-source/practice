package com.office.library.admin.member;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class AdminMemberService {

	final private AdminMemberDao adminMemberDao;
	
	@Autowired
	public AdminMemberService(AdminMemberDao adminMemberDao) {
		this.adminMemberDao = adminMemberDao;
	}
}
