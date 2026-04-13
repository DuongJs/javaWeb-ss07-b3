package com.example.java_web_ss07_b3.config;

import jakarta.servlet.MultipartConfigElement;
import jakarta.servlet.ServletRegistration;
import org.springframework.web.servlet.support.AbstractAnnotationConfigDispatcherServletInitializer;

public class WebAppInitializer extends AbstractAnnotationConfigDispatcherServletInitializer {

    @Override
    protected Class<?>[] getServletConfigClasses() {
        return new Class[]{WebConfig.class};
    }

    @Override
    protected Class<?>[] getRootConfigClasses() {
        return null;
    }

    @Override
    protected String[] getServletMappings() {
        return new String[]{"/"};
    }

    @Override
    protected void customizeRegistration(ServletRegistration.Dynamic registration) {

        String uploadPath = "C:/RikkeiFood_Temp/";

        // tạo thư mục nếu chưa có
        new java.io.File(uploadPath).mkdirs();

        MultipartConfigElement multipartConfig = new MultipartConfigElement(
                uploadPath,
                5 * 1024 * 1024,
                10 * 1024 * 1024,
                0
        );

        registration.setMultipartConfig(multipartConfig);
    }
}