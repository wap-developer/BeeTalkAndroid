package com.beeflirt.beetalk.models;

import com.google.gson.annotations.SerializedName;

public class UserNotification {
    @SerializedName("id")
    private int id;

    @SerializedName("type")
    private String type;

    @SerializedName("title")
    private String title;

    @SerializedName("message")
    private String message;

    @SerializedName("reference_id")
    private Integer referenceId;

    @SerializedName("is_read")
    private int isRead;

    @SerializedName("created_at")
    private String createdAt;

    @SerializedName("actor_id")
    private Integer actorId;

    @SerializedName("actor_name")
    private String actorName;

    @SerializedName("actor_photo")
    private String actorPhoto;

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getType() { return type; }
    public void setType(String type) { this.type = type; }

    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }

    public String getMessage() { return message; }
    public void setMessage(String message) { this.message = message; }

    public Integer getReferenceId() { return referenceId; }
    public void setReferenceId(Integer referenceId) { this.referenceId = referenceId; }

    public int getIsRead() { return isRead; }
    public void setIsRead(int isRead) { this.isRead = isRead; }
    public boolean isRead() { return isRead == 1; }

    public String getCreatedAt() { return createdAt; }
    public void setCreatedAt(String createdAt) { this.createdAt = createdAt; }

    public Integer getActorId() { return actorId; }
    public void setActorId(Integer actorId) { this.actorId = actorId; }

    public String getActorName() { return actorName; }
    public void setActorName(String actorName) { this.actorName = actorName; }

    public String getActorPhoto() { return actorPhoto; }
    public void setActorPhoto(String actorPhoto) { this.actorPhoto = actorPhoto; }
}
