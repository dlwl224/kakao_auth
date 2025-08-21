package com.poseidon.controller;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.poseidon.dto.KakaoUserInfoResponseDTO;
import com.poseidon.service.KakaoService;

@Controller
public class LoginController {
	@Value("${kakao.client_id}")
	private String client_id;
	@Value("${kakao.redirect_uri}")
	private String redirect_uri;
	private final KakaoService kakaoService = new KakaoService();

	@GetMapping("/login")
	public String login(Model model) {
		String kakaoURI ="https://kauth.kakao.com/oauth/authorize?response_type=code&client_id="+client_id+"&redirect_uri="+redirect_uri;
		model.addAttribute("kakao", kakaoURI);
		return "login";
	}

	@GetMapping("/kakaoLogin")
	public ResponseEntity<?> callback(@RequestParam("code") String code) {
		// System.out.println("callback in");
		// System.out.println(code);
		String accessToken = kakaoService.getAccessTokenFromKakao(code);
		// System.out.println("accessToken" + accessToken);
		KakaoUserInfoResponseDTO userInfo = kakaoService.getUserInfo(accessToken);
		System.out.println("userInfo	>>>	" + userInfo);
		return new ResponseEntity<>(HttpStatus.OK);
	}
}
