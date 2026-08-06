package com.aslan.shawarmadelviry.data.repoImpls.starter_data_jdbc.entity

import com.aslan.shawarmadelviry.domain.model.IUser
import com.aslan.shawarmadelviry.domain.model.User
import org.springframework.data.annotation.Id
import org.springframework.data.relational.core.mapping.Table

@Table("users")
class UserEntity (
    // конструктор (нужны ",")
    @Id
    override var id: Long? = null,
    override var name: String?,
    override var email: String?,
    override var password: String?,
    override var phone: String?,
    override var telegram: String?,
    override var address: String?
) : IUser

// "функции-расширение" типа mapper для классов IUser и UserEntity

// "функция-расширение" создает и возвращает экземпляр класса сущности UserEntity в оперативной памяти (не в бд!).
// Это ещё не объект в бд: для сохранени в бд объект UserEntity необходимо передать в метод сохранения (например, save()
fun IUser.toUserEntity() = UserEntity(  // (IUser - тип расширяемого класса для "функции-расширение")
    id = this.id,
    name = this.name,
    email = this.email,
    password = this.password,
    phone = this.phone,
    telegram = this.telegram,
    address = this.address,
)

// "функция-расширение" для создания объекта User
fun UserEntity.toIUser() = User( // (UserEntity- тип расширяемого класса для "функции-расширение")
    id = this.id,
    name = this.name,
    email = this.email,
    password = this.password,
    phone = this.phone,
    telegram = this.telegram,
    address = this.address,
)