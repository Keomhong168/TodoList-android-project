package rupp.edu.todolistproject;

import java.util.List;
import retrofit2.Call;
import retrofit2.http.GET;

public interface ApiService {
    @GET("task_groups.json")
    Call<List<TaskGroup>> getTaskGroups();
}
