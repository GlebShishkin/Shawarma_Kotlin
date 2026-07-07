package com.aslan.shawarmadelviry.domain.interractor

import com.aslan.shawarmadelviry.domain.model.IOrder
import com.aslan.shawarmadelviry.domain.model.IUser
import com.aslan.shawarmadelviry.domain.model.Order
import com.aslan.shawarmadelviry.domain.model.OrderStatus
import com.aslan.shawarmadelviry.domain.model.User
import com.aslan.shawarmadelviry.domain.repo.OrderRepo

open class OrderInterractor(
    private val repo: OrderRepo
) {
    fun createOrder(order: IOrder) = repo.saveOrder(order)
    fun changeOrder(order: IOrder) = repo.updateOrder(order)
    fun getOrdersByStatus(orderStatus: OrderStatus) = repo.getOrdersByStatus(orderStatus)
    fun getOrderByUser(user: IUser) = repo.getOrdersByUser(user)
    fun updateOrderStatus(id: Long, status: OrderStatus) {
        repo.updateOrderStatus(id, status)
    }
}