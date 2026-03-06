import java.util.*;

// Step 1: Observer Interface
interface Follower {
    void update(String creatorName, String contentType, String contentTitle);
}

// Step 2: Subject Interface
interface ContentCreator {
    void follow(Follower follower);
    void unfollow(Follower follower);
    void notifyFollowers(String contentType, String contentTitle);
}

// Step 3: Concrete Content Creators
class Creator implements ContentCreator {
    private String name;
    private List<Follower> followers = new ArrayList<>();

    public Creator(String name) {
        this.name = name;
    }

    @Override
    public void follow(Follower follower) {
        followers.add(follower);
    }

    @Override
    public void unfollow(Follower follower) {
        followers.remove(follower);
    }

    @Override
    public void notifyFollowers(String contentType, String contentTitle) {
        for (Follower follower : followers) {
            follower.update(name, contentType, contentTitle);
        }
    }

    // Actions
    public void uploadNewPost(String postTitle) {
        System.out.println(name + " uploaded a new post: " + postTitle);
        notifyFollowers("New Post", postTitle);
    }

    public void startLiveStream(String streamTitle) {
        System.out.println(name + " started a live stream: " + streamTitle);
        notifyFollowers("Live Stream", streamTitle);
    }
}

// Step 4: Concrete Observer
class User implements Follower {
    private String userName;

    public User(String userName) {
        this.userName = userName;
    }

    @Override
    public void update(String creatorName, String contentType, String contentTitle) {
        System.out.println("[" + userName + "] Notification: " + creatorName + " has a " +
                contentType + " titled '" + contentTitle + "'");
    }
}

// Step 5: Main Class
public class observer2 {
    public static void main(String[] args) {
        // Create content creators
        Creator creator1 = new Creator("Alice");
        Creator creator2 = new Creator("Bob");

        // Create users
        User user1 = new User("John");
        User user2 = new User("Emma");
        User user3 = new User("Mike");

        // Users follow creators
        creator1.follow(user1);
        creator1.follow(user2);
        creator2.follow(user2);
        creator2.follow(user3);

        // Upload content
        creator1.uploadNewPost("10 Tips for Java");
        creator2.startLiveStream("Live Coding Session");

        // Unfollow example
        creator1.unfollow(user2);
        creator1.uploadNewPost("Observer Pattern Explained");
    }
}
