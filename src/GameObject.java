
public class GameObject{
    Vector3D position;
    Vector3D size;
    Point[] vertices = new Point[8];
    Face f1;
    Face f2;
    Face f3;
    Face f4;
    int id;
    static int index = 0;
    public int[] color = {0,0,0};
    public GameObject(Vector3D pos, Vector3D s){
        position = pos;
        size = s;
        Point p0 = new Point(0,position, new Vector3D(0,0, 0));
        Point p1 = new Point(1,position, new Vector3D(0,size.y, 0));

        Point p6 = new Point(6,position, new Vector3D(size.x, 0, size.z));
        Point p4 = new Point(4,position, new Vector3D(size.x,size.y, size.z));


        Point p2 = new Point(2,position, new Vector3D(0,size.y, size.z));
        Point p3 = new Point(3,position, new Vector3D(0,0, size.z));

        Point p5 = new Point(5,position, new Vector3D(size.x,size.y,0));
        Point p7 = new Point(7,position, new Vector3D(size.x,0, 0));

        id = index;
        index++;

        vertices[0] = p0;
        vertices[1] = p1;
        vertices[2] = p2;
        vertices[3] = p3;
        vertices[4] = p4;
        vertices[5] = p5;
        vertices[6] = p6;
        vertices[7] = p7;

        Point[] arr1 = {p0, p1,p2,p3};
        f1 = new Face(arr1);
        Point[] arr2 = {p0,p1,p5,p7};
        f2 = new Face(arr2);
        Point[] arr3 = {p6,p4,p5,p7};
        f3 = new Face(arr3);
        Point[] arr4 = {p6,p4,p2,p3};
        f4 = new Face(arr4);

        World.objects.add(this);
    }

    public Point[] getVertices(){
        return vertices;
    }

    public Face[] getToRender(Vector3D player){
        Face[] faces = {f3,f4};
        Face[] toRender = {f1,f2};
        for(Face f : faces){
            if(toRender[0].getDistance(player) > f.getDistance(player)){
                toRender[0] = f;
            }else if(toRender[1].getDistance(player) > f.getDistance(player)){
                toRender[1] = f;
            }
        }
        return toRender;
    }
}
