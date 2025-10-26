package com.pashynski.to_do_app.domain.error.controller;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.boot.web.servlet.error.ErrorController;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
public class ErrorsController implements ErrorController {

    @RequestMapping("/error")
    public String errorController(HttpServletRequest request) {
        Integer status = (Integer) request.getAttribute(RequestDispatcher.ERROR_STATUS_CODE);
        if (status != null) {
            if (status == 401) {
                return "error/error_401";
            } else if (status == 403) {
                return "error/error_403";
            } else if (status == 404) {
                return "error/error_404";
            }
        }
        return "error/error_500";
    }
}