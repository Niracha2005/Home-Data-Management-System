package com.springboot.config;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.multipart.MultipartResolver;
import org.springframework.web.multipart.support.StandardServletMultipartResolver;
import org.springframework.web.servlet.ViewResolver;
import org.springframework.web.servlet.config.annotation.ResourceHandlerRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;
import org.springframework.web.servlet.view.InternalResourceViewResolver;

import jakarta.servlet.MultipartConfigElement;

import java.io.File;

@Configuration
public class WebConfig implements WebMvcConfigurer {

    @Value("${file.upload-dir:uploads}")
    private String uploadDir;

    // ตั้งค่า ViewResolver สำหรับ JSP
    @Bean
    public ViewResolver viewResolver() {
        InternalResourceViewResolver resolver = new InternalResourceViewResolver();
        resolver.setPrefix("/WEB-INF/jsp/");
        resolver.setSuffix(".jsp");
        return resolver;
    }

    // ✅ ต้องมี MultipartResolver สำหรับ Spring Boot 3
    @Bean
    public MultipartResolver multipartResolver() {
        return new StandardServletMultipartResolver();
    }

    // ✅ ตั้งค่า MultipartConfigElement
    @Bean
    public MultipartConfigElement multipartConfigElement() {
        jakarta.servlet.MultipartConfigElement multipartConfig = 
            new jakarta.servlet.MultipartConfigElement("");
        return multipartConfig;
    }

    @Override
    public void addResourceHandlers(ResourceHandlerRegistry registry) {
        // สร้างโฟลเดอร์ uploads
        File uploadDirFile = new File(uploadDir);
        if (!uploadDirFile.exists()) {
            boolean created = uploadDirFile.mkdirs();
            System.out.println("Create upload directory: " + created + " at " + uploadDirFile.getAbsolutePath());
        }
        
        String absolutePath = uploadDirFile.getAbsolutePath();
        
        // ใช้ File.separator สำหรับ cross-platform compatibility
        String resourceLocation = "file:" + absolutePath + File.separator;
        
        registry.addResourceHandler("/uploads/**")
                .addResourceLocations(resourceLocation);
        
        // 2. Static images (ใน resources)
        registry.addResourceHandler("/images/**")
                .addResourceLocations("classpath:/static/images/");
        
        registry.addResourceHandler("/css/**")
                .addResourceLocations("classpath:/static/css/");
        
        registry.addResourceHandler("/js/**")
                .addResourceLocations("classpath:/static/js/");
        
        System.out.println("=== Resource Handlers Configured ===");
        System.out.println("Upload path: " + resourceLocation);
        System.out.println("Upload directory exists: " + uploadDirFile.exists());
        System.out.println("=====================================");
    }
}