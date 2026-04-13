package com.example.java_web_ss07_b3.controller;

import com.example.java_web_ss07_b3.model.Food;
import com.example.java_web_ss07_b3.service.FoodService;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.File;

@Controller
@RequestMapping("/food")
public class FoodController {

    @GetMapping("/add")
    public String showForm() {
        return "add";
    }

    @PostMapping("/add")
    public String addFood(
            @RequestParam("name") String name,
            @RequestParam("price") double price,
            @RequestParam("category") String category,
            @RequestParam("image") MultipartFile file,
            Model model
    ) {

        // kiểm tra rỗng
        if (file.isEmpty()) {
            model.addAttribute("error", "Phải chọn ảnh!");
            return "add";
        }

        // Xem định dạng
        String fileName = file.getOriginalFilename();
        if (!fileName.endsWith(".jpg") &&
                !fileName.endsWith(".png") &&
                !fileName.endsWith(".jpeg")) {

            model.addAttribute("error", "Chỉ chấp nhận jpg/png/jpeg!");
            return "add";
        }

        // Xem giá
        if (price < 0) {
            model.addAttribute("error", "Giá phải >= 0!");
            return "add";
        }
        try {
            String uploadDir = "C:/RikkeiFood_Temp/";
            File dir = new File(uploadDir);
            if (!dir.exists()) dir.mkdirs();
            String path = uploadDir + fileName;
            file.transferTo(new File(path));
            Food food = new Food(name, price, category, path);
            FoodService.add(food);
            System.out.println("Đã thêm: " + name);
            System.out.println("Tổng món: " + FoodService.count());
            model.addAttribute("success", "Thêm thành công!");
        } catch (Exception e) {
            e.printStackTrace();
            model.addAttribute("error", "Upload lỗi!");
        }

        return "add";
    }
}