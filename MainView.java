/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.lens.view;

import javax.swing.*; // استيراد أدوات Swing الرسومية
import java.awt.*;

public class MainView extends JFrame {
    // تعريف المكونات التي ظهرت في مخططك (البحث والصورة)
    public JTextField txtSearch = new JTextField(15);
    public JButton btnSearch = new JButton("بحث");
    public JLabel lblRoomName = new JLabel("اسم القاعة: ---");
    public JLabel lblImage = new JLabel(); 

    public MainView() {
        setTitle("عدسة الجامعة - الإرشاد البصري");
        setSize(450, 600);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(new FlowLayout());

        // إضافة العناصر للنافذة بالترتيب
        add(new JLabel("أدخل رقم القاعة:"));
        add(txtSearch);
        add(btnSearch);
        add(lblRoomName);
        add(lblImage);
    }
}

