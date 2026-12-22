class Task {

    private static long nextID = 1;

    private final long id;
    private String title;
    private String description;
    private boolean completed;

    private long userID;

    // Constructor
    public Task(String title, String description, long userID) {

        this.id = nextID++;
        this.title = title;
        this.description = description;
        this.completed = false;
        this.userID = userID;

    }

    // Modification methods
    public boolean changeTitle(String newTitle) {

        if (newTitle == null) {
            return false;
        }
        
        this.title = newTitle;
        return true;
        
    }

    public boolean changeDescription(String newDescription) {

        if (newDescription == null) {
            return false;
        }
        
        this.description = newDescription;
        return true;

    }


    // Getters
    public void markComplete() {
        this.completed = true;
    }

    public void markUnfinished() {
        this.completed = false;
    }

    public long getID() {
        return id;
    }

    public String getTitle() {
        return title;
    }

    public String getDescription() {
        return description;
    }

    public boolean isComplete() {
        return  completed;
    }

}