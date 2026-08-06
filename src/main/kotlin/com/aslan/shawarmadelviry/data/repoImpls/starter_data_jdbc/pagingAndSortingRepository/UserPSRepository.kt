package com.aslan.shawarmadelviry.data.repoImpls.starter_data_jdbc.pagingAndSortingRepository

import com.aslan.shawarmadelviry.data.repoImpls.starter_data_jdbc.crudRepository.UserRepository
import com.aslan.shawarmadelviry.data.repoImpls.starter_data_jdbc.entity.UserEntity
import jakarta.validation.constraints.Email
import org.springframework.data.domain.Page
import org.springframework.data.domain.Pageable
import org.springframework.data.domain.Sort
import org.springframework.data.repository.CrudRepository
import org.springframework.data.repository.PagingAndSortingRepository
import org.springframework.stereotype.Repository

// суть - уноследоваться от 2-х интерфейсов:
// один позволяет сортировать и разбивать на страницы, другой - insert/select/update/delete
@Repository
interface UserPSRepository : PagingAndSortingRepository<UserEntity, Long>,
                        UserRepository {    // CrudRepository

    override fun findAll(pageable: Pageable): Page<UserEntity>

    override fun findAll(sort: Sort): List<UserEntity>

    fun findByEmailContaining(email: String, pageable: Pageable): Page<UserEntity>

    fun findAllByOrderByNameAsc() : List<UserEntity>

    fun findAllByOrderByNameAsc(pageable: Pageable): Page<UserEntity>
}