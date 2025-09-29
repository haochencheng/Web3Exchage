package com.web3.exchange.spot.wallet.service;

import com.web3.exchange.common.SymbolEnum;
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
        btcWallet.setSymbol(SymbolEnum.BTC.getDescription());
        btcWallet.setTotal(BigDecimal.ZERO);
        btcWallet.setAvailable(BigDecimal.ZERO);
        btcWallet.setReserved(BigDecimal.ZERO);
        btcWallet.setUpdatedAt(now);

        WalletModel usdtWallet = new WalletModel();
        usdtWallet.setUserId(userId);
        usdtWallet.setSymbol(SymbolEnum.USDT.getDescription());
        usdtWallet.setTotal(BigDecimal.ZERO);
        usdtWallet.setAvailable(BigDecimal.ZERO);
        usdtWallet.setReserved(BigDecimal.ZERO);
        usdtWallet.setUpdatedAt(now);

        List<WalletModel> walletModelList = Arrays.asList(btcWallet, usdtWallet);

        walletMapper.insertBatch(walletModelList); // 批量插入
    }

}
