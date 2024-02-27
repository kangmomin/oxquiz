package com.example.oxquiz.global

import com.querydsl.jpa.impl.JPAQueryFactory
import jakarta.persistence.EntityManager
import org.springframework.context.annotation.Bean
import org.springframework.context.annotation.Configuration
import org.springframework.data.jpa.repository.support.Querydsl

@Configuration
class QueryDslConfig(
    private val em: EntityManager
) {

    @Bean
    fun jpaQueryFactory(): JPAQueryFactory =
        JPAQueryFactory(em)
}