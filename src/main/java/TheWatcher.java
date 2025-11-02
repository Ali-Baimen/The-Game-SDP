public class TheWatcher implements Observer {
    @Override
    public void update(String announcemnt){
        System.out.println("The Watcher sees that: " + announcemnt);
    }
}
