package com.demo.app.adapters;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.demo.app.R;
import com.demo.app.models.AvailableCourseListItem;
import com.demo.app.utils.EnrollmentStatus;
import com.demo.app.utils.WeekDay;

import java.util.List;

public class AvailableCourseAdapter extends RecyclerView.Adapter<AvailableCourseAdapter.ViewHolder> {

    private final List<AvailableCourseListItem> items;
    private final OnEnrollClickListener listener;

    public interface OnEnrollClickListener {
        void onEnrollClick(AvailableCourseListItem item);
    }

    public AvailableCourseAdapter(List<AvailableCourseListItem> items, OnEnrollClickListener listener) {
        this.items = items;
        this.listener = listener;
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_available_course, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        AvailableCourseListItem item = items.get(position);
        holder.bind(item, listener);
    }

    @Override
    public int getItemCount() {
        return items != null ? items.size() : 0;
    }

    public static class ViewHolder extends RecyclerView.ViewHolder {
        TextView txtSubjectName, txtCourseCode, txtLecturer, txtSchedule, txtCapacity, txtStatusWarning;
        Button btnEnroll;

        public ViewHolder(@NonNull View itemView) {
            super(itemView);
            txtSubjectName = itemView.findViewById(R.id.txtSubjectName);
            txtCourseCode = itemView.findViewById(R.id.txtCourseCode);
            txtLecturer = itemView.findViewById(R.id.txtLecturer);
            txtSchedule = itemView.findViewById(R.id.txtSchedule);
            txtCapacity = itemView.findViewById(R.id.txtCapacity);
            txtStatusWarning = itemView.findViewById(R.id.txtStatusWarning);
            btnEnroll = itemView.findViewById(R.id.btnEnroll);
        }

        public void bind(AvailableCourseListItem item, OnEnrollClickListener listener) {
            txtSubjectName.setText(item.getSubjectName());
            txtCourseCode.setText("Mã lớp: " + item.getCourseCode());
            txtLecturer.setText("GV: " + item.getLecturerName());
            
            String scheduleStr = WeekDay.getDayName(item.getWeekday()) + " | " + 
                                formatTime(item.getStartMinute()) + " - " + 
                                formatTime(item.getEndMinute());
            txtSchedule.setText(scheduleStr);
            
            txtCapacity.setText("Sĩ số: " + item.getCurrentStd() + "/" + item.getMaxStd());

            int status = item.getDisplayStatus();
            
            // Reset state
            btnEnroll.setEnabled(true);
            btnEnroll.setVisibility(View.VISIBLE);
            txtStatusWarning.setVisibility(View.GONE);
            itemView.setAlpha(1.0f);

            switch (status) {
                case EnrollmentStatus.AVAILABLE:
                    btnEnroll.setText("Đăng ký");
                    break;
                case EnrollmentStatus.ENROLLED:
                    btnEnroll.setText("Đã đăng ký");
                    btnEnroll.setEnabled(false);
                    break;
                case EnrollmentStatus.CONFLICT:
                    btnEnroll.setText("Đăng ký");
                    btnEnroll.setEnabled(false);
                    txtStatusWarning.setText("Bị trùng lịch học");
                    txtStatusWarning.setVisibility(View.VISIBLE);
                    itemView.setAlpha(0.6f);
                    break;
                case EnrollmentStatus.FULL:
                    btnEnroll.setText("Lớp đầy");
                    btnEnroll.setEnabled(false);
                    txtStatusWarning.setText("Lớp đã đạt sĩ số tối đa");
                    txtStatusWarning.setVisibility(View.VISIBLE);
                    itemView.setAlpha(0.6f);
                    break;
                case EnrollmentStatus.MISSING_PREREQUISITE:
                    btnEnroll.setText("Đăng ký");
                    btnEnroll.setEnabled(false);
                    txtStatusWarning.setText("Chưa hoàn thành môn tiên quyết");
                    txtStatusWarning.setVisibility(View.VISIBLE);
                    itemView.setAlpha(0.6f);
                    break;
            }

            btnEnroll.setOnClickListener(v -> listener.onEnrollClick(item));
        }

        private String formatTime(int minutes) {
            int h = minutes / 60;
            int m = minutes % 60;
            return String.format("%02d:%02d", h, m);
        }
    }
}
