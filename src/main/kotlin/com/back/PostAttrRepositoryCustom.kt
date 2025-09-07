package com.back

import org.springframework.data.jpa.repository.JpaRepository

interface PostAttrRepositoryCustom {
    fun findBySubjectAndName(subject: Post, name: String): PostAttr?
}