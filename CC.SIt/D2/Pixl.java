package DDDTutorial_Modd.D2;

import CC.COd.Finishd;
import CC.COd.Neds_Ovrid;
import static CC.COd.Neds_Ovrid.*;

import CC.Encycloped.Abs.Scal.Physc.ScrEn;
import DDDTutorial_Modd.D2.D2_Drawbl_TMplat.D2_Drawbl_TMplat_Projectn;
import CC.Encycloped.Abs.Scal.Gom.LOcg_Havr;
import CC.Encycloped.Abs.Scal.Physc.Colr.Colr_Havr;
import DDDTutorial_Modd.D2.D2_Drawbl_TMplat.D2_Drawbl_TMplat_ConcrEt;
import CC.Encycloped.Abs.Scal.Physc.SIt.TMplatd_Atom.TMplatd_Projectn;

import java.awt.*;
import static DDDTutorial_Modd.D2.LIn_TMplat.Draw_LIn;

public class Pixl
	extends D2_Drawbl_TMplat_ConcrEt<D2_Drawbl_TMplat_Projectn>
	implements Colr_Havr
{
	@Override @Finishd(Is_Finishd=true)
	public final int Get_LOc_Num()
	{return 1;}
	@Override @Finishd(Is_Finishd=true)
	public void Get_Box(double[] Box,LOcg_Havr LOcg)
	{
		int
			X=(int)LOcg.Get_COrd(0,0),
			Y=(int)LOcg.Get_COrd(1,0);

		Box[0]=X;
		Box[1]=X+1;
		Box[2]=Y;
		Box[3]=Y+1;
	}
	@Finishd(Is_Finishd=true)
	public static boolean SAm(
		int AX,int AY,
		int BX,int BY)
	{
		return
			(AX==BX)&&
			(AY==BY);
	}
	@Override @Finishd(Is_Finishd=true)
	public boolean Is_In(
		int X,int Y,
		LOcg_Havr LOcg)
	{
		return SAm(
			X,Y,
			(int)LOcg.Get_COrd(0,0),(int)LOcg.Get_COrd(1,0));
	}
		@Override @Finishd(Is_Finishd=true)
		public boolean Is_In(
			int X,int Y,
			TMplatd_Projectn<?,?,? extends D2_Drawbl_TMplat_Projectn> Projectn)
		{return Is_In(X,Y,Projectn.Get_Rapd_LOcg());}

	private Color Colr;
		@Override @Neds_Ovrid(NEds=No) @Finishd(Is_Finishd=true)
		public final Color Get_Colr()
		{return Colr;}
		@Override @Finishd(Is_Finishd=true)
		public void Set_Colr(Color Colr)
		{this.Colr=Colr;}
	@Finishd(Is_Finishd=false)
	public static void Draw_Pixl(Graphics2D Graphcs,
		int X,
		int Y,
	Color Colr)
	{
		Draw_LIn(Graphcs,
			X,Y,
			X,Y,
			Colr);
	}
	@Override @Finishd(Is_Finishd=true)
	public void Draw_Projectn(ScrEn ScrEn,Graphics2D Graphcs,
		TMplatd_Projectn<?,?,? extends D2_Drawbl_TMplat_Projectn> Projectn)
	{
		LOcg_Havr LOcg=Projectn.Get_BAs_LOcg_Havr();

		Draw_Pixl(Graphcs,
			(int)LOcg.Get_COrd(0,0),
			(int)LOcg.Get_COrd(1,0),
			Get_Colr());
	}

	@Override @Finishd(Is_Finishd=false)
	public void UpdAt_Projectn(ScrEn ScrEn,
		TMplatd_Projectn<?,?,? extends D2_Drawbl_TMplat_Projectn> Projectn)
	{}

	@Override @Finishd(Is_Finishd=false)
	public D2_Drawbl_TMplat_Projectn MAk_Projectn()
	{return null;}

	@Finishd(Is_Finishd=true)
	public Pixl(Color Colr)
	{super(Colr);}
}