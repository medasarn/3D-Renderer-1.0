
public class Point extends Vector3D{
    int index;
    public Point(int index,Vector3D start, Vector3D deviation){
        super(start.x + deviation.x, start.y + deviation.y, start.z + deviation.z);
        this.index = index;
    }


    public Point(){
        super();
    }
}
