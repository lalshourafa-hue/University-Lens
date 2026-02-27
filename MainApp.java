/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.lens.main;

import com.lens.model.Room;
import com.lens.view.MainView;
import com.lens.controller.AppController;

public class MainApp {
    public static void main(String[] args) {
        // إنشاء بيانات تجريبية (مثل قاعة مختبر الوسائط)
        Room room101 = new Room("101", "مختبر الحاسوب 1", "src/images/room101.jpg");

        // تشغيل نظام MVC
        MainView gui = new MainView();
        new AppController(gui, room101);

        gui.setVisible(true);
    }
}