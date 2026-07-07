package com.aslan.shawarmadelviry.domain.repo

import com.aslan.shawarmadelviry.domain.model.IMenuItem
import com.aslan.shawarmadelviry.domain.model.MenuSection

interface MenuItemRepo {
    fun saveMenuItem(menuItem: IMenuItem): IMenuItem
    fun updateMenuItem(menuItem: IMenuItem): IMenuItem
    fun getMenuItemById(id: Long): IMenuItem?
    fun getMenuItemsBySection(section: MenuSection): List<IMenuItem>
    fun deleteMenuItem(menuItem: IMenuItem)
    fun deleteAll()
}