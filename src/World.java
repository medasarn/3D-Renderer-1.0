import java.util.ArrayList;

public class World {

    static ArrayList<GameObject> objects;

    public static void initialize(){
    objects = new ArrayList<>();
        GameObject o1 = new GameObject(new Vector3D(10, 0, 10), new Vector3D(10,10,10));
        GameObject o2 = new GameObject(new Vector3D(10, 0, -50), new Vector3D(20, 5, 5));
        GameObject o3 = new GameObject(new Vector3D(10, 0, 30), new Vector3D(5,20,5));
        GameObject o4 = new GameObject(new Vector3D(-10, 0, 30), new Vector3D(10, 10, 10));
        GameObject o5 = new GameObject(new Vector3D(10, 0, -200), new Vector3D(30,10,10));
        GameObject o6 = new GameObject(new Vector3D(-10, 0, 100), new Vector3D(10, 30, 10));
        GameObject o0 = new GameObject(new Vector3D(50, 1, 50), new Vector3D(10, 1, 10));
    }
}