package com.back

import org.springframework.data.jpa.repository.JpaRepository

interface PostAttrRepository : JpaRepository<PostAttr, Int> {
    fun findBySubjectAndName(subject: Post, name: String): PostAttr?
}