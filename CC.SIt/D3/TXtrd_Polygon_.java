package DDDTutorial_Modd.D3;

import java.awt.*;
import java.awt.geom.Rectangle2D;
import java.awt.image.BufferedImage;
import java.io.File;
import javax.imageio.ImageIO;
import javax.swing.*;

public class TXtrd_Polygon_ extends JPanel
{
	public static BufferedImage TSt_Img;
	static
	{
		try {
			String
				Icon="C:\\Users\\Consc\\Desktop\\Entity\\Conscience Constellator\\About\\Icon\\Color unary binary trinary.jpg",
				TXtr_2="C:\\Users\\Consc\\Downloads\\Paint\\Minecraft model 2.png";
			TSt_Img= ImageIO.read(new File(TXtr_2));
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	@Override
	protected void paintComponent(Graphics Graphcs)
	{
		super.paintComponent(Graphcs);
		Graphics2D g2d=(Graphics2D)Graphcs;

		if(TSt_Img!=null)
		{
			Rectangle2D rect = new Rectangle2D.Double(0, 0, TSt_Img.getWidth(), TSt_Img.getHeight());
			TexturePaint texturePaint = new TexturePaint(TSt_Img, rect);

			g2d.setPaint(texturePaint);

			// Polygon
			int[] xPoints = {50, 150, 100};
			int[] yPoints = {200, 200, 300};
			g2d.fillPolygon(xPoints, yPoints, xPoints.length);

			// Complex polygon
			int[] xPoints2 = {200, 250, 300, 350, 300, 250};
			int[] yPoints2 = {200, 150, 200, 250, 300, 250};
			g2d.fillPolygon(xPoints2, yPoints2, xPoints2.length);
		}else if(false){
			Rectangle2D rect=new Rectangle2D.Double(0,0,TSt_Img.getWidth(),TSt_Img.getHeight());
			TexturePaint texturePaint=new TexturePaint(TSt_Img,rect);

			g2d.setPaint(texturePaint);

			int[] xPoints={50,450,450,50};
			int[] yPoints={50,50,450,450};
			int nPoints=xPoints.length;

			// Fill the polygon with the texture
			g2d.fillPolygon(xPoints,yPoints,nPoints);
		}
		if(false)
		{
			Rectangle2D rect = new Rectangle2D.Double(0, 0, TSt_Img.getWidth(), TSt_Img.getHeight());
			TexturePaint texturePaint = new TexturePaint(TSt_Img, rect);

			g2d.setPaint(texturePaint);

			// Define the polygon points
			int[] xPoints = {50, 150, 150, 50};
			int[] yPoints = {50, 50, 150, 150};
			int nPoints = xPoints.length;

			// Fill the polygon with the texture
			g2d.fillPolygon(xPoints, yPoints, nPoints);
		}
	}

	public static void main(String[] args)
	{
		JFrame frame = new JFrame("Textured Polygon Example");
		frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		frame.add(new TXtrd_Polygon_());
		frame.setSize(300, 300);
		frame.setLocationRelativeTo(null);
		frame.setVisible(true);
	}
}