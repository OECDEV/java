import java.awt.*;
import javax.swing.*; //클래스와 이벤트 리스너를 import
import java.awt.event.*;
import javax.swing.JFrame;
class MyFrame extends JFrame implements MouseListener, MouseMotionListener {
	public MyFrame() {
		setTitle("MouseEvent");
		setSize(300,200);
		setDefaultCloseOperation(JFrame. EXIT_ON_CLOSE);
		
		JPanel panel = new JPanel();
		panel.addMouseListener(this);
		panel.addMouseMotionListener(this);//붙이기
		add(panel);
		setVisible(true);
	}
	public void mouseMoved(MouseEvent e) {
		
	}
	public void mouseClicked(MouseEvent e) {
		
	}
	public void mouseEntered(MouseEvent e) {
		
	}
	public void mouseExited(MouseEvent e) {
		
	}
	public void mousePressed(MouseEvent e) {
		
	}
	public void mouseReleased(MouseEvent e) {
		
	}
	
	public void mouseDragged(MouseEvent e) {
		
	}
	
}

public class MouseTest {
	public static void main(String args[]) {
		MouseTest f = new MouseTest();
		new MyFrame();
	}
}
