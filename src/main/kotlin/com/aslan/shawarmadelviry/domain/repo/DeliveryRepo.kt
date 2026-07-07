package com.aslan.shawarmadelviry.domain.repo

import com.aslan.shawarmadelviry.domain.model.Delivery
import com.aslan.shawarmadelviry.domain.model.IDelivery

interface DeliveryRepo {
    fun saveDelivery(delivery: IDelivery): IDelivery
    fun updateDelivery(delivery: IDelivery): IDelivery
    fun getDeliveryById(id: Long): IDelivery?
}