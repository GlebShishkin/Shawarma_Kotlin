package com.aslan.shawarmadelviry.presentation.service

import com.aslan.shawarmadelviry.domain.interractor.DeliveryInterractor
import com.aslan.shawarmadelviry.domain.repo.DeliveryRepo
import org.springframework.beans.factory.annotation.Qualifier
import org.springframework.stereotype.Service

@Service
class DeliveryService (
    @Qualifier("DeliveryRepoAdapter_PageSortING") private val deliveryRepo: DeliveryRepo
) : DeliveryInterractor(deliveryRepo) {
}