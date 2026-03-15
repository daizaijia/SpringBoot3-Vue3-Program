package com.example;

import jakarta.annotation.Resource;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;

@SpringBootTest
class MyProjectBackendApplicationTests {
    @Resource
    JavaMailSender sender;

    @Test
    void contextLoads() {
        System.out.println(new BCryptPasswordEncoder().encode("123456"));

    }
    @Test
    void testSendMail() {
        SimpleMailMessage message = new SimpleMailMessage();
        message.setFrom("daizaijia123@163.com");
        message.setTo("1607980231@qq.com");
        message.setSubject("测试邮件");
        message.setText("测试内容");
        sender.send(message); // 若抛异常，直接定位邮箱配置问题
    }
}
