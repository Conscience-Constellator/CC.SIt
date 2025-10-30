package DDDTutorial_Modd.D3;

import CC.COd.Finishd;
import CC.COd.Neds_Ovrid;
import static CC.COd.Neds_Ovrid.*;

import CC.Encycloped.Abs.Scal.Physc.Physc_SpAc;
import CC.List.List_Managr;
import DDDTutorial_Modd.D3.Drawbl_LIng.LIng_Projectn.LIn_Drawr;
import DDDTutorial_Modd.D3.Drawbl_LOcg_Usr.Drawbl_LOcg_Usr_Projectn.Drawbl_LOcg_Usr_Projectn_ConcrEt;
import DDDTutorial_Modd.D3.StrEkr.StrEkr_Projectn;
import CC.Encycloped.Abs.Scal.Gom.LOcg_Havr;
import CC.Encycloped.Abs.Scal.Gom.ShAp.Out_Box_Getbl;
import CC.Encycloped.Abs.Scal.Gom.LOcg_By_LOc;
import CC.Encycloped.Abs.Scal.Gom.RL_LOc_Havr;
import CC.Encycloped.Abs.Scal.Gom.RL_LOc_Havr.RL_LOc_Havr_ConcrEt;
import CC.Encycloped.Abs.Scal.Physc.SIt.Filr;
import CC.Encycloped.Abs.Scal.Physc.ScrEn;
import java.awt.*;
import java.util.List;
import static CC.Encycloped.Abs.Org.Comput.Bi.Wrd_GAt.Or;
import static CC.Encycloped.Abs.Scal.Gom.Gom.Hyp;
import static DDDTutorial_Modd.D3.Drawbl_LIng.LIng_Projectn.Draw_Colrd_LIng;
import static CC.List.ArA_X.SlId_Up;
import static java.lang.Math.min;

public class StrEkr
	extends Drawbl_LIng<StrEkr_Projectn>
	implements D3_Drawbl_Atom<StrEkr_Projectn>
{
	@Override @Neds_Ovrid(NEds=No) @Finishd(Is_Finishd=true)
	public final int Get_Dim_Num()
	{return 3;}

	public LIn_Drawr Drawr;
	@Override @Finishd(Is_Finishd=false)
	public Filr Get_Filr()
	{return null;}
	@Override @Finishd(Is_Finishd=false)
	public void Set_Filr(Filr Filr)
	{}
	public List<Color> Colrg;
	@Override @Finishd(Is_Finishd=false)
	public Color LIt_Colr(Color Colr)
	{return Colr;}
	public List_Managr<Color> UpdAtr;
	public RL_LOc_Havr VrtX_SOrc;
		public int MM,N=0;

	@Override @Finishd(Is_Finishd=false)
	public void Draw_Projectn(ScrEn ScrEn,Graphics2D Graphcs,
		StrEkr_Projectn Projectn)
	{
		Draw_Colrd_LIng(Graphcs,
			Projectn.Get_Rapd_LOcg(),
		Drawr,Colrg,N);
	}

	@Override @Finishd(Is_Finishd=false)
	public void UpdAt_Projectn(ScrEn ScrEn,
		StrEkr_Projectn Projectn)
	{
		Projectn.Set_Do_Draw(Or.Int$Bool(Project(ScrEn,Projectn),1));
		SlId_Up(
			((LOcg_By_LOc)Get_Rapd_LOcg()).Get_VrtXg(),
			new RL_LOc_Havr_ConcrEt(Get_SpAc(),
				VrtX_SOrc.Get_Unparntd_CoP()),
			N);
		N=min(N+1,MM);
		UpdAtr.Manag(Colrg,N);
	}

	@Override @Finishd(Is_Finishd=true)
	public double CalculAt_Distnc_Avrg(double[] From)
	{return Hyp(From,VrtX_SOrc.Get_LOc_CoP_As_ArA());}
	@Override @Finishd(Is_Finishd=true)
	public void Get_Avrg_LOc(double[] LOc)
	{VrtX_SOrc.Get_LOc_CoP_As_ArA(LOc);}
	//<editor-fold desc="Box">
	@Override @Finishd(Is_Finishd=true)
	public void Get_Bordr_Out_Box_StRt(double[] Box)
	{Out_Box_Getbl.UpdAt_Out_Box(Box,VrtX_SOrc.Get_LOc_CoP_As_ArA());}
	@Override @Finishd(Is_Finishd=true)
	public void Get_Bordr_Out_Box(double[] Box)
	{Out_Box_Getbl.UpdAt_Out_Box_StRt(Box,VrtX_SOrc.Get_LOc_CoP_As_ArA());}
	//</editor-fold>

	@Override @Finishd(Is_Finishd=true)
	public StrEkr_Projectn MAk_Projectn()
	{return new StrEkr_Projectn(this);}

	@Finishd(Is_Finishd=false)
	public StrEkr(Polyhedron Parnt,
		LIn_Drawr Drawr,List<Color> Colrg,List_Managr<Color> UpdAtr,
		RL_LOc_Havr VrtX_SOrc,int MM)
	{
		super();
		Set_Parnt(Parnt);
		Set_Rapd_LOcg(new LOcg_By_LOc(Get_SpAc(),MM));
		this.VrtX_SOrc=VrtX_SOrc;
		this.MM=MM-1;
		this.Drawr=Drawr;
		this.Colrg=Colrg;
		this.UpdAtr=UpdAtr;

		this.Set_Is_Visbl(true);
		this.Set_Is_TRgetbl(false);
	}

	public class StrEkr_Projectn
		extends Drawbl_LOcg_Usr_Projectn_ConcrEt<LOcg_Havr<Physc_SpAc>,StrEkr>
		implements D3_Projectn<StrEkr>
	{
		@Override @Finishd(Is_Finishd=false)
		public void UpdAt_New()
		{super.UpdAt_New();}
		@Override @Finishd(Is_Finishd=false)
		public boolean Is_In(int X,int Y)
		{return false;}

		@Finishd(Is_Finishd=true)
		public StrEkr_Projectn(StrEkr Atom)
		{super(Atom);}
	}
}