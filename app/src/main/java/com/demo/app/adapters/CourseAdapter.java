package com.demo.app.adapters;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.demo.app.R;
import com.demo.app.models.CourseListItem;

import java.util.List;

public class CourseAdapter
        extends RecyclerView.Adapter<
        CourseAdapter.CourseViewHolder> {

    private final List<CourseListItem> courseList;
    private final OnCourseClickListener listener;

    public CourseAdapter(
            List<CourseListItem> courseList,
            OnCourseClickListener listener
    ) {
        this.courseList = courseList;
        this.listener = listener;
    }

    public interface OnCourseClickListener {
        void onCourseClick(CourseListItem course);
    }

    @NonNull
    @Override
    public CourseViewHolder onCreateViewHolder(
            @NonNull ViewGroup parent,
            int viewType
    ) {

        View view = LayoutInflater
                .from(parent.getContext())
                .inflate(
                        R.layout.item_course,
                        parent,
                        false
                );

        return new CourseViewHolder(view);
    }

    @Override
    public void onBindViewHolder(
            @NonNull CourseViewHolder holder,
            int position
    ) {

        CourseListItem course =
                courseList.get(position);

        holder.txtCourseCode.setText(
                course.getCode()
        );

        holder.txtSubjectName.setText(
                course.getSubjectName()
        );

        holder.txtStatus.setText(
                course.getStatus()
        );

        holder.itemView.setOnClickListener(v ->
                listener.onCourseClick(course)
        );
    }

    @Override
    public int getItemCount() {
        return courseList.size();
    }

    static class CourseViewHolder
            extends RecyclerView.ViewHolder {

        TextView txtCourseCode;
        TextView txtSubjectName;
        TextView txtStatus;

        public CourseViewHolder(
                @NonNull View itemView
        ) {
            super(itemView);

            txtCourseCode =
                    itemView.findViewById(R.id.txtCourseCode);

            txtSubjectName =
                    itemView.findViewById(R.id.txtSubjectName);

            txtStatus =
                    itemView.findViewById(R.id.txtStatus);
        }
    }
}