package DDDTutorial_Modd.D2;

import CC.Encycloped.Abs.Scal.Physc.SIt.Drawbl_TMplat.Drawbl_TMplat_ConcrEt;
import DDDTutorial_Modd.D2.LIn_TMplat.LIn_Projectn;
import CC.Encycloped.Abs.Scal.Gom.LOcg_Havr;
import CC.Encycloped.Abs.Scal.Gom.RL_LOc_Havr;
import CC.Encycloped.Abs.Scal.Physc.SIt.TMplatd_Atom.TMplatd_Projectn;
import CC.Encycloped.Abs.Scal.Physc.ScrEn;

import java.awt.*;

public class	LIn_TMplat
	 extends Drawbl_TMplat_ConcrEt<LIn_Projectn>
{
	@Override
	public int Get_LOc_Num()
	{return 2;}

	@Override
	public void Get_Box(double[] Box,LOcg_Havr Locg)
	{
		;
	}
	@Override
	public boolean Is_In(int X,int Y,
		TMplatd_Projectn<?,?,? extends LIn_Projectn> Projectn)
	{return false;}
	@Override
	public boolean Is_In(int X,int Y,
		LOcg_Havr Locg)
	{return false;}

	public RL_LOc_Havr A,B;
		public static void Draw_LIn(Graphics2D Graphcs,
			int AX,int AY,
			int BX,int BY,
			Color Colr)
		{
			Graphcs.setColor(Colr);
			Graphcs.drawLine(
				AX,AY,
				BX,BY);
		}
		public static void Draw_LIng
		(Graphics Graphcs,
			int[] X,int[] Y,
		Color Colr)
		{
			Graphcs.setColor(Colr);
			Graphcs.drawPolyline(X,Y,X.length);
		}
		@Override
		public void Draw_Projectn(ScrEn ScrEn,Graphics2D Graphcs,
			TMplatd_Projectn<?,?,? extends LIn_Projectn> Projectn)
		{
			;
		}

	@Override
	public void UpdAt_Projectn(ScrEn ScrEn,
		TMplatd_Projectn<?,?,? extends LIn_Projectn> Projectn)
	{}

	@Override
	public LIn_Projectn MAk_Projectn()
	{return new LIn_Projectn(this);}

	public LIn_TMplat(Object Filr_Sorc)
	{super(Filr_Sorc);}

	public static class LIn_Projectn
		extends Drawbl_TMplat_Projectn<LIn_TMplat>
	{
		@Override
		public void Get_Bordr_Out_Box_StRt(double[] Box)
		{}
		@Override
		public void Get_Bordr_Out_Box(double[] Box)
		{}
		@Override
		public int Get_Dim_Num()
		{return 0;}

		public LIn_Projectn(LIn_TMplat LIn)
		{super(LIn);}
	}
}