package com.back

import org.springframework.data.jpa.repository.JpaRepository

interface PostAttrRepository : JpaRepository<PostAttr, Int>, PostAttrRepositoryCustom {
}