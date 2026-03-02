package com.pupilary.provider.services.impl;

import com.pupilary.provider.domain.User;
import com.pupilary.provider.repository.UserRepository;
import com.pupilary.provider.services.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

/**
 * @author takesi
 */
@Service
@RequiredArgsConstructor
public class UserServiceImpl implements UserService {

    private final UserRepository userRepository;

}
