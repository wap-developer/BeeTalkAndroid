package com.beeflirt.beetalk.models;

import com.google.gson.annotations.SerializedName;
import java.util.List;

public class NotificationListResponse {
    @SerializedName("unread_count")
    private int unreadCount;

    @SerializedName("count")
    private int count;

    @SerializedName("notifications")
    private List<UserNotification> notifications;

    public int getUnreadCount() { return unreadCount; }
    public List<UserNotification> getNotifications() { return notifications; }
}
