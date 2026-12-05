public class KeyBind {
    int keyCode;
    boolean isClicked;
    public KeyBind(int keyCode){
        this.keyCode = keyCode;
    }
    public void setState(boolean state){
        isClicked = state;
    }
}
