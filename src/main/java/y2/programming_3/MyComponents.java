package y2.programming_3;

import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.awt.geom.RoundRectangle2D;
import javax.swing.*;
import javax.swing.border.EmptyBorder;

import static javax.swing.BorderFactory.createEmptyBorder;

public class MyComponents {}

class MyButton extends JButton {
    Font font = new Font("American Typewriter", Font.BOLD, 17);
    private int cornerRadius = 30;
    MyLabel label;
    public MyButton(String s, int radius) {
        cornerRadius = radius;
        defaultSettings(s);
    }
    public MyButton(String s) {
        defaultSettings(s);
    }
    void defaultSettings(String s) {
        label = new MyLabel(s);
        label.setFont(font);
        label.setSize(getWidth(),getHeight());
        label.setVerticalAlignment(JLabel.CENTER);
        label.setHorizontalAlignment(JLabel.CENTER);
        add(label);
        setMargin(new Insets(0, 0, 0, 0));
        setBorder(new EmptyBorder(0,0,0,0));
        setOpaque(false);
        setBackground(new Color(0,180,0));
        setFocusable(false);
        addMouseListener(new MouseAdapter() {
            public void mouseEntered(MouseEvent evt) {   
                setSize(getWidth() + 6, getHeight() + 6);
                label.setSize(getWidth() + 6, getHeight() + 6);
                int sz = label.getFont().getSize();
                label.setFont(new Font("American Typewriter", Font.BOLD, sz+2));
                setLocation(getX() - 3, getY() - 3);
                label.setLocation(-2,-3);
            }
            public void mouseExited(MouseEvent evt) {
                setSize(getWidth() - 6, getHeight() - 6);
                label.setSize(getWidth() - 6, getHeight() - 6);
                int sz = label.getFont().getSize();
                label.setFont(new Font("American Typewriter", Font.BOLD, sz-2));
                setLocation(getX() + 3, getY() + 3);
                label.setLocation(-2,-3);
            }
        });
    }
    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        Dimension arcs = new Dimension(cornerRadius, cornerRadius);
        Graphics2D graphics = (Graphics2D) g;
        int width = getWidth();
        int height = getHeight();
        graphics.setColor(getBackground());
        graphics.fillRoundRect(0, 0, width-1, height-1, arcs.width, arcs.height); //paint background
        graphics.setColor(getForeground());
        graphics.drawRoundRect(0, 0, width-1, height-1, arcs.width, arcs.height); //paint border
        label.setBounds(-2,-3,width,height);
    }
}

class MyPanel extends JPanel {
    private int cornerRadius = 0;
    public MyPanel(int radius) {
        this();
        cornerRadius = radius;
    }
    public MyPanel() {
        defaultSettings();
    }
    void defaultSettings() {
        setLayout(null);
        setBackground(Color.WHITE);
        setOpaque(false);
    }
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        Dimension arcs = new Dimension(cornerRadius, cornerRadius);
        Graphics2D graphics = (Graphics2D) g;
        int width = getWidth();
        int height = getHeight();
        graphics.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        graphics.setColor(getBackground());
        graphics.fillRoundRect(0, 0, width-1, height-1, arcs.width, arcs.height); //paint background
        graphics.setColor(getForeground());
        graphics.drawRoundRect(0, 0, width-1, height-1, arcs.width, arcs.height); //paint border
    }
    void finalCode() {
        setVisible(true);
    }
}


class MyTextField extends JTextField {
    private Shape shape;
    public MyTextField() {
        defaultSettings();
    }
    void defaultSettings() {
        setFont(new Font("American Typewriter", Font.BOLD, 17));
        setOpaque(false);
        setBackground(new Color(255,255,255));
    }
    protected void paintComponent(Graphics g) {
        g.setColor(getBackground());
        g.fillRoundRect(0, 0, getWidth()-1, getHeight()-1, 15, 15);
        super.paintComponent(g);
   }
   protected void paintBorder(Graphics g) {
        g.setColor(getForeground());
        g.drawRoundRect(0, 0, getWidth()-1, getHeight()-1, 15, 15);
   }
   public boolean contains(int x, int y) {
        if (shape == null || !shape.getBounds().equals(getBounds())) {
            shape = new RoundRectangle2D.Float(0, 0, getWidth()-1, getHeight()-1, 15, 15);
        }
        return shape.contains(x, y);
   }
}

class MyScroll extends JScrollPane {
    MyScroll(JPanel P) {
        super(P);
        setHorizontalScrollBarPolicy(JScrollPane.HORIZONTAL_SCROLLBAR_NEVER);
        setVerticalScrollBarPolicy(JScrollPane.VERTICAL_SCROLLBAR_AS_NEEDED);
        setComponentOrientation(ComponentOrientation.RIGHT_TO_LEFT);
        setBorder(createEmptyBorder());
        setBounds(0 , 0 , 900 , 870);
        getVerticalScrollBar().setUnitIncrement(20);
    }
}

class MyLabel extends JLabel{
    MyLabel(String s) {
        super(s);
        setFont(new Font("", Font.BOLD, 15));
        setForeground(Color.WHITE);
        setVerticalAlignment(JLabel.CENTER);
        setHorizontalAlignment(JLabel.CENTER);
    }
}