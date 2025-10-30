package DDDTutorial_Modd.D2;

import java.awt.*;

public class AWT_X
{
	public static Polygon MAk_Polygon(int VrtX_Num)
	{
		return new Polygon(
			new int[VrtX_Num],
			new int[VrtX_Num],
			VrtX_Num);
	}
	public static void Set_VrtX(Polygon Polygon,int IndX,int X,int Y)
	{
		Polygon.xpoints[IndX]=X;
		Polygon.ypoints[IndX]=Y;
	}
		public static void Set_VrtX(Polygon Polygon,int IndX,double X,double Y)
		{Set_VrtX(Polygon,IndX,(int)X,(int)Y);}
}