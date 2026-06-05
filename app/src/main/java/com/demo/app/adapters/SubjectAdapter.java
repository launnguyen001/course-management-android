package com.demo.app.adapters;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.demo.app.R;
import com.demo.app.models.Subject;

import java.util.List;

public class SubjectAdapter
        extends RecyclerView.Adapter<
        SubjectAdapter.SubjectViewHolder> {

    private final List<Subject> subjectList;
    private final OnSubjectClickListener listener;

    public SubjectAdapter(List<Subject> subjectList,
                          OnSubjectClickListener listener) {
        this.subjectList = subjectList;
        this.listener = listener;
    }
    public interface OnSubjectClickListener{
        void onSubjectClick(Subject subject);
    }

    @NonNull
    @Override
    public SubjectViewHolder onCreateViewHolder(
            @NonNull ViewGroup parent,
            int viewType
    ) {

        View view = LayoutInflater.from(
                parent.getContext()
        ).inflate(
                R.layout.item_subject,
                parent,
                false
        );

        return new SubjectViewHolder(view);
    }

    @Override
    public void onBindViewHolder(
            @NonNull SubjectViewHolder holder,
            int position
    ) {

        Subject subject =
                subjectList.get(position);

        holder.txtCode.setText(
                subject.getCode()
        );

        holder.txtName.setText(
                subject.getName()
        );

        holder.txtCredits.setText(
                subject.getCredits() + " tín chỉ"
        );
        holder.itemView.setOnClickListener(v -> {
            listener.onSubjectClick(subject);
        });
    }

    @Override
    public int getItemCount() {
        return subjectList.size();
    }

    static class SubjectViewHolder
            extends RecyclerView.ViewHolder {

        TextView txtCode;
        TextView txtName;
        TextView txtCredits;

        public SubjectViewHolder(
                @NonNull View itemView
        ) {
            super(itemView);

            txtCode =
                    itemView.findViewById(
                            R.id.txtSubjectCode
                    );

            txtName =
                    itemView.findViewById(
                            R.id.txtSubjectName
                    );

            txtCredits =
                    itemView.findViewById(
                            R.id.txtCredits
                    );
        }
    }
}