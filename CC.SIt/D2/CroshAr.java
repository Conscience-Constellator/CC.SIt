package DDDTutorial_Modd.D2;

import CC.Encycloped.Abs.Scal.Physc.ScrEn;
import java.awt.*;

public class CroshAr
{
	public int Rad;
	public Color Colr;
		public Color Get_Colr(){return Colr;}
		public void Set_Colr(Color Colr){this.Colr=Colr;}
	public double[] LOc=new double[2];

	public static void Draw_CroshAr(Graphics Graphcs,int X,int Y,int Rad,Color Colr)
	{
		Graphcs.setColor(Colr);
		Graphcs.drawLine(
			X-Rad,Y,
			X+Rad,Y
		);
		Graphcs.drawLine(
			X,Y-Rad,
			X,Y+Rad
		);
	}
	public void Draw(ScrEn ScrEn,Graphics Graphcs)
	{
		Draw_CroshAr(Graphcs,
			(int)LOc[0],
			(int)LOc[1],
		Rad,Get_Colr());
	}

	public CroshAr(int Rad,Color Colr)
	{
		this.Rad=Rad;
		Set_Colr(Colr);
	}
}
