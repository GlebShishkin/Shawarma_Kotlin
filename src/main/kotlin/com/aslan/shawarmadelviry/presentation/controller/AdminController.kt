package com.aslan.shawarmadelviry.presentation.controller

import com.aslan.shawarmadelviry.domain.model.OrderStatus
 import com.aslan.shawarmadelviry.presentation.service.OrderService
import mu.KotlinLogging
import org.springframework.stereotype.Controller
import org.springframework.ui.Model
import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.ModelAttribute
import org.springframework.web.bind.annotation.PathVariable
import org.springframework.web.bind.annotation.PostMapping
import org.springframework.web.bind.annotation.RequestMapping
import org.springframework.web.bind.annotation.RequestParam

@Controller
@RequestMapping("/admin")
class AdminController(
    private val orderService: OrderService
) {
    private val log = KotlinLogging.logger {}

    @GetMapping
    // по умолчанию возвращаем admin.html
    fun showAdminPanel(): String = "admin"

    @PostMapping("/orders/update/{id}")
    fun updateOrderStatus(@PathVariable id: Long,
                          @RequestParam status: OrderStatus): String {
        log.info("######### /orders/update/{id}: id = " + status + "; status" + status.name)
        orderService.updateOrderStatus(id, status)
        return "redirect:/admin"
    }

    @GetMapping("/orders/filter")
    fun getOrderFilterByStatus(
        @RequestParam status: OrderStatus,
        model: Model
    ): String {
        log.info("######### getOrderFilterByStatus = " + status.name)
        model.addAttribute("filteredOrders", orderService
            .getOrdersByStatus(status))
        return "admin"
    }

    @ModelAttribute(name = "newOrders")
    // на страницу admin.html возвращаем список новых заказов
    fun getNewOrders() = orderService.getOrdersByStatus(OrderStatus.NEW)
}