public class Camera {
    PlayerController playerReference;
    public MyFrame frame;
    public final Vector2D INVALID = null;
    final int focalLength = 250;
    final int FOV = 120;
    public Camera(PlayerController ref){
        playerReference = ref;
    }
    public  Vector2D getRenderPos(Vector3D object){
        Vector2D rendered = new Vector2D(0, 0);

        Vector3D player = playerReference.position;
        double xChange = (double) player.x - object.x;
        double zChange = (double) player.z - object.z;
        double objAngle = Math.atan2(xChange, zChange);
        objAngle += Math.PI;
        double direction = Math.toRadians(playerReference.direction);
        
        double x = objAngle % (Math.PI*2);
        double y = direction % (Math.PI*2);

        double renderAngle;
        double normalDifference = Math.abs(x-y);
        double wrapAroundDistance = Math.PI * 2 - normalDifference;
        if(normalDifference < wrapAroundDistance){
            if(x > y){
                renderAngle = normalDifference;
            }else{
                renderAngle = -normalDifference;
            }
        }else{
            if(x < y){
                renderAngle = wrapAroundDistance;
            }else{
                renderAngle = -wrapAroundDistance;
            }
        }
        double degrees = Math.toDegrees(renderAngle);
        if(Math.abs(degrees) > FOV/2){
            return null;
        }
        rendered.x = (int)(Math.tan(renderAngle) * focalLength) + frame.getWidth()/2;
        rendered.y = (int)((((player.y - object.y)* focalLength))/(Math.sqrt((player.x - object.x)*(player.x - object.x) + (player.z - object.z) * (player.z - object.z)))) + frame.getHeight()/2;
        return  rendered;
    }
}
