package com.aslan.shawarmadelviry.domain.repo

import com.aslan.shawarmadelviry.domain.model.IOrder
import com.aslan.shawarmadelviry.domain.model.IUser
import com.aslan.shawarmadelviry.domain.model.Order
import com.aslan.shawarmadelviry.domain.model.OrderStatus
import com.aslan.shawarmadelviry.domain.model.User

interface OrderRepo {
    fun saveOrder(order: IOrder) : IOrder
    fun updateOrder(order: IOrder) : IOrder
    fun getOrdersByUser(user: IUser): List<IOrder>
    fun updateOrderStatus(id: Long, status: OrderStatus): IOrder
    fun getOrdersByStatus(orderStatus: OrderStatus): List<IOrder>
}