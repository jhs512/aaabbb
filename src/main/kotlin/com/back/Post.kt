package com.back

import jakarta.persistence.Entity
import jakarta.persistence.GeneratedValue
import jakarta.persistence.Id
import java.time.LocalDateTime

@Entity
class Post(
    @field:Id
    @field:GeneratedValue
    val id: Int = 0,
    val createDate: LocalDateTime = LocalDateTime.now(),
) {
    companion object {
        lateinit var attrRepository: PostAttrRepository
    }

    @delegate:Transient
    val titleAttr by lazy {
        attrRepository.findBySubjectAndName(this, "title")
            ?: PostAttr(0, this, "title", "")
    }

    val title: String
        get() = titleAttr.value
}