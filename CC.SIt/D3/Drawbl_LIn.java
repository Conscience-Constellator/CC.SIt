package DDDTutorial_Modd.D3;

import CC.COd.Finishd;
import CC.COd.Neds_Ovrid;
import static CC.COd.Neds_Ovrid.*;

import CC.Encycloped.Abs.Scal.Physc.Physc_SpAc;
import CC.Encycloped.Abs.Scal.Physc.ScrEn;
import DDDTutorial_Modd.D3.Drawbl_LOcg_Usr.Drawbl_LOcg_Usr_ConcrEt;
import DDDTutorial_Modd.D3.Drawbl_LOcg_Usr.Drawbl_LOcg_Usr_Projectn;
import CC.Encycloped.Abs.Scal.Physc.SIt.Filr;
import CC.Encycloped.Abs.Scal.Gom.LOcg_By_LOc;
import CC.Encycloped.Abs.Scal.Gom.RL_LOc_Havr;
import CC.Encycloped.Abs.Scal.Gom.LOcg_Havr;

import java.awt.*;

import static DDDTutorial_Modd.Util.Nul_Chek;

public class Drawbl_LIn
	 extends Drawbl_LOcg_Usr_ConcrEt<LOcg_Havr<Physc_SpAc>,Drawbl_LOcg_Usr_Projectn>
	implements Fild_Area<Drawbl_LOcg_Usr_Projectn>
{
	@Finishd(Is_Finishd=true)
	private Filr Filr;
		@Override @Neds_Ovrid(NEds=No) @Finishd(Is_Finishd=true)
		public Filr Get_Filr()
		{return Filr;}
		@Override @Finishd(Is_Finishd=false)
		public void Set_Filr(Filr Filr)
		{this.Filr=Nul_Chek(Filr);}

	@Override @Finishd(Is_Finishd=false)
	public Color LIt_Colr(Color Colr)
	{return Colr;}
	@Override @Finishd(Is_Finishd=false)
	public void Draw_Projectn(ScrEn ScrEn,Graphics2D Graphcs,
		Drawbl_LOcg_Usr_Projectn Projectn)
	{
//		Filr.Draw_LIn(ScrEn,Graphcs,
//			(int)Projectn.Get_Cord(0,0),(int)Projectn.Get_Cord(1,0),
//			(int)Projectn.Get_Cord(0,1),(int)Projectn.Get_Cord(1,1));
	}

	@Override @Finishd(Is_Finishd=false)
	public Drawbl_LOcg_Usr_Projectn MAk_Projectn()
	{return null;}

	@Finishd(Is_Finishd=false)
	public Drawbl_LIn(
		RL_LOc_Havr A,
		RL_LOc_Havr B,
		Object Filr_Sorc,
		boolean Is_Visbl)
	{
		super(new LOcg_By_LOc(A,B),Is_Visbl);
		Set_Filr(Filr_Sorc);
	}
		@Finishd(Is_Finishd=true)
		public Drawbl_LIn(
			RL_LOc_Havr A,
			RL_LOc_Havr B,
			Object Filr_Sorc)
		{this(A,B,Filr_Sorc,true);}
}