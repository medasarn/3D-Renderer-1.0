import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;
public class PlayerController{
    public Vector3D position = new Vector3D(0, 5, 0);
    KeyBind front = new KeyBind(KeyEvent.VK_W);//z++
    KeyBind back = new KeyBind(KeyEvent.VK_S); //z--
    KeyBind right = new KeyBind(KeyEvent.VK_D); //x++
    KeyBind left = new KeyBind(KeyEvent.VK_A); //x--

    KeyBind camRight = new KeyBind(KeyEvent.VK_E); //x++
    KeyBind camLeft = new KeyBind(KeyEvent.VK_Q); //x--

    KeyBind shift = new KeyBind(KeyEvent.VK_SHIFT);

    double xSpeed = 2;
    double zSpeed = 2;
    double camSens = 5;
    double sprint = 1.5;

    double movementScalar = 0.01;
    double startWalk = System.currentTimeMillis();
    double sprintShake = 3;
    double sprintFreq = 2;
    double walkFreq = 0.5;

    public double direction = 90;
    public PlayerController(MyFrame frame){

        frame.addKeyListener(new KeyListener() {
            @Override
            public void keyTyped(KeyEvent e) {}
            @Override
            public void keyPressed(KeyEvent e) {
                if(e.getKeyCode() == front.keyCode){
                    startWalk = System.currentTimeMillis();
                    front.isClicked = true;
                    back.isClicked = false;
                }
                if(e.getKeyCode() == back.keyCode){
                    startWalk = System.currentTimeMillis();
                    back.isClicked = true;
                    front.isClicked = false;
                }
                if(e.getKeyCode() == left.keyCode){
                    left.isClicked = true;
                    right.isClicked = false;
                }
                if(e.getKeyCode() == right.keyCode){
                    right.isClicked = true;
                    left.isClicked = false;
                }
                if(e.getKeyCode() == camRight.keyCode){
                    camRight.isClicked = true;
                    camLeft.isClicked = false;
                }
                if(e.getKeyCode() == camLeft.keyCode){
                    camRight.isClicked = false;
                    camLeft.isClicked = true;
                }
                if(e.getKeyCode() == shift.keyCode){
                    shift.isClicked = true;
                }
            }
            @Override
            public void keyReleased(KeyEvent e) {
                if(e.getKeyCode() == back.keyCode){
                    back.isClicked = false;
                }
                if(e.getKeyCode() == front.keyCode){
                    front.isClicked = false;
                }
                if(e.getKeyCode() == right.keyCode){
                    right.isClicked = false;
                }
                if(e.getKeyCode() == left.keyCode){
                    left.isClicked = false;
                }
                if(e.getKeyCode() == camRight.keyCode){
                    camRight.isClicked = false;
                }
                if(e.getKeyCode() == camLeft.keyCode){
                    camLeft.isClicked = false;
                }
                if(e.getKeyCode() == shift.keyCode){
                    shift.isClicked = false;
                }
            }
        });
    }

    public void update(){
        int longitudinal = 0;
        int lateral = 0;
        double isShift = 1;
        int camDirection = 0;
        if(camRight.isClicked){
            camDirection = 1;
        }else if(camLeft.isClicked){
            camDirection = -1;
        }
        if(front.isClicked){
            longitudinal = 1;
        }else if(back.isClicked){
            longitudinal = -1;
        }


        if(right.isClicked){
            lateral = 1;
        }else if(left.isClicked){
            lateral = -1;
        }
        if(shift.isClicked){
            isShift = sprint;
        }

        double xChange = (isShift) * xSpeed * (Math.cos(Math.toRadians(direction)) * lateral + Math.sin(Math.toRadians(direction)) * longitudinal);
        double zChange = (isShift) *  zSpeed * (-Math.sin(Math.toRadians(direction)) * lateral + Math.cos(Math.toRadians(direction)) * longitudinal);
        
        position.x += xChange;
        position.z += zChange;
        direction += camDirection * camSens;
        if(direction > 360){
            direction -= 360;
        }
        if(direction < 0){
            direction += 360;
        }
    }
}