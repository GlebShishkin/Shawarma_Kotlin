package com.aslan.shawarmadelviry.domain.interractor

import com.aslan.shawarmadelviry.domain.model.IUser
import com.aslan.shawarmadelviry.domain.model.User
import com.aslan.shawarmadelviry.domain.repo.UserRepo

open class UserInterractor (protected var repo: UserRepo?
) {
    fun createUser(user: IUser) = repo?.saveUser(user)
    fun updateUser(user: IUser) = repo?.updateUser(user)
    fun deleteUser(user: IUser) = repo?.deleteUser(user)
    fun deleteUserByEmail(email: String) = repo?.deleteUserByEmail(email)
    fun getUserByEmail(email: String) = repo?.getUserByEmail(email)
}