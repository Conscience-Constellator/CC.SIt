package DDDTutorial_Modd.D2;

import CC.COd.Finishd;

import CC.Encycloped.Abs.Scal.Physc.ScrEn;
import DDDTutorial_Modd.D2.D2_Drawbl_TMplat.D2_Drawbl_TMplat_ConcrEt;
import DDDTutorial_Modd.D3.Drawbl_LIng.LIng_Projectn.LIn_Drawr;
import CC.$.Q$Q.Int1$1;
import CC.Encycloped.Abs.Scal.Gom.LOcg_Havr;
import CC.Encycloped.Abs.Scal.Physc.SIt.TMplatd_Atom.TMplatd_Projectn;

import java.awt.*;
import java.util.List;
import static DDDTutorial_Modd.D3.Drawbl_LIng.LIng_Projectn.Draw_Colrd_LIng;
import static CC.List.ArA_X.SlId_Up;
import static CC.Encycloped.Abs.Scal.Physc.SIt.Filr.No_Filr;
import static java.lang.Math.min;

public class ScrEn_StrEkr
	extends D2_Drawbl_TMplat_ConcrEt
{
	public LIn_Drawr Drawr;
	public List<Color> Colrg;

	@Override @Finishd(Is_Finishd=true)
	public int Get_LOc_Num()
	{return Colrg.size();}

	@Override @Finishd(Is_Finishd=false)
	public void Get_Box(double[] Box,LOcg_Havr LOcg)
	{}
	@Override @Finishd(Is_Finishd=false)
	public boolean Is_In(int X,int Y,
		TMplatd_Projectn Projectn)
	{return false;}
	public int[] X,Y;
		public int MM,N=0;
		public Int1$1 Mod;

	@Override @Finishd(Is_Finishd=false)
	public void Draw_Projectn(ScrEn ScrEn,Graphics2D Graphcs,
		TMplatd_Projectn LOcg)
	{
		SlId_Up(this.X,(int)LOcg.Get_COrd(0,0),N);
		SlId_Up(this.Y,(int)LOcg.Get_COrd(1,0),N);
		N=min(N+1,MM);
		Draw_Colrd_LIng(Graphcs,
			this.X,
			this.Y,
		Drawr,Colrg,N);
	}

	@Override @Finishd(Is_Finishd=false)
	public void UpdAt_Projectn(ScrEn ScrEn,
		TMplatd_Projectn Projectn)
	{}

	@Override @Finishd(Is_Finishd=false)
	public Projectn MAk_Projectn()
	{return null;}

	@Finishd(Is_Finishd=false)
	public ScrEn_StrEkr(LIn_Drawr Drawr,List<Color> Colrg,int MM)
	{
		super(No_Filr);
		this.X=new int[MM];
		this.Y=new int[MM];
		this.MM=MM-1;
		this.Drawr=Drawr;
		this.Colrg=Colrg;
	}
}