package com.office.library.admin.member;

import java.util.List;

import javax.servlet.http.HttpSession;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.ModelAndView;

@Controller
@RequestMapping("/admin/member")
public class AdminMemberController {
	
	final private String CLASS_NAME = "[AdminMemberController] ";

	final private AdminMemberService adminMemberService;
	
	@Autowired
	public AdminMemberController(AdminMemberService adminMemberService) {
		this.adminMemberService = adminMemberService;
	}
	
	@GetMapping("/createAccountForm")
	public String createAccountForm() {
		System.out.println(CLASS_NAME.concat("createAccountForm()"));		
		
		String nextPage = "admin/member/create_account_form";
		
		return nextPage;
		
	}
	
	@PostMapping("/createAccountConfirm")
	public String createAccountConfirm(AdminMemberDto adminMemberDto) {
		System.out.println(CLASS_NAME.concat("createAccountConfirm()"));
		
		String nextPage = "admin/member/create_account_ok";
		
		int result = adminMemberService.createAccountConfirm(adminMemberDto);
		if (result <= AdminMemberService.ADMIN_ACCOUNT_ALREADY_EXIST)
			nextPage = "admin/member/create_account_ng";
		
		return nextPage;
		
	}
	
	@GetMapping("/loginForm")
	public String loginForm() {
		System.out.println(CLASS_NAME.concat("loginForm()"));
		
		String nextPage = "admin/member/login_form";
		
		return nextPage;
	}
	
	@PostMapping("/loginConfirm")
	public String loginConfirm(AdminMemberDto adminMemberDto, HttpSession session) {
		System.out.println(CLASS_NAME.concat("loginConfirm()"));
		
		String nextPage = "admin/member/login_ok";
		
		String a_m_id = adminMemberService.loginConfirm(adminMemberDto);
		
		if (a_m_id == null) {
			nextPage = "admin/member/login_ng";
			
		} else {
			session.setAttribute("signInedAdminMemberID", a_m_id);
			session.setMaxInactiveInterval(60 * 30);
			
		}
		return nextPage;
	}
	
	@GetMapping("/logoutConfirm")
	public String logoutConfirm(HttpSession session) {
		System.out.println(CLASS_NAME.concat("logoutConfirm()"));
		
		String nextPage = "redirect:/admin";
		
		session.invalidate();
		
		return nextPage;
		
	}
	
	@GetMapping("/listupAdmin")
	public ModelAndView listupAdmin(HttpSession session) {
		System.out.println(CLASS_NAME.concat("listupAdmin()"));
		
		String nextPage = "admin/member/listup_admins";
		
		ModelAndView modelAndView = new ModelAndView();
		
		Object obj = session.getAttribute("signInedAdminMemberID");
		if (obj == null) {
			modelAndView.setViewName("redirect:/admin/member/loginForm");
			return modelAndView;
			
		} 
		
		List<AdminMemberDto> adminMemberDtos = adminMemberService.listupAdmin();
		
		modelAndView.setViewName(nextPage);
		modelAndView.addObject("adminMemberDtos", adminMemberDtos);
		
		return modelAndView;
		
	}
	
	
	@GetMapping("/setAdminApproval")
	public String setAdminApproval(@RequestParam("a_m_no") int a_m_no, 
			HttpSession session) {
		System.out.println(CLASS_NAME.concat("setAdminApproval()"));
		
		String nextPage = "redirect:/admin/member/listupAdmin";
		
		Object obj = session.getAttribute("signInedAdminMemberID");
		if (obj == null) {
			nextPage = "redirect:/admin/member/loginForm";
			return nextPage;
		}
		
		adminMemberService.setAdminApproval(a_m_no);
		
		return nextPage;
		
	}
	
	@GetMapping("/modifyAccountForm")
	public String modifyAccountForm(HttpSession session, Model model) {
		System.out.println(CLASS_NAME.concat("modifyAccountForm()"));
		
		String nextPage = "admin/member/modify_account_form";
		
		Object object = session.getAttribute("signInedAdminMemberID");
		if (object == null)
			return "redirect:/admin/member/loginForm";
		
		AdminMemberDto signInedAdminMemberDto =
				adminMemberService.modifyAccountForm(String.valueOf(object));
		
		model.addAttribute("signInedAdminMemberDto", signInedAdminMemberDto);
		
		return nextPage;
		
	}
	
	@PostMapping("/modifyAccountConfirm")
	public String modifyAccountConfirm(AdminMemberDto adminMemberDto) {
		System.out.println(CLASS_NAME.concat("modifyAccountConfirm()"));
		
		String nextPage = "admin/member/modify_account_ok";
		
		int result = adminMemberService.modifyAccountConfirm(adminMemberDto);
		
		if (result <= 0) {
			nextPage = "admin/member/modify_account_ng";
			
		}
		
		return nextPage;
		
	}
	
	@GetMapping("/findPasswordForm")
	public String findPasswordForm() {
		System.out.println(CLASS_NAME.concat("findPasswordForm()"));
		
		String nextPage = "admin/member/find_password_form";
		
		return nextPage;
		
	}
	
	@PostMapping("/findPasswordConfirm")
	public String findPasswordConfirm(AdminMemberDto adminMemberDto) {
		System.out.println(CLASS_NAME.concat("findPasswordConfirm()"));
		
		String nextPage = "admin/member/find_password_ok";
		
		int result = adminMemberService.findPasswordConfirm(adminMemberDto);
		
		if (result <= 0) {
			nextPage = "admin/member/find_password_ng";
		}
		
		return nextPage;
		
	}
	
}
