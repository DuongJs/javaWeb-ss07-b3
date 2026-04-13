package com.example.java_web_ss07_b3.service;

import com.example.java_web_ss07_b3.model.Food;

import java.util.ArrayList;
import java.util.List;

public class FoodService {

    public static List<Food> foods = new ArrayList<>();

    public static void add(Food food) {
        foods.add(food);
    }

    public static int count() {
        return foods.size();
    }
}