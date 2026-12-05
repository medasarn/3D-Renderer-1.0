import java.awt.Color;
import java.awt.Graphics;
import java.awt.Graphics2D;
import javax.swing.*;
public class MyFrame extends  JFrame{
    public Camera cam;

    public PlayerController player;
    Graphics g2d;
    public MyFrame(){
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        this.setSize(1920,1080);
        this.setLocationRelativeTo(null);
        this.setVisible(true);
    }
    @Override
    public void paint(Graphics g){
        if(!(cam == null || player == null)){
        g2d = (Graphics2D) g;
        g2d.setColor(new Color(255,255,255));
        g2d.fillRect(0, 0, getWidth(), getHeight());
        g2d.setColor(new Color(0,0,0));
        

        for (GameObject object : World.objects) {
            drawObject(object);
        }
    }
    }
    public void update() {
        this.repaint();
    }

    public void drawObject(GameObject object){
        g2d.setColor(new Color(object.color[0], object.color[1], object.color[2]));
        Point[] vertices = object.getVertices();

        Vector2D[] renderPos = new Vector2D[8];
        for(Point p : vertices){
            renderPos[p.index] = cam.getRenderPos(p);
            if(renderPos[p.index] == null){
                return;
            }
        }
        Face[] faces = object.getToRender(player.position);
        
        for(Face f : faces){
            renderFace(f, renderPos);
        }
        
    }

    public double calculateDistance(Vector3D point){
        return Math.sqrt((player.position.x - point.x) * (player.position.x - point.x) + (player.position.y - point.y) * (player.position.y - point.y) + (player.position.x - point.z) * (player.position.x - point.z));
    }

    public void renderFace(Face f, Vector2D[] renderPos){
        //Here points is of length 4, and carries the 4 vertices of the face
        int[] xPoints = new int[4];
        int[] yPoints = new int[4];

        for(int i = 0; i<4; i++){
            Vector2D thisPoint = renderPos[f.vertices[i].index];
            xPoints[i] = thisPoint.x;
            yPoints[i] = thisPoint.y;
        }
        g2d.fillPolygon(xPoints, yPoints, 4);
    }

    public void renderMesh(Face f, Vector2D[] renderPos){
        g2d.setColor(new Color(255,255,255));
        for(int i = 0; i<3; i++){
            g2d.drawLine(renderPos[f.vertices[i].index].x, renderPos[f.vertices[i].index].y, renderPos[f.vertices[i+1].index].x, renderPos[f.vertices[i+1].index].y);
        }
        g2d.drawLine(renderPos[f.vertices[0].index].x, renderPos[f.vertices[0].index].y, renderPos[f.vertices[3].index].x, renderPos[3].y);
    }
}