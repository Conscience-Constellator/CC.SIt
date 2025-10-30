package DDDTutorial_Modd.D2;

import CC.Encycloped.Abs.Scal.Gom.LOcg_Havr;
import CC.Encycloped.Abs.Scal.Physc.SIt.TMplatd_Atom.TMplatd_Projectn;
import CC.Encycloped.Abs.Scal.Physc.ScrEn;

import java.awt.*;

public class LOc_ShOr
	extends TXt_At_Point
{
	@Override
	public int Get_LOc_Num()
	{return 1;}

	@Override
	public void Draw_Projectn(ScrEn ScrEn,Graphics2D Graphcs,
		TMplatd_Projectn<?,?,? extends TXt_At_Point_Projectn> Projectn,LOcg_Havr Locg,int Ofset)
	{
		double[] VrtX=Locg.Get_LOc(Ofset);
		Draw_String(Graphcs,
			VrtX[0]+","+
			VrtX[1]+","+
			VrtX[2],
			(int)Locg.Get_COrd(0,0),
			(int)Locg.Get_COrd(1,0),
			Get_Colr());
	}

	public LOc_ShOr(Color Colr)
	{super(Colr);}
}