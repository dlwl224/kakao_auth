package com.poseidon.service;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatusCode;
import org.springframework.stereotype.Service;
import org.springframework.util.LinkedMultiValueMap;
import org.springframework.util.MultiValueMap;
import org.springframework.web.reactive.function.client.WebClient;

import com.poseidon.dto.KakaoTokenResponseDTO;
import com.poseidon.dto.KakaoUserInfoResponseDTO;

import io.netty.handler.codec.http.HttpHeaderValues;
import lombok.RequiredArgsConstructor;
import reactor.core.publisher.Mono;

@RequiredArgsConstructor
@Service
public class KakaoService {
	@Value("${kakao.client_id}")
	private String clientId;
	@Value("${kakao.client_secret}")
	private String clientSecret;
	@Value("${kakao.redirect_uri}")
	private String redirectUri;
	private final String KAUTH_TOKEN_URL_HOST = "https://kauth.kakao.com";
	private final String KAUTH_USER_URL_HOST = "https://kapi.kakao.com";

	public String getAccessTokenFromKakao(String code) {
		// 요청 본문에 담을 파라미터들을 MultiValueMap으로 구성합니다.
		MultiValueMap<String, String> params = new LinkedMultiValueMap<>();
		params.add("grant_type", "authorization_code");
		params.add("client_id", clientId);
		params.add("code", code);
		params.add("redirect_uri", redirectUri); // Redirect URI 설정 시 추가
		if (clientSecret != null) { // client_secret 설정 시 추가
			params.add("client_secret", clientSecret);
		}
		KakaoTokenResponseDTO kakaoTokenResponseDTO = WebClient.create(KAUTH_TOKEN_URL_HOST).post().uri("/oauth/token") // uriBuilder
																														// 대신
																														// 경로만
																														// 지정
				.header(HttpHeaders.CONTENT_TYPE, HttpHeaderValues.APPLICATION_X_WWW_FORM_URLENCODED.toString())
				.bodyValue(params) // MultiValueMap을 요청 본문으로 설정
				.retrieve()
				// TODO : Custom Exception
				.onStatus(HttpStatusCode::is4xxClientError, clientResponse -> {
					// 4xx 에러 발생 시 응답 본문을 읽어와서 더 자세한 정보를 로깅할 수 있습니다.
					return clientResponse.bodyToMono(String.class).flatMap(errorBody -> {
						System.err.println("Kakao	Token	API	4xx	Error:	" + errorBody);
						return Mono.error(new RuntimeException("Invalid Prameter	or	Unauthorized:	" + errorBody));
					});
				})
				.onStatus(HttpStatusCode::is5xxServerError,
						clientResponse -> Mono
								.error(new RuntimeException("Kakao	Token	API	Internal	Server	Error")))
				.bodyToMono(KakaoTokenResponseDTO.class).block(); // 비동기 호출을 동기식으로 대기
		System.out.println("Access	Token	------>	getAccessToken()	" + kakaoTokenResponseDTO.getAccessToken());
		System.out.println("Refresh	Token	------>	getRefreshToken()	" + kakaoTokenResponseDTO.getRefreshToken());
		System.out.println("Id	Token	------>	getIdToken()	" + kakaoTokenResponseDTO.getIdToken());
		// OpenID Connect 활성화 및 scope=openid 포함 시 발급
		// https://developers.kakao.com/docs/latest/ko/kakaologin/rest-api
		System.out.println("Scope	------>	getScope()	" + kakaoTokenResponseDTO.getScope());
		return kakaoTokenResponseDTO.getAccessToken();
	}

	public KakaoUserInfoResponseDTO	getUserInfo(String	accessToken)	{
		KakaoUserInfoResponseDTO userInfo	=	
				WebClient.create(KAUTH_USER_URL_HOST).get().uri(uriBuilder	->
				uriBuilder.scheme("https").path("/v2/user/me").build(true)).header(HttpHeaders.AUTHORIZATION,	"Bearer	"	+	accessToken).header(HttpHeaders.CONTENT_TYPE,
						HttpHeaderValues.APPLICATION_X_WWW_FORM_URLENCODED.toString())
				.retrieve()
				//	TODO : Custom	Exception
				.onStatus(HttpStatusCode::is4xxClientError,
						clientResponse -> Mono.error(new RuntimeException("Invalid	Parameter")))
				.onStatus(HttpStatusCode::is5xxServerError,
						clientResponse -> Mono.error(new RuntimeException("Internal	Server	Error")))
				.bodyToMono(KakaoUserInfoResponseDTO.class).block();
		 System.out.println();
		 System.out.println("Auth ID ---> getId()	" + userInfo.getId());
		 System.out.println("nickName ---> getKakaoAccount().getProfile().getNickName()	"	+	 userInfo.getKakaoAccount().getProfile().getNickName());
		 System.out.println("ProfileImageUrl	---> getKakaoAccount().getProfile().getProfileImageUrl()"+userInfo.getKakaoAccount().getProfile().getProfileImageUrl());
		
		 return	userInfo;
	}
}
