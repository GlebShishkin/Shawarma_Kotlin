package com.aslan.shawarmadelviry.presentation.service

import com.aslan.shawarmadelviry.domain.interractor.MenuItemInterractor
import com.aslan.shawarmadelviry.domain.repo.MenuItemRepo
import org.springframework.beans.factory.annotation.Qualifier
import org.springframework.stereotype.Service

@Service
class MenuItemService (
    @Qualifier("MRwNPJT") private val repo: MenuItemRepo
) : MenuItemInterractor(repo) {

}