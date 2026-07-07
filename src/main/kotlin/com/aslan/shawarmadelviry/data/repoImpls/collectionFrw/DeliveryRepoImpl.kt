package com.aslan.shawarmadelviry.data.repoImpls.collectionFrw

import com.aslan.shawarmadelviry.domain.model.Delivery
import com.aslan.shawarmadelviry.domain.model.IDelivery
import com.aslan.shawarmadelviry.domain.repo.DeliveryRepo
import org.springframework.stereotype.Repository

@Repository
class DeliveryRepoImpl : DeliveryRepo {

    private val delivers = mutableListOf<IDelivery>()

    override fun saveDelivery(delivery: IDelivery): IDelivery {
        delivers.add(delivery)
        return delivery
    }

    override fun updateDelivery(delivery: IDelivery): IDelivery {
        val index = delivers.indexOfFirst { it.id == delivery.id }
        if (index != -1) delivers[index] = delivery
        return delivery
    }

    override fun getDeliveryById(id: Long): IDelivery? {
        return delivers.find { it.id == id }
    }

}