package com.aslan.shawarmadelviry.presentation.controller

import com.aslan.shawarmadelviry.domain.model.IMenuItem
import com.aslan.shawarmadelviry.domain.model.MenuSection
import com.aslan.shawarmadelviry.presentation.service.MenuItemService
import com.aslan.shawarmadelviry.presentation.service.SessionInfoService
import org.springframework.stereotype.Controller
import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.RequestMapping
import org.springframework.ui.Model
import org.springframework.web.bind.annotation.PostMapping
import org.springframework.web.bind.annotation.RequestParam

@Controller
@RequestMapping("/menu")
class MenuController(
    private val menuservice: MenuItemService,
    private val sessionInfoService: SessionInfoService
) {

    @GetMapping
    fun showMenu(model: Model): String {
        val menuItemsBySection = mapOf(
            "menu.main_menu" to menuservice.getMenuItemsBySection(MenuSection.MAIN_MENU),
            "menu.zakuski" to menuservice.getMenuItemsBySection(MenuSection.ZAKUSKI),
            "menu.dobavki" to menuservice.getMenuItemsBySection(MenuSection.DOBAVKI),
            "menu.sauce" to menuservice.getMenuItemsBySection(MenuSection.SAUCE)
        )
        model.addAttribute("menuItemsBySection", menuItemsBySection)
        return "menu"
    }

    @PostMapping("/order")
    fun processOrderForm(
        @RequestParam(required = false) selectedId: List<Long>?,
        @RequestParam(required = false) quantities: List<Int>?,
        model: Model
    ): String {

        if (selectedId.isNullOrEmpty()){
            model.addAttribute("error", "Please, select at least 1 item to place an order.")
            return showMenu(model)
        }

        val selectedMenuItems:MutableList<IMenuItem>? = selectedId!!.flatMapIndexed { index, id ->
            // Исходно имеем 2 списка:
            // selectedId - список id меню (id - это идентификатор типа MenuItem)
            // quantities - список кол-ва заказов каждого id меню
            // Далее для каждого типа меню (id) создаем списки List<IMenuItem> размером quantities[index]: [Menu1, Menu1], [Menu2, Menu2, Menu2]
            // flatMapIndexed(индекс, значение) разворачивает несколько List<IMenuItem> в плоский список
             List(quantities!![index]) {
                menuservice.getMenuItemById(id) // по id возвращает MenuItem определенного типа для заполнения List
            }
        }?.filterNotNull()?.toMutableList()

        sessionInfoService.cart = selectedMenuItems
        model.addAttribute("sessionInfoService", sessionInfoService)
        return "redirect:/order"
    }
}