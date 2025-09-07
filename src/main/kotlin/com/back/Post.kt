package com.back

import jakarta.persistence.Entity
import jakarta.persistence.GeneratedValue
import jakarta.persistence.Id
import org.springframework.cglib.core.Local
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

    val title: String
        get() = attrRepository.findBySubjectAndName(this, "title")?.value ?: ""
}