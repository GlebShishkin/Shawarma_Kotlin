package com.aslan.shawarmadelviry.data.repoImpls.starter_data_jdbc.entity

import com.aslan.shawarmadelviry.domain.model.Delivery
import com.aslan.shawarmadelviry.domain.model.IDelivery
import com.aslan.shawarmadelviry.domain.model.IOrder
import org.springframework.data.annotation.Id
import org.springframework.data.relational.core.mapping.Table
import java.time.LocalDateTime

@Table("deliveries")
class DeliveryEntity (
    @Id
    var id:Long? = null,
    var address: String?,
    var phone:String?,
    var dateTime: LocalDateTime?,
    var orderId: Long?
)

// "функции-расширение" типа mapper для классов IDelivery и DeliveryItemEntity

// "функция-расширение" создает и возвращает экземпляр класса сущности DeliveryEntity в оперативной памяти (не в бд!).
// Это ещё не объект в бд: для сохранени в бд объект DeliveryEntity необходимо передать в метод сохранения (например, save()
fun IDelivery.toDeliveryEntity() = DeliveryEntity(
    id = this.id,
    address = this.address,
    phone = this.phone,
    dateTime = this.dateTime,
    orderId = this.order!!.id!!
)

// "функция-расширение" для создания объекта Delivery (добавляем параметр "order", т.к. нужно передать объект вместо "orderId")
fun DeliveryEntity.toIDelivery(order: IOrder) = Delivery(
    id = this.id,
    address = this.address,
    phone = this.phone,
    dateTime = this.dateTime,
    order = order
)