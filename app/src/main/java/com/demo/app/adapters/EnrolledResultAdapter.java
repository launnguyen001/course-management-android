package com.demo.app.adapters;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.demo.app.R;
import com.demo.app.models.EnrollmentListItem;
import com.demo.app.utils.WeekDay;

import java.util.List;

public class EnrolledResultAdapter extends RecyclerView.Adapter<EnrolledResultAdapter.ViewHolder> {

    private final List<EnrollmentListItem> items;

    public EnrolledResultAdapter(List<EnrollmentListItem> items) {
        this.items = items;
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_enrolled_result, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        EnrollmentListItem item = items.get(position);
        holder.bind(item);
    }

    @Override
    public int getItemCount() {
        return items != null ? items.size() : 0;
    }

    public static class ViewHolder extends RecyclerView.ViewHolder {
        TextView txtSubjectName, txtCourseCode, txtSchedule;

        public ViewHolder(@NonNull View itemView) {
            super(itemView);
            txtSubjectName = itemView.findViewById(R.id.txtSubjectName);
            txtCourseCode = itemView.findViewById(R.id.txtCourseCode);
            txtSchedule = itemView.findViewById(R.id.txtSchedule);
        }

        public void bind(EnrollmentListItem item) {
            txtSubjectName.setText(item.getSubjectName());
            txtCourseCode.setText("Mã lớp: " + item.getCourseCode());
            
            String scheduleStr = WeekDay.getDayName(item.getWeekday()) + " | " + 
                                formatTime(item.getStartMinute()) + " - " + 
                                formatTime(item.getEndMinute());
            txtSchedule.setText(scheduleStr);
        }

        private String formatTime(int minutes) {
            int h = minutes / 60;
            int m = minutes % 60;
            return String.format("%02d:%02d", h, m);
        }
    }
}
