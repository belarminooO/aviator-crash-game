package Inputs;

import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;

public class KeyboardInputs implements KeyListener {
    @Override
    public void keyTyped(KeyEvent e) {

    }

    @Override
    public void keyPressed(KeyEvent e) {

    }

    @Override
    public void keyReleased(KeyEvent e) {
        switch (e.getKeyCode()){
            case KeyEvent.VK_A:
                System.out.printf("tecla A precissionada");
                break;
            case KeyEvent.VK_B:
                System.out.println("tecla B precissionada");
                break;
            case KeyEvent.VK_C:
                System.out.println("tecla C precissionada");
                break;
            case KeyEvent.VK_D:
                System.out.println("tecla D precissionada");
                break;
            case KeyEvent.VK_E:
                System.out.println("tecla E precissionada");
                break;
            case KeyEvent.VK_F:
                System.out.println("tecla F precissionada");
                break;
            case KeyEvent.VK_G:
                System.out.println("tecla G precissionada");
                break;
            case KeyEvent.VK_H:
                System.out.println("tecla H precissionada");
                break;
            case KeyEvent.VK_I:
                System.out.println("tecla I precissionada");
                break;
            case KeyEvent.VK_J:
                System.out.println("tecla J precissionada");
                break;
            case KeyEvent.VK_K:
                System.out.println("tecla K precissionada");
                break;
            case KeyEvent.VK_L:
                System.out.println("tecla L precissionada");
                break;
            case KeyEvent.VK_M:
                System.out.println("tecla M precissionada");
                break;
            case KeyEvent.VK_N:
                System.out.println("tecla N precissionada");
                break;
            case KeyEvent.VK_O:
                System.out.println("tecla O precissionada");
                break;
            case KeyEvent.VK_P:
                System.out.println("tecla P precissionada");
                break;
            case KeyEvent.VK_Q:
                System.out.println("tecla Q precissionada");
                break;
            case KeyEvent.VK_R:
                System.out.println("tecla R precissionada");
                break;
            case KeyEvent.VK_S:
                System.out.println("tecla S precissionada");
                break;
            case KeyEvent.VK_T:
                System.out.println("tecla T precissionada");
                break;
            case KeyEvent.VK_U:
                System.out.println("tecla U precissionada");
                break;
            case KeyEvent.VK_V:
                System.out.println("tecla V precissionada");
                break;
            case KeyEvent.VK_W:
                System.out.println("tecla W precissionada");
                break;
            case KeyEvent.VK_X:
                System.out.println("tecla X precissionada");
                break;
            case KeyEvent.VK_Y:
                System.out.println("tecla Y precissionada");
                break;
            case KeyEvent.VK_Z:
                System.out.println("tecla Z precissionada");
                break;

        }

    }
}
