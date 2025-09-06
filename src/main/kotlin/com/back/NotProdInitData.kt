package com.back

import org.springframework.beans.factory.annotation.Autowired
import org.springframework.boot.ApplicationRunner
import org.springframework.context.annotation.Bean
import org.springframework.context.annotation.Configuration
import org.springframework.context.annotation.Lazy
import org.springframework.transaction.annotation.Transactional

@Configuration
class NotProdInitData(
    private val postRepository: PostRepository,
    private val postAttrRepository: PostAttrRepository,
) {
    init {
        Post.attrRepository = postAttrRepository
    }

    @Lazy
    @Autowired
    private lateinit var self: NotProdInitData

    @Bean
    fun notProdInitDataApplicationRunner(): ApplicationRunner {
        return ApplicationRunner {
            self.work1()
            self.work2()
        }
    }

    @Transactional
    fun work1() {
        if (postRepository.count() > 0) return

        val post1 = postRepository.save(Post())
        val post2 = postRepository.save(Post())
        val post3 = postRepository.save(Post())
    }

    @Transactional
    fun work2() {
        val post1 = postRepository.findById(1).get()
        print(post1.title)
        print(post1.title)
        print(post1.title)
    }
}