package com.back

import jakarta.persistence.Entity
import jakarta.persistence.GeneratedValue
import jakarta.persistence.Id

@Entity
class Post(
    @Id
    @GeneratedValue
    val id: Int = 0,
) {
    companion object {
        lateinit var attrRepository: PostAttrRepository
    }

    val title: String
        get() = attrRepository.findBySubjectAndName(this, "title")?.value ?: ""
}