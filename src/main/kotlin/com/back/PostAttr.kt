package com.back

import jakarta.persistence.*
import jakarta.persistence.FetchType.LAZY

@Entity
class PostAttr(
    @field:Id
    @field:GeneratedValue
    val id: Long = 0,
    @field:ManyToOne(fetch = LAZY)
    val subject: Post,
    val name: String,
    @field:Column(name = "val", columnDefinition = "TEXT")
    val value: String,
) {

}