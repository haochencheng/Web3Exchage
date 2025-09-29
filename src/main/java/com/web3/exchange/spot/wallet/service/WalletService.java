package com.web3.exchange.spot.wallet.service;

import com.web3.exchange.common.CurrencyEnum;
import com.web3.exchange.spot.wallet.mapper.WalletMapper;
import com.web3.exchange.spot.wallet.model.WalletModel;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.Arrays;
import java.util.List;

@Service
public class WalletService {

    @Autowired
    private WalletMapper walletMapper;

    public void initializeWallets(Long userId) {
        LocalDateTime now = LocalDateTime.now();

        WalletModel btcWallet = new WalletModel();
        btcWallet.setUserId(userId);
        btcWallet.setCurrency(CurrencyEnum.BTC.getDescription());
        btcWallet.setTotal(BigDecimal.ZERO);
        btcWallet.setAvailable(BigDecimal.ZERO);
        btcWallet.setReserved(BigDecimal.ZERO);
        btcWallet.setUpdatedAt(now);

        WalletModel usdtWallet = new WalletModel();
        usdtWallet.setUserId(userId);
        usdtWallet.setCurrency(CurrencyEnum.USDT.getDescription());
        usdtWallet.setTotal(BigDecimal.ZERO);
        usdtWallet.setAvailable(BigDecimal.ZERO);
        usdtWallet.setReserved(BigDecimal.ZERO);
        usdtWallet.setUpdatedAt(now);

        List<WalletModel> wallets = Arrays.asList(btcWallet, usdtWallet);

        walletMapper.insert(wallets); // 批量插入
    }

}
