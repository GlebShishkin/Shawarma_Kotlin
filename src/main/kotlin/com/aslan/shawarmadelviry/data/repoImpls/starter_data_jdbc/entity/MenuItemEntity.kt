package com.aslan.shawarmadelviry.data.repoImpls.starter_data_jdbc.entity

import com.aslan.shawarmadelviry.domain.model.IMenuItem
import com.aslan.shawarmadelviry.domain.model.MenuItem
import com.aslan.shawarmadelviry.domain.model.MenuSection
import org.springframework.data.annotation.Id
import org.springframework.data.relational.core.mapping.Table
import java.math.BigDecimal

@Table("menu_items")
class MenuItemEntity (
    // конструктор (нужны ",")
    @Id
    override var id: Long? = null,
    override var name: String,
    override var menuSection: MenuSection,
    override var price: BigDecimal
) : IMenuItem

// "функции-расширение" типа mapper для классов IMenuItem и MenuItemEntity

// "функция-расширение" создает и возвращает экземпляр класса сущности MenuItemEntity в оперативной памяти (не в бд!).
// Это ещё не объект в бд: для сохранени в бд объект MenuItemEntity необходимо передать в метод сохранения (например, save()
fun IMenuItem.toMenuItemEntity() = MenuItemEntity(  // (IMenuItem - тип расширяемого класса для "функции-расширение")
    id = this.id,
    name = this.name,
    menuSection = this.menuSection,
    price = this.price
)

// "функция-расширение" для создания объекта MenuItem
fun MenuItemEntity.toIMenuItem() = MenuItem(
    id = this.id!!,
    name = this.name,
    menuSection = this.menuSection,
    price = this.price
)