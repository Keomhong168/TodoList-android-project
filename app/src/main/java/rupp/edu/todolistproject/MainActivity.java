package rupp.edu.todolistproject;

import android.os.Bundle;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import java.util.ArrayList;
import java.util.List;
import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;
import retrofit2.Retrofit;
import retrofit2.converter.gson.GsonConverterFactory;
import rupp.edu.todolistproject.databinding.ActivityMainBinding;

public class MainActivity extends AppCompatActivity {

    private ActivityMainBinding binding;
    private TaskGroupAdapter adapter;
    private InProgressAdapter inProgressAdapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = ActivityMainBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        setupInProgressRecyclerView();
        
        binding.rvTaskGroups.setLayoutManager(new LinearLayoutManager(this));
        fetchTaskGroups();
    }

    private void setupInProgressRecyclerView() {
        binding.rvInProgress.setLayoutManager(new LinearLayoutManager(this, LinearLayoutManager.HORIZONTAL, false));
        
        List<InProgressTask> inProgressTasks = new ArrayList<>();
        inProgressTasks.add(new InProgressTask("Office", "Grocery Shopping", 60));
        inProgressTasks.add(new InProgressTask("Personal", "Workout", 40));
        inProgressTasks.add(new InProgressTask("Study", "Read a Book", 80));
        
        inProgressAdapter = new InProgressAdapter(inProgressTasks);
        binding.rvInProgress.setAdapter(inProgressAdapter);
    }

    private void fetchTaskGroups() {
        Retrofit retrofit = new Retrofit.Builder()
                .baseUrl("https://raw.githubusercontent.com/Keomhong168/android-todo-api/main/")
                .addConverterFactory(GsonConverterFactory.create())
                .build();

        ApiService apiService = retrofit.create(ApiService.class);
        apiService.getTaskGroups().enqueue(new Callback<List<TaskGroup>>() {
            @Override
            public void onResponse(Call<List<TaskGroup>> call, Response<List<TaskGroup>> response) {
                if (response.isSuccessful() && response.body() != null) {
                    adapter = new TaskGroupAdapter(response.body());
                    binding.rvTaskGroups.setAdapter(adapter);
                }
            }

            @Override
            public void onFailure(Call<List<TaskGroup>> call, Throwable t) {
                Toast.makeText(MainActivity.this, "Error: " + t.getMessage(), Toast.LENGTH_SHORT).show();
            }
        });
    }
}
