/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.lens.controller;

import com.lens.model.Room; // تصحيح الاستيراد
import com.lens.view.MainView;
import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class AppController {
    private MainView view;
    private Room model;

    public AppController(MainView view, Room model) {
        this.view = view;
        this.model = model;

        // تنفيذ وظيفة البحث search() المذكورة في المخطط
        this.view.btnSearch.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String searchID = view.txtSearch.getText();
                // مقارنة الرقم المدخل مع بيانات الموديل
                if (searchID.equalsIgnoreCase(model.getRoomID())) {
                    view.lblRoomName.setText("اسم القاعة: " + model.getRoomName());
                    // تنفيذ وظيفة viewRealPhoto() لعرض الصورة
                    view.lblImage.setIcon(new ImageIcon(model.getPhotoURL()));
                } else {
                    JOptionPane.showMessageDialog(view, "عذراً، لم يتم العثور على القاعة!");
                }
            }
        });
    }
}
