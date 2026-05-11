package com.re.session12_bai1;

import lombok.extern.slf4j.Slf4j;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;

@Slf4j
@SpringBootApplication
public class Session12Bai1Application {

    public static void main(String[] args) {
        // SpringApplication.run() trả về ApplicationContext
        // Đây là "container" chứa toàn bộ các Bean của ứng dụng
        ApplicationContext context = SpringApplication.run(Session12Bai1Application.class, args);

        // In ra log xác nhận ứng dụng đã sẵn sàng trên Embedded Tomcat
        log.info("=========================================================");
        log.info("  Hospital Web Service is ready on Embedded Tomcat!      ");
        log.info("=========================================================");

        // Chứng minh Auto-configuration: đếm số Bean được Spring tạo tự động
        int beanCount = context.getBeanDefinitionCount();
        log.info("  Tổng số Bean được Auto-configured: {}", beanCount);
        log.info("  Ứng dụng đang chạy tại: http://localhost:8080");
        log.info("=========================================================");
    }
}