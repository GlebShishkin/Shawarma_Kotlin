package com.aslan.shawarmadelviry.presentation.controller

import com.aslan.shawarmadelviry.conf.AuthUtils
import com.aslan.shawarmadelviry.domain.model.User
import com.aslan.shawarmadelviry.presentation.service.SessionInfoService
import com.aslan.shawarmadelviry.presentation.service.UserService
import com.aslan.shawarmadelviry.presentation.service.dto.LoginCredential
import com.aslan.shawarmadelviry.presentation.service.dto.UserDto
import jakarta.validation.Valid
import mu.KotlinLogging
import org.springframework.stereotype.Controller
import org.springframework.ui.Model
import org.springframework.validation.BindingResult
import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.ModelAttribute
import org.springframework.web.bind.annotation.PostMapping
import org.springframework.web.bind.annotation.RequestMapping
import org.springframework.web.bind.annotation.RequestParam

@Controller
@RequestMapping("/users")
class UserController(
    private val userService: UserService,
    private val authUtils: AuthUtils,
    private val sessionInfoService: SessionInfoService
) {

    private val log = KotlinLogging.logger {}

    @GetMapping("/register")
    fun registry(
        model: Model
    ): String {
        model.addAttribute("userDto", UserDto())
        return "register"
    }

    @PostMapping("/register")
    fun registerUser(
        @Valid @ModelAttribute("userDto") userDto: UserDto,
        result: BindingResult,
        model: Model
    ): String {
        if (result.hasErrors()) {
            model.addAttribute("userDto", userDto)
            return "register"
        }
        val encodedPassword = userDto.password?.let { authUtils.encodePassword(it) }
        val updatedUser = userDto.copy(password = encodedPassword)
        userService.createUser(updatedUser)
        sessionInfoService.setUserFields(userDto)
        return "redirect:/users/login"
    }

    @GetMapping("/login")
    fun showLoginForm(model: Model): String {
        model.addAttribute("credential", LoginCredential())
        return "login"
    }

    @PostMapping("/login")
    fun loginUser(
        @Valid @ModelAttribute("credential") credential: LoginCredential,
        result:BindingResult,
        model: Model
    ): String {

        if (result.hasErrors()){
            model.addAttribute("credential",credential)
            return "login"
        }

        return try {
            val user = userService.getUserByEmail(credential.email!!)
            if (authUtils.authenticate(credential.password!!, user!!.password!!)) {
                if (sessionInfoService.username.isNullOrBlank()){
                    val userDto = UserDto()
                    userDto.name = user.name
                    userDto.phone = user.phone
                    userDto.address = user.address
                    userDto.email = user.email
                    userDto.telegram = user.telegram
                    userDto.password = user.password
                    sessionInfoService.setUserFields(userDto)
                }
                "redirect:/menu"
            } else {
                model.addAttribute("error", "Invalid email or password")
                "login"
            }
        } catch (e: Exception) {
            model.addAttribute("error", "Login failed:${e.message}")
            return "login"
        }
    }

    @PostMapping("/delete")
    fun deleteUser(@RequestParam email: String): String {
        userService.deleteUserByEmail(email)
        return "redirect:/users/register"
    }
}