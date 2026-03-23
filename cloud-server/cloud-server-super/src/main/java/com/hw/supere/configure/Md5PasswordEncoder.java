package com.hw.supere.configure;

import lombok.extern.slf4j.Slf4j;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;
import org.springframework.util.DigestUtils;

/**
 * @author dingshijun
 * @date 2022-08-30
 **/
@Slf4j
@Component
public class Md5PasswordEncoder implements PasswordEncoder {

    @Override
    public String encode(CharSequence rawPassword) {
        //对密码进行 md5 加密
        String md5Password = DigestUtils.md5DigestAsHex(rawPassword.toString().getBytes());
        log.info("md5加密后数据:{}", md5Password);
        return md5Password;
    }

    @Override
    public boolean matches(CharSequence rawPassword, String encodedPassword) {
        if (encodedPassword.startsWith("$2a")) {
            BCryptPasswordEncoder bCryptPasswordEncoder = new BCryptPasswordEncoder();
            log.info("bCrypt数据比对,原数据:{},加密数据:{}", rawPassword, encodedPassword);
            return bCryptPasswordEncoder.matches(rawPassword, encodedPassword);
        } else {
            log.info("md5数据比对,原数据:{},加密数据:{}", rawPassword, encodedPassword);
            return encode(rawPassword).equals(encodedPassword);
        }
    }

}
