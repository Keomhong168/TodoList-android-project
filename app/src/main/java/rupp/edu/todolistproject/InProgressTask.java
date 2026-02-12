package rupp.edu.todolistproject;

public class InProgressTask {
    private String category;
    private String title;
    private int progress;

    public InProgressTask(String category, String title, int progress) {
        this.category = category;
        this.title = title;
        this.progress = progress;
    }

    public String getCategory() { return category; }
    public String getTitle() { return title; }
    public int getProgress() { return progress; }
}
