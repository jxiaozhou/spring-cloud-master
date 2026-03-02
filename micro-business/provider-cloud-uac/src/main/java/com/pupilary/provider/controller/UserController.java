package com.pupilary.provider.controller;

import com.pupilary.core.base.BaseController;
import com.pupilary.provider.services.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * @author takesi
 */
@RestController
@RequiredArgsConstructor
@RequestMapping(value = "/user")
public class UserController extends BaseController {

    private final UserService userService;

}
