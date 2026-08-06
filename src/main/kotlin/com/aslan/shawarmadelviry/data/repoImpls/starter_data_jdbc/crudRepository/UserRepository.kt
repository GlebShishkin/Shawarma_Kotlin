package com.aslan.shawarmadelviry.data.repoImpls.starter_data_jdbc.crudRepository

import com.aslan.shawarmadelviry.data.repoImpls.starter_data_jdbc.entity.UserEntity
import org.springframework.data.repository.CrudRepository
import org.springframework.stereotype.Repository

@Repository("UserRepoExtCrudRepo")
interface UserRepository : CrudRepository<UserEntity, Long> {
    fun deleteUserByEmail(email: String)
    fun getUserByEmail(email: String): UserEntity
}