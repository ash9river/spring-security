package com.example.demo.member.service;

import com.example.demo.member.domain.Member;
import com.example.demo.member.repository.MemberRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class MemberService implements UserDetailsService {
    private final MemberRepository memberRepository;
    private final PasswordEncoder passwordEncoder;

    /**
     * 회원가입 처리 메서드 (예시)
     */
    @Transactional
    public Member register(String name, String rawPassword) {
        // 중복 체크 등 필요한 로직 추가 가능
     //   String encoded = passwordEncoder.encode(rawPassword);
        Member member = Member.builder()
                .name(name)
                .password(rawPassword
                        //encoded
                )
                .build();
        return memberRepository.save(member);
    }

    /**
     * 스프링 시큐리티가 로그인 시 호출하는 메서드
     */
    @Override
    @Transactional(readOnly = true)
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        Member member = memberRepository.findByName(username)
                .orElseThrow(() ->
                        new UsernameNotFoundException("사용자를 찾을 수 없습니다. 이름: " + username)
                );

        // User.builder() 를 이용해 UserDetails 반환
        return User.builder()
                .username(member.getName())
                .password(member.getPassword())  // DB에 저장된 암호화된 비밀번호
                .roles("USER")                   // 필요시 member.getRoles() 등으로 동적으로 설정
                .build();
    }
}
