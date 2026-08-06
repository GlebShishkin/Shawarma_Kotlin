package com.aslan.shawarmadelviry.presentation.controller

import com.aslan.shawarmadelviry.domain.model.Delivery
import com.aslan.shawarmadelviry.domain.model.Order
import com.aslan.shawarmadelviry.domain.model.OrderStatus
import com.aslan.shawarmadelviry.domain.model.User
import com.aslan.shawarmadelviry.presentation.service.DeliveryService
import com.aslan.shawarmadelviry.presentation.service.MenuItemService
import com.aslan.shawarmadelviry.presentation.service.OrderService
import com.aslan.shawarmadelviry.presentation.service.SessionInfoService
import com.aslan.shawarmadelviry.presentation.service.UserService
import com.aslan.shawarmadelviry.presentation.service.dto.OrderDto
import jakarta.validation.Valid
import mu.KotlinLogging
import org.springframework.stereotype.Controller
import org.springframework.ui.Model
import org.springframework.validation.BindingResult
import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.ModelAttribute
import org.springframework.web.bind.annotation.PostMapping
import org.springframework.web.bind.annotation.RequestParam
import java.time.LocalDateTime
import kotlin.math.log

@Controller
class OrderAndDeliveryController(
    private val menuItemService: MenuItemService,
    private val userService: UserService,
    private val orderService: OrderService,
    private val deliveryService: DeliveryService,
    private val sessionInfoService: SessionInfoService
) {

    private val log = KotlinLogging.logger {}

    @GetMapping("/order")
    fun showOrderForm(model: Model): String {
        model.addAttribute(
            "orderDto", OrderDto(
                username = sessionInfoService.username,
                address = sessionInfoService.address,
                phone = sessionInfoService.phone
            )
        )
        model.addAttribute("sessionInfoService", sessionInfoService)
        return "order"
    }

    @PostMapping("/order/submit")
    fun orderSubmit(
        @Valid @ModelAttribute("orderDto") orderDto: OrderDto,
        result: BindingResult,
        model: Model
    ): String {

        if (result.hasErrors()) {
            model.addAttribute("sessionInfoService", sessionInfoService)
            model.addAttribute("orderDto", orderDto)
            return "order"
        }

        sessionInfoService.setInfoFromOrderDto(orderDto)

        val user = userService.getUserByEmail(sessionInfoService.email!!)?.apply {
            name = sessionInfoService.username
            address = sessionInfoService.address
            phone = sessionInfoService.phone
        }

        val order = Order(
            status = OrderStatus.NEW,
            itemList = sessionInfoService.cart,
            totalPrice = sessionInfoService.getTotalPrice(),
            dateTime = LocalDateTime.now(),
            user = user
        )
        val savedOrder = orderService.createOrder(order) // созданный Order отправим на сохранение и вернем его id в savedOrder

        val delivery = Delivery(
            dateTime = LocalDateTime.now(),
            address = sessionInfoService.address,
            phone = sessionInfoService.phone,
            order = savedOrder
        )

        deliveryService.createDelivery(delivery)
        userService.updateUser(order.user!!)

        return "redirect:/menu"
    }

}