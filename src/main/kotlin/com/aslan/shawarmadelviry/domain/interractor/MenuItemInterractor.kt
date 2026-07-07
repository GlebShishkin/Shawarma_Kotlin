package com.aslan.shawarmadelviry.domain.interractor

import com.aslan.shawarmadelviry.domain.model.IMenuItem
import com.aslan.shawarmadelviry.domain.model.MenuItem
import com.aslan.shawarmadelviry.domain.model.MenuSection
import com.aslan.shawarmadelviry.domain.repo.MenuItemRepo
import kotlin.text.Typography.section

open class MenuItemInterractor(
    private val repo: MenuItemRepo
) {
    fun saveMenuItem(menuItem: IMenuItem) = repo.saveMenuItem(menuItem)
    fun updateMenuItem(menuItem: IMenuItem) = repo.updateMenuItem(menuItem)
    fun getMenuItemsBySection(section: MenuSection) = repo.getMenuItemsBySection(section)
    fun getMenuItemById(id: Long) = repo.getMenuItemById(id)
}