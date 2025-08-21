package com.poseidon.dto;

import java.util.Date;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Getter
@NoArgsConstructor
@JsonIgnoreProperties(ignoreUnknown = true)
public class KakaoAccount {
	@JsonProperty("profile_needs_agreement")
	public Boolean isProfileAgree; // 프로필 정보 제공 동의 여부
	@JsonProperty("profile_nickname_needs_agreement")
	public Boolean isNickNameAgree; // 닉네임 제공 동의 여부
	@JsonProperty("profile_image_needs_agreement")
	public Boolean isProfileImageAgree; // 프로필 사진 제공 동의 여부
	@JsonProperty("profile")
	public Profile profile; // 사용자 프로필 정보
	@JsonProperty("name_needs_agreement")
	public Boolean isNameAgree; // 이름 제공 동의 여부
	@JsonProperty("name")
	public String name; // 카카오계정 이름
	@JsonProperty("email_needs_agreement")
	public Boolean isEmailAgree; // 이메일 제공 동의 여부
	// 이메일이 유효 여부 true : 유효한, false : 사용할 수 없는
	@JsonProperty("is_email_valid")
	public Boolean isEmailValid;
	// 이메일이 인증 여부 true : 인증된 false : 인증되지 않은
	@JsonProperty("is_email_verified")
	public Boolean isEmailVerified;
	@JsonProperty("email")
	public String email; // 카카오계정 대표 이메일
	@JsonProperty("age_range_needs_agreement")
	public Boolean isAgeAgree; // 연령대 제공 동의 여부
	@JsonProperty("age_range")
	public String ageRange; // 연령대
	@JsonProperty("birthyear_needs_agreement")
	public Boolean isBirthYearAgree; // 출생 연도 제공 동의 여부
	@JsonProperty("birthyear")
	public String birthYear; // 출생 연도 (YYYY 형식)
	@JsonProperty("birthday_needs_agreement")
	public Boolean isBirthDayAgree; // 생일 제공 동의 여부
	@JsonProperty("birthday")
	public String birthDay; // 생일 (MMDD 형식)
	@JsonProperty("birthday_type")
	public String birthDayType; // 생일 타입 SOLAR :양력, LUNAR:음력
	@JsonProperty("gender_needs_agreement")
	public Boolean isGenderAgree; // 성별 제공 동의 여부
	@JsonProperty("gender")
	public String gender; // 성별
	@JsonProperty("phone_number_needs_agreement")
	public Boolean isPhoneNumberAgree; // 전화번호 제공 동의 여부

	@JsonProperty("phone_number")
	public String phoneNumber; // 전화번호 +82 00-0000-0000 형식
	@JsonProperty("ci_needs_agreement")
	public Boolean isCIAgree; // CI 동의 여부
	@JsonProperty("ci")
	public String ci; // CI, 연계 정보
	@JsonProperty("ci_authenticated_at")
	public Date ciCreatedAt; // CI 발급 시각, UTC

	@Getter
	@NoArgsConstructor
	@JsonIgnoreProperties(ignoreUnknown = true)
	public class Profile {
		@JsonProperty("nickname")
		public String nickName; // 닉네임
		@JsonProperty("thumbnail_image_url")
		public String thumbnailImageUrl; // 프로필 미리보기 이미지 URL
		@JsonProperty("profile_image_url")
		public String profileImageUrl; // 프로필 사진 URL
		@JsonProperty("is_default_image")
		public String isDefaultImage; // 프로필 사진 true : 기본 프로필, false :사용자 등록 
		@JsonProperty("is_default_nickname")
		public Boolean isDefaultNickName; // 닉네임. ture : 기본 닉네임, false :사용자	등록
	}
}
