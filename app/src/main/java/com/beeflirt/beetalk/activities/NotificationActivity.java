package com.beeflirt.beetalk.activities;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.ProgressBar;
import android.widget.TextView;
import android.widget.Toast;

import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.beeflirt.beetalk.R;
import com.beeflirt.beetalk.adapters.NotificationAdapter;
import com.beeflirt.beetalk.api.ApiClient;
import com.beeflirt.beetalk.api.ApiService;
import com.beeflirt.beetalk.models.ApiResponse;
import com.beeflirt.beetalk.models.NotificationListResponse;
import com.beeflirt.beetalk.models.UserNotification;

import java.util.Map;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class NotificationActivity extends BaseActivity {

    private RecyclerView rvNotifications;
    private ProgressBar progressBar;
    private TextView tvEmpty;
    private NotificationAdapter adapter;
    private ApiService apiService;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_notifications);

        apiService = ApiClient.getApiService(this);

        findViewById(R.id.btn_back).setOnClickListener(v -> finish());
        findViewById(R.id.btn_read_all).setOnClickListener(v -> markAllAsRead());

        rvNotifications = findViewById(R.id.rv_notifications);
        progressBar = findViewById(R.id.progress_notifications);
        tvEmpty = findViewById(R.id.tv_empty_notifications);

        adapter = new NotificationAdapter(this, this::onNotificationClick);
        rvNotifications.setLayoutManager(new LinearLayoutManager(this));
        rvNotifications.setAdapter(adapter);

        loadNotifications();
    }

    private void loadNotifications() {
        progressBar.setVisibility(View.VISIBLE);
        tvEmpty.setVisibility(View.GONE);

        apiService.getNotifications(50, 0).enqueue(new Callback<ApiResponse<NotificationListResponse>>() {
            @Override
            public void onResponse(Call<ApiResponse<NotificationListResponse>> call,
                                   Response<ApiResponse<NotificationListResponse>> response) {
                progressBar.setVisibility(View.GONE);
                if (response.isSuccessful() && response.body() != null && response.body().isStatus()) {
                    NotificationListResponse data = response.body().getData();
                    if (data != null && data.getNotifications() != null && !data.getNotifications().isEmpty()) {
                        adapter.setNotifications(data.getNotifications());
                        tvEmpty.setVisibility(View.GONE);
                    } else {
                        adapter.setNotifications(null);
                        tvEmpty.setVisibility(View.VISIBLE);
                    }
                } else {
                    tvEmpty.setVisibility(View.VISIBLE);
                }
            }

            @Override
            public void onFailure(Call<ApiResponse<NotificationListResponse>> call, Throwable t) {
                progressBar.setVisibility(View.GONE);
                tvEmpty.setVisibility(View.VISIBLE);
                Toast.makeText(NotificationActivity.this, "Gagal memuat notifikasi", Toast.LENGTH_SHORT).show();
            }
        });
    }

    private void onNotificationClick(UserNotification item) {
        if (!item.isRead()) {
            item.setIsRead(1);
            adapter.notifyDataSetChanged();
            apiService.markNotificationAsRead(item.getId()).enqueue(new Callback<ApiResponse<Map<String, Object>>>() {
                @Override
                public void onResponse(Call<ApiResponse<Map<String, Object>>> call, Response<ApiResponse<Map<String, Object>>> response) {}

                @Override
                public void onFailure(Call<ApiResponse<Map<String, Object>>> call, Throwable t) {}
            });
        }

        String type = item.getType();
        if (("gallery_like".equals(type) || "gallery_comment".equals(type)) && item.getReferenceId() != null) {
            Intent intent = new Intent(this, GalleryDetailActivity.class);
            intent.putExtra("post_id", item.getReferenceId());
            startActivity(intent);
        }
    }

    private void markAllAsRead() {
        apiService.markAllNotificationsAsRead().enqueue(new Callback<ApiResponse<Map<String, Object>>>() {
            @Override
            public void onResponse(Call<ApiResponse<Map<String, Object>>> call, Response<ApiResponse<Map<String, Object>>> response) {
                if (response.isSuccessful() && response.body() != null && response.body().isStatus()) {
                    adapter.markAllRead();
                    Toast.makeText(NotificationActivity.this, "Semua notifikasi ditandai dibaca", Toast.LENGTH_SHORT).show();
                }
            }

            @Override
            public void onFailure(Call<ApiResponse<Map<String, Object>>> call, Throwable t) {
                Toast.makeText(NotificationActivity.this, "Gagal memproses", Toast.LENGTH_SHORT).show();
            }
        });
    }
}
