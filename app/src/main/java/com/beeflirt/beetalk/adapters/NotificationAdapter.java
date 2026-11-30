package com.beeflirt.beetalk.adapters;

import android.content.Context;
import android.graphics.Color;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.beeflirt.beetalk.R;
import com.beeflirt.beetalk.models.UserNotification;
import com.beeflirt.beetalk.utils.Constants;
import com.bumptech.glide.Glide;

import java.util.ArrayList;
import java.util.List;

public class NotificationAdapter extends RecyclerView.Adapter<NotificationAdapter.ViewHolder> {

    public interface OnNotificationClickListener {
        void onNotificationClick(UserNotification notification);
    }

    private final Context context;
    private final List<UserNotification> list = new ArrayList<>();
    private final OnNotificationClickListener listener;

    public NotificationAdapter(Context context, OnNotificationClickListener listener) {
        this.context = context;
        this.listener = listener;
    }

    public void setNotifications(List<UserNotification> items) {
        list.clear();
        if (items != null) {
            list.addAll(items);
        }
        notifyDataSetChanged();
    }

    public void markAllRead() {
        for (UserNotification n : list) {
            n.setIsRead(1);
        }
        notifyDataSetChanged();
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View v = LayoutInflater.from(context).inflate(R.layout.item_notification, parent, false);
        return new ViewHolder(v);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        UserNotification item = list.get(position);

        holder.tvTitle.setText(item.getTitle() != null ? item.getTitle() : "Notification");
        holder.tvMessage.setText(item.getMessage() != null ? item.getMessage() : "");
        holder.tvTime.setText(item.getCreatedAt() != null ? item.getCreatedAt() : "");

        boolean isRead = item.isRead();
        holder.unreadDot.setVisibility(isRead ? View.GONE : View.VISIBLE);
        holder.root.setBackgroundColor(isRead ? Color.WHITE : Color.parseColor("#FFFDF7"));

        String photo = item.getActorPhoto();
        if (photo != null && !photo.trim().isEmpty()) {
            String fullUrl = photo.startsWith("http") ? photo : Constants.IMAGE_BASE_URL + photo;
            Glide.with(context)
                    .load(fullUrl)
                    .circleCrop()
                    .placeholder(R.drawable.ic_notification)
                    .into(holder.ivActorPhoto);
        } else {
            holder.ivActorPhoto.setImageResource(R.drawable.ic_notification);
        }

        holder.itemView.setOnClickListener(v -> {
            if (listener != null) {
                listener.onNotificationClick(item);
            }
        });
    }

    @Override
    public int getItemCount() {
        return list.size();
    }

    static class ViewHolder extends RecyclerView.ViewHolder {
        View root;
        ImageView ivActorPhoto;
        TextView tvTitle, tvMessage, tvTime;
        View unreadDot;

        ViewHolder(@NonNull View itemView) {
            super(itemView);
            root = itemView.findViewById(R.id.notification_root);
            ivActorPhoto = itemView.findViewById(R.id.iv_actor_photo);
            tvTitle = itemView.findViewById(R.id.tv_notification_title);
            tvMessage = itemView.findViewById(R.id.tv_notification_message);
            tvTime = itemView.findViewById(R.id.tv_notification_time);
            unreadDot = itemView.findViewById(R.id.unread_dot);
        }
    }
}
