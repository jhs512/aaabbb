package com.back

import jakarta.persistence.*
import jakarta.persistence.FetchType.LAZY
import org.hibernate.annotations.NaturalId
import org.hibernate.annotations.NaturalIdCache

@Entity
class PostAttr(
    @field:Id
    @field:GeneratedValue
    val id: Int,
    @field:ManyToOne(fetch = LAZY)
    @field:NaturalId
    val subject: Post,
    @field:NaturalId
    val name: String,
    @field:Column(name = "val", columnDefinition = "TEXT")
    val value: String,
) {

}