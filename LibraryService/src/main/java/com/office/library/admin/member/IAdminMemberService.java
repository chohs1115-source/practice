package com.office.library.admin.member;

import java.util.List;

public interface IAdminMemberService {

	public int createAccountConfirm(AdminMemberDto adminMemberDto);
	
	public String loginConfirm(AdminMemberDto adminMemberDto);
	
	public List<AdminMemberDto> listupAdmin();
	
}
