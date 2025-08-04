package com.example.demo.member.domain;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@NoArgsConstructor
@Getter
@Setter
public class Member {

    @Id
    @GeneratedValue
    private Integer id;

    private String password;

    private String name;

    @Builder
    public Member(Integer id, String password, String name) {
        this.id = id;
        this.password = password;
        this.name = name;
    }
}
