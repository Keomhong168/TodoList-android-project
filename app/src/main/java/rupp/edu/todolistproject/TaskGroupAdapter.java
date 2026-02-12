package rupp.edu.todolistproject;

import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import java.util.List;
import rupp.edu.todolistproject.databinding.ItemTaskGroupBinding;

public class TaskGroupAdapter extends RecyclerView.Adapter<TaskGroupAdapter.ViewHolder> {

    private List<TaskGroup> taskGroups;

    public TaskGroupAdapter(List<TaskGroup> taskGroups) {
        this.taskGroups = taskGroups;
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        ItemTaskGroupBinding binding = ItemTaskGroupBinding.inflate(LayoutInflater.from(parent.getContext()), parent, false);
        return new ViewHolder(binding);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        TaskGroup group = taskGroups.get(position);
        holder.binding.txtTitle.setText(group.getTitle());
        holder.binding.txtTaskCount.setText(group.getTaskCount() + " Tasks");
        holder.binding.txtPercent.setText(group.getPercent() + "%");
        holder.binding.progressBar.setProgress(group.getPercent());
    }

    @Override
    public int getItemCount() {
        return taskGroups == null ? 0 : taskGroups.size();
    }

    public static class ViewHolder extends RecyclerView.ViewHolder {
        ItemTaskGroupBinding binding;
        public ViewHolder(ItemTaskGroupBinding binding) {
            super(binding.getRoot());
            this.binding = binding;
        }
    }
}
