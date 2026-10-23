import javax.swing.*;
import java.awt.*;

public class DibujoFigura extends JPanel {
    private int tipo;
    public DibujoFigura() { setPreferredSize(new Dimension(230,230)); setBackground(Color.WHITE); }
    public void setTipo(int tipo) { this.tipo=tipo; repaint(); }
    protected void paintComponent(Graphics original) {
        super.paintComponent(original);
        Graphics2D g=(Graphics2D)original.create();
        g.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        g.setStroke(new BasicStroke(2)); g.setColor(new Color(35,85,130));
        if (tipo==0) {
            g.drawOval(55,40,120,40); g.drawOval(55,160,120,40);
            g.drawLine(55,60,55,180); g.drawLine(175,60,175,180);
        } else if (tipo==1) {
            g.drawOval(45,40,150,150); g.drawOval(45,95,150,40); g.drawOval(95,40,50,150);
        } else if (tipo==2) {
            int[] x={35,145,200,90}, y={165,200,150,125};
            g.drawPolygon(x,y,4);
            for(int i=0;i<4;i++) g.drawLine(115,30,x[i],y[i]);
        } else {
            int w=tipo==3?100:140, h=tipo==3?100:70;
            g.drawRect(30,80,w,h); g.drawRect(65,45,w,h);
            g.drawLine(30,80,65,45); g.drawLine(30+w,80,65+w,45);
            g.drawLine(30,80+h,65,45+h); g.drawLine(30+w,80+h,65+w,45+h);
        }
        g.setColor(Color.DARK_GRAY); g.drawString("Imagen de referencia (sin escala)",18,220); g.dispose();
    }
}
