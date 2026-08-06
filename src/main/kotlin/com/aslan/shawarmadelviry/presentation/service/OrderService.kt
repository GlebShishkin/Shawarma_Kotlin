package com.aslan.shawarmadelviry.presentation.service

import com.aslan.shawarmadelviry.domain.interractor.OrderInterractor
import com.aslan.shawarmadelviry.domain.repo.OrderRepo
import org.springframework.beans.factory.annotation.Qualifier
import org.springframework.stereotype.Service

@Service
class OrderService(
    @Qualifier("OrderRepoAdapter_PageSortING") private val orderRepo: OrderRepo
) : OrderInterractor(orderRepo) {
}