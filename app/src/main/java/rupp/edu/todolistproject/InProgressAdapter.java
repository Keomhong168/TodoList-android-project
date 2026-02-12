package rupp.edu.todolistproject;

import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import java.util.List;
import rupp.edu.todolistproject.databinding.ItemInProgressBinding;

public class InProgressAdapter extends RecyclerView.Adapter<InProgressAdapter.ViewHolder> {

    private List<InProgressTask> tasks;

    public InProgressAdapter(List<InProgressTask> tasks) {
        this.tasks = tasks;
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        ItemInProgressBinding binding = ItemInProgressBinding.inflate(LayoutInflater.from(parent.getContext()), parent, false);
        return new ViewHolder(binding);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        InProgressTask task = tasks.get(position);
        holder.binding.txtCategory.setText(task.getCategory());
        holder.binding.txtTaskTitle.setText(task.getTitle());
        holder.binding.pbTaskProgress.setProgress(task.getProgress());
    }

    @Override
    public int getItemCount() {
        return tasks == null ? 0 : tasks.size();
    }

    public static class ViewHolder extends RecyclerView.ViewHolder {
        ItemInProgressBinding binding;
        public ViewHolder(ItemInProgressBinding binding) {
            super(binding.getRoot());
            this.binding = binding;
        }
    }
}
