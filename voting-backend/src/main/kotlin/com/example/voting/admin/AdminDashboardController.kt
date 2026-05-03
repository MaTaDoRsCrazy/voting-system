package com.example.voting.admin

import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.RequestMapping
import org.springframework.web.bind.annotation.RestController

@RestController
@RequestMapping("/api/admin/dashboard")
class AdminDashboardController(
    private val adminDashboardService: AdminDashboardService
) {
    @GetMapping
    fun dashboard(): AdminDashboardResponse = adminDashboardService.dashboard()
}
