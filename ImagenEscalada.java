package es.cfgsdam.di.fittracker;

import java.awt.Graphics;
import java.awt.Image;
import java.net.URL;
import javax.swing.ImageIcon;
import javax.swing.JPanel;

/**
 *
 * @author pauhb
 */
public class ImagenEscalada extends JPanel {
    
    private Image imagen=null;
    
    public ImagenEscalada( URL ruta ){
        imagen = new ImageIcon(ruta).getImage();
    }
    
    @Override
    protected void paintComponent( Graphics g){
        super.paintComponent(g);
        if ( imagen != null ){
            g.drawImage(imagen, 0, 0,getWidth(), getHeight(), this);
        }
    }
    
}
