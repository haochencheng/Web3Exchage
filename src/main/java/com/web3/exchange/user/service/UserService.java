package com.web3.exchange.user.service;

import com.web3.exchange.user.dto.UserDto;
import com.web3.exchange.user.mapper.UserMapper;
import com.web3.exchange.user.model.UserModel;
import com.web3.exchange.spot.wallet.service.WalletService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class UserService {


    @Autowired
    private UserMapper userMapper;

    @Autowired
    private WalletService walletService;

    public void createUser(UserDto userDto) {
        UserModel user = new UserModel();
        user.setUserName(user.getUserName());
        user.setPassword(user.getPassword());
        userMapper.insert(user);
        // 创建apiKeys

        // 初始化btc钱包
        // 初始化usdt钱包
        walletService.initializeWallets(user.getId());


    }

}
