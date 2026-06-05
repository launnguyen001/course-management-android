package com.demo.app.adapters;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.demo.app.R;
import com.demo.app.models.ScheduleListItem;
import com.demo.app.utils.WeekDay;

import java.util.List;

public class ScheduleAdapter extends RecyclerView.Adapter<ScheduleAdapter.ScheduleViewHolder> {

    private final List<ScheduleListItem> scheduleList;
    private final OnScheduleActionListener listener;

    public interface OnScheduleActionListener {
        void onEdit(ScheduleListItem schedule);
    }

    public ScheduleAdapter(List<ScheduleListItem> scheduleList, OnScheduleActionListener listener) {
        this.scheduleList = scheduleList;
        this.listener = listener;
    }

    @NonNull
    @Override
    public ScheduleViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_schedule, parent, false);
        return new ScheduleViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ScheduleViewHolder holder, int position) {
        ScheduleListItem item = scheduleList.get(position);
        holder.tvCourseCode.setText(item.getCourseCode());
        holder.tvWeekday.setText(WeekDay.getDayName(item.getWeekday()));
        holder.tvTime.setText(item.getTimeString());
        holder.tvRoom.setText("Phòng: " + item.getRoomName());

        holder.itemView.setOnClickListener(v -> listener.onEdit(item));
    }

    @Override
    public int getItemCount() {
        return scheduleList.size();
    }

    static class ScheduleViewHolder extends RecyclerView.ViewHolder {
        TextView tvCourseCode, tvWeekday, tvTime, tvRoom;

        public ScheduleViewHolder(@NonNull View itemView) {
            super(itemView);
            tvCourseCode = itemView.findViewById(R.id.tvCourseCode);
            tvWeekday = itemView.findViewById(R.id.tvWeekday);
            tvTime = itemView.findViewById(R.id.tvTime);
            tvRoom = itemView.findViewById(R.id.tvRoom);
        }
    }
}
