package DDDTutorial_Modd.D2;

import CC.COd.Finishd;

import CC.Encycloped.Abs.Scal.Physc.ScrEn;
import DDDTutorial_Modd.D2.D2_Drawbl_TMplat.D2_Drawbl_TMplat_ConcrEt;
import DDDTutorial_Modd.D2.D2_Drawbl_TMplat.D2_Drawbl_TMplat_Projectn;
import CC.Encycloped.Abs.Scal.Gom.LOcg_Havr;
import CC.Encycloped.Abs.Scal.Physc.SIt.TMplatd_Atom.TMplatd_Projectn;

import java.awt.*;

public class WApoint<
	Projectn_Typ extends D2_Drawbl_TMplat_Projectn>
	extends D2_Drawbl_TMplat_ConcrEt<Projectn_Typ>
{
	@Override @Finishd(Is_Finishd=true)
	public int Get_LOc_Num()
	{return 1;}

	@Override @Finishd(Is_Finishd=false)
	public void Get_Box(double[] Box,
		LOcg_Havr Locg)
	{
		int
			X=(int)Locg.Get_COrd(0,0),
			Y=(int)Locg.Get_COrd(1,0);

		Box[0]=X;
		Box[1]=X;
		Box[2]=Y;
		Box[3]=Y;
	}
	@Override @Finishd(Is_Finishd=false)
	public boolean Is_In(int X,int Y,
		TMplatd_Projectn<?,?,? extends Projectn_Typ> Projectn)
	{return false;}

	@Override @Finishd(Is_Finishd=false)
	public Projectn_Typ MAk_Projectn()
	{return null;}

	@Override @Finishd(Is_Finishd=false)
	public void Draw_Projectn(ScrEn ScrEn,Graphics2D Graphcs,
		TMplatd_Projectn<?,?,? extends Projectn_Typ> Projectn)
	{}
	@Override @Finishd(Is_Finishd=false)
	public void UpdAt_Projectn(ScrEn ScrEn,
		TMplatd_Projectn<?,?,? extends Projectn_Typ> Projectn)
	{}

	public WApoint(Object Filr_SOrc)
	{super(Filr_SOrc);}
}