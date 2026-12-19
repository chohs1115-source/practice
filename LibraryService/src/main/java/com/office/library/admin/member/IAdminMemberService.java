package com.office.library.admin.member;

public interface IAdminMemberService {

	public int createAccountConfirm(AdminMemberDto adminMemberDto);
	
	public String loginConfirm(AdminMemberDto adminMemberDto);
}
