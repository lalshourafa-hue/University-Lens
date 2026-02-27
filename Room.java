/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.lens.model;

public class Room {
    private String roomID;
    private String roomName;
    private String photoURL; // مسار ملف الصورة واقعياً (Multimedia)

    public Room(String roomID, String roomName, String photoURL) {
        this.roomID = roomID;
        this.roomName = roomName;
        this.photoURL = photoURL;
    }

    // Getters: تستخدم لاسترجاع البيانات لعرضها في الواجهة
    public String getRoomID() { return roomID; }
    public String getRoomName() { return roomName; }
    public String getPhotoURL() { return photoURL; }
}