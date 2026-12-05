public class Face {
    Point[] vertices = new Point[4];

    Face(Point[] vert){
        vertices = vert;
    }

    public double getDistance(Vector3D player){
        Vector3D center = new Vector3D((vertices[0].x + vertices[2].x)/2, (vertices[0].y + vertices[2].y)/2,  (vertices[0].z + vertices[2].z)/2);
        double distance = Math.sqrt(Math.pow((center.x - player.x), 2) + Math.pow((center.y - player.y), 2) + Math.pow((center.z - player.z), 2));
        return distance;
    }
}