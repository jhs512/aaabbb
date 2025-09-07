package com.back

import jakarta.persistence.EntityManager
import org.hibernate.Session

class PostAttrRepositoryImpl(
    private val entityManager: EntityManager,
    private val postRepository: PostRepository,
) : PostAttrRepositoryCustom {
    override fun findBySubjectAndName(subject: Post, name: String): PostAttr? {
        val session = entityManager.unwrap(Session::class.java)

        val subject = postRepository.findById(subject.id).orElseThrow()

        return session.byNaturalId(PostAttr::class.java)
            .using("subject", subject)
            .using("name", name)
            .load()
    }
}