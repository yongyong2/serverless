package com.example.demo

import org.springframework.security.core.annotation.AuthenticationPrincipal
import org.springframework.security.oauth2.core.user.OAuth2User
import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.RestController

@RestController
class HelloController {

    @GetMapping("/")
    fun home(): String {
        return "여기는 홈입니다. 로그인을 안 해도 볼 수 있어요 (설정 필요)"
    }

    @GetMapping("/user")
    fun user(@AuthenticationPrincipal principal: OAuth2User): String {
        // 구글이 준 정보들이 principal 안에 다 들어있습니다.
        val attributes = principal.attributes
        return "로그인 성공! <br> 이름: ${attributes["name"]} <br> 이메일: ${attributes["email"]}"
    }
}