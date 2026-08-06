package com.aslan.shawarmadelviry.data.repoImpls.starter_data_jdbc.entity

import com.aslan.shawarmadelviry.domain.model.IMenuItem
import com.aslan.shawarmadelviry.domain.model.IOrder
import com.aslan.shawarmadelviry.domain.model.IUser
import com.aslan.shawarmadelviry.domain.model.Order
import com.aslan.shawarmadelviry.domain.model.OrderStatus
import org.springframework.data.annotation.Id
import org.springframework.data.relational.core.mapping.Table
import java.math.BigDecimal
import java.time.LocalDateTime

@Table("orders")
class OrderEntity (
    @Id
    var id: Long? = null,
    var dateTime: LocalDateTime,
    var status: OrderStatus,
    var userId: Long,
    var totalPrice: BigDecimal
)

// "функции-расширение" типа mapper для классов IOrder и OrderEntity

fun IOrder.toOrderEntity() = OrderEntity(
    id = this.id,
    dateTime = this.dateTime!!,
    status = this.status!!,
    userId = this.user!!.id!!,
    totalPrice = this.totalPrice!!
)

fun OrderEntity.toIOrder(iuser: IUser, items: MutableList<IMenuItem>) = Order(
    id = this.id,
    dateTime = this.dateTime!!,
    status = this.status!!,
    user = iuser,
    itemList = items,   // доп. поле, т.к.
    totalPrice = this.totalPrice!!
)