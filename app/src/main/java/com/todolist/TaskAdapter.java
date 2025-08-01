package com.todolist;

import android.content.Context;
import android.graphics.Color;
import android.graphics.Paint;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.CheckBox;
import android.widget.ImageButton;
import android.widget.TextView;
import java.util.List;

public class TaskAdapter extends BaseAdapter {
    
    private Context context;
    private List<Task> tasks;
    private LayoutInflater inflater;
    private TaskActionListener listener;
    
    public interface TaskActionListener {
        void onTaskCompletionToggled(Task task);
        void onTaskEdit(Task task);
        void onTaskDelete(Task task);
    }
    
    public TaskAdapter(Context context, List<Task> tasks) {
        this.context = context;
        this.tasks = tasks;
        this.inflater = LayoutInflater.from(context);
    }
    
    public void setTaskActionListener(TaskActionListener listener) {
        this.listener = listener;
    }
    
    public void updateTasks(List<Task> newTasks) {
        this.tasks = newTasks;
        notifyDataSetChanged();
    }
    
    @Override
    public int getCount() {
        return tasks.size();
    }
    
    @Override
    public Object getItem(int position) {
        return tasks.get(position);
    }
    
    @Override
    public long getItemId(int position) {
        return tasks.get(position).getId();
    }
    
    @Override
    public View getView(int position, View convertView, ViewGroup parent) {
        ViewHolder holder;
        
        if (convertView == null) {
            convertView = inflater.inflate(R.layout.item_task, parent, false);
            holder = new ViewHolder();
            holder.cbCompleted = convertView.findViewById(R.id.cbCompleted);
            holder.tvTitle = convertView.findViewById(R.id.tvTitle);
            holder.tvDescription = convertView.findViewById(R.id.tvDescription);
            holder.tvCreatedDate = convertView.findViewById(R.id.tvCreatedDate);
            holder.tvPriority = convertView.findViewById(R.id.tvPriority);
            holder.btnEdit = convertView.findViewById(R.id.btnEdit);
            holder.btnDelete = convertView.findViewById(R.id.btnDelete);
            convertView.setTag(holder);
        } else {
            holder = (ViewHolder) convertView.getTag();
        }
        
        Task task = tasks.get(position);
        
        // Configurar checkbox
        holder.cbCompleted.setChecked(task.isCompleted());
        holder.cbCompleted.setOnCheckedChangeListener(null); // Remove listener temporariamente
        holder.cbCompleted.setOnCheckedChangeListener((buttonView, isChecked) -> {
            if (listener != null) {
                task.setCompleted(isChecked);
                listener.onTaskCompletionToggled(task);
                updateTaskAppearance(holder, task);
            }
        });
        
        // Configurar textos
        holder.tvTitle.setText(task.getTitle());
        
        if (task.getDescription() != null && !task.getDescription().trim().isEmpty()) {
            holder.tvDescription.setText(task.getDescription());
            holder.tvDescription.setVisibility(View.VISIBLE);
        } else {
            holder.tvDescription.setVisibility(View.GONE);
        }
        
        holder.tvCreatedDate.setText(task.getCreatedDate());
        
        // Configurar prioridade
        setupPriorityDisplay(holder.tvPriority, task.getPriority());
        
        // Configurar aparência baseada no status
        updateTaskAppearance(holder, task);
        
        // Configurar botões
        holder.btnEdit.setOnClickListener(v -> {
            if (listener != null) {
                listener.onTaskEdit(task);
            }
        });
        
        holder.btnDelete.setOnClickListener(v -> {
            if (listener != null) {
                listener.onTaskDelete(task);
            }
        });
        
        return convertView;
    }
    
    private void setupPriorityDisplay(TextView tvPriority, String priority) {
        switch (priority) {
            case "HIGH":
                tvPriority.setText("ALTA");
                tvPriority.setBackgroundColor(Color.parseColor("#F44336")); // Vermelho
                break;
            case "MEDIUM":
                tvPriority.setText("MÉDIA");
                tvPriority.setBackgroundColor(Color.parseColor("#FF9800")); // Laranja
                break;
            case "LOW":
                tvPriority.setText("BAIXA");
                tvPriority.setBackgroundColor(Color.parseColor("#4CAF50")); // Verde
                break;
            default:
                tvPriority.setText("MÉDIA");
                tvPriority.setBackgroundColor(Color.parseColor("#FF9800"));
                break;
        }
    }
    
    private void updateTaskAppearance(ViewHolder holder, Task task) {
        if (task.isCompleted()) {
            // Tarefa concluída - aplicar efeito riscado e cor mais clara
            holder.tvTitle.setPaintFlags(holder.tvTitle.getPaintFlags() | Paint.STRIKE_THRU_TEXT_FLAG);
            holder.tvTitle.setTextColor(Color.parseColor("#999999"));
            holder.tvDescription.setPaintFlags(holder.tvDescription.getPaintFlags() | Paint.STRIKE_THRU_TEXT_FLAG);
            holder.tvDescription.setTextColor(Color.parseColor("#bbbbbb"));
            holder.tvCreatedDate.setTextColor(Color.parseColor("#cccccc"));
            
            // Tornar prioridade mais discreta
            holder.tvPriority.setAlpha(0.5f);
        } else {
            // Tarefa pendente - aparência normal
            holder.tvTitle.setPaintFlags(holder.tvTitle.getPaintFlags() & (~Paint.STRIKE_THRU_TEXT_FLAG));
            holder.tvTitle.setTextColor(Color.parseColor("#333333"));
            holder.tvDescription.setPaintFlags(holder.tvDescription.getPaintFlags() & (~Paint.STRIKE_THRU_TEXT_FLAG));
            holder.tvDescription.setTextColor(Color.parseColor("#666666"));
            holder.tvCreatedDate.setTextColor(Color.parseColor("#999999"));
            
            // Prioridade com visibilidade normal
            holder.tvPriority.setAlpha(1.0f);
        }
    }
    
    static class ViewHolder {
        CheckBox cbCompleted;
        TextView tvTitle;
        TextView tvDescription;
        TextView tvCreatedDate;
        TextView tvPriority;
        ImageButton btnEdit;
        ImageButton btnDelete;
    }
}