package DDDTutorial_Modd.D2;

import java.awt.*;

public class Rectangl
{
	public static void Draw_Rectangl(Graphics Graphcs,
		int X,int Y,
		int X_LNg,int Y_LNg,
	Color Colr)
	{
		Graphcs.setColor(Colr);
		Graphcs.fillRect(X,Y,X_LNg,Y_LNg);
	}
	public static void Draw_Rectangl_OutlIn(Graphics Graphcs,
		int X,int Y,
		int X_LNg,int Y_LNg,
	Color Colr)
	{
		Graphcs.setColor(Colr);
		Graphcs.drawRect(X,Y,X_LNg,Y_LNg);
	}
}