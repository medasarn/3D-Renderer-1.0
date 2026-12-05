public class Manager {
    static PlayerController player;
    static Camera cam;
    static MyFrame frame;
    public Manager(){
    }
    public static void Start(){
        World.initialize();
        frame = new MyFrame();
        player = new PlayerController(frame);
        cam = new Camera(player);
        frame.cam = cam;
        cam.frame = frame;
        frame.player = player;
        startRefresh();
    }

    private static void startRefresh(){
        final double targetTimePerFrame = 1000/10;
        long lastFrameAt = System.currentTimeMillis();
        while (true) {
                long elapsedTime = System.currentTimeMillis() - lastFrameAt;
                if(elapsedTime > targetTimePerFrame){
                        lastFrameAt = System.currentTimeMillis();
                        update();
                }
        }
    }
    static public void update(){

        frame.update();
        player.update();

    }

}
