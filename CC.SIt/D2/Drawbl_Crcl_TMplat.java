package DDDTutorial_Modd.D2;

import CC.COd.Finishd;
import CC.COd.Neds_Ovrid;
import static CC.COd.Neds_Ovrid.*;

import CC.Encycloped.Abs.Scal.Physc.ScrEn;
import DDDTutorial_Modd.D2.D2_Drawbl_TMplat.D2_Drawbl_TMplat_ConcrEt;
import CC.Encycloped.Abs.Scal.Gom.LOcg_Havr;
import CC.Encycloped.Abs.Scal.Physc.SIt.Filr;
import CC.Encycloped.Abs.Scal.Physc.SIt.TMplatd_Atom.TMplatd_Projectn;

import java.awt.*;
import static CC.Math.SIn.UnsIn;
import static CC.Encycloped.Abs.Scal.Gom.Gom.Hyp;
import static CC.UI.ConsOl.Print;
import static java.lang.System.out;
/**Figr out Y it doesnt rcognIs w/o import*/
import DDDTutorial_Modd.D2.Drawbl_Crcl_TMplat.Drawbl_Crcl;

public class Drawbl_Crcl_TMplat
	extends D2_Drawbl_TMplat_ConcrEt<Drawbl_Crcl>
	implements Ofsetbl_D2_Drawbl_TMplat<Drawbl_Crcl>
{
	@Override @Neds_Ovrid(NEds=No) @Finishd(Is_Finishd=false)
	public final int Get_LOc_Num()
	{return 1;}
	public int LNg;
		@Override @Finishd(Is_Finishd=false)
		public void Get_Box(double[] Box,LOcg_Havr Locg)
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
		public boolean Is_In(
			int X,int Y,
		TMplatd_Projectn<?,?,? extends Drawbl_Crcl> Projectn)
		{
			LOcg_Havr Locg=Projectn.Get_Rapd_LOcg();
			out.println("Crcl.Is_In");
			X-=(int)Locg.Get_COrd(0,0);
			Y-=(int)Locg.Get_COrd(1,0);

			return Print(Print(Hyp(X,Y))<((int)Print(1,"LNg",LNg)/Print(Projectn.Get_TMplat_Projectn().Get_Distnc())));
		}
	@Finishd(Is_Finishd=false)
	public static void Draw_Crcl(Graphics2D Graphcs,
		int X,int Y,int LNg,Color Colr)
	{
//		out.println("X:"+X+",Y:"+Y+",LNg:"+LNg);

		Graphcs.setColor(Colr);
		Graphcs.fillOval(X,Y,LNg,LNg);
	}
	public static void Draw_Ring(Graphics2D Graphcs,
		int X,int Y,int LNg,Color Colr)
	{
//		out.println("X:"+X+",Y:"+Y+",LNg:"+LNg);

		Graphcs.setColor(Colr);
		Graphcs.drawOval(X,Y,LNg,LNg);
	}
	@Override @Neds_Ovrid(NEds=No) @Finishd(Is_Finishd=false)
	public void Draw_Projectn(ScrEn ScrEn,Graphics2D Graphcs,
		TMplatd_Projectn<?,?,? extends Drawbl_Crcl> Projectn,LOcg_Havr LOcg,int Ofset)
	{
		double Distnc=
//			Unsin(LOcg.CalculAt_COrd_Avrg(2));
			LOcg.CalculAt_Distnc_Avrg(ScrEn.LOc_Cach);
		if(Distnc!=0)
		{
			int LNg=(int)((this.LNg/Distnc)*ScrEn.Zoom);
			float Rad=LNg/2F;
			int
				X=(int)(LOcg.Get_COrd(0,Ofset)-Rad),
				Y=(int)(LOcg.Get_COrd(1,Ofset)-Rad);

			if(Get_Filr() instanceof Bound_Colr_Filr Filr_)
			{
				Draw_Crcl(Graphcs,X,Y,LNg,Filr_.Get_Colr());
				Color Colr=ScrEn.Get_OutlIn_Colr(Filr_.Get_Colr());
				if(Colr!=null)
				{Draw_Ring(Graphcs,X,Y,LNg,Colr);}
			}
		}
	}

	@Override @Finishd(Is_Finishd=true)
	public Drawbl_Crcl MAk_Projectn()
	{return new Drawbl_Crcl(this);}

	@Finishd(Is_Finishd=true)
	public Drawbl_Crcl_TMplat(int LNg,Filr Filr)
	{
		super(Filr);
		this.LNg=LNg;
	}

	public static class Drawbl_Crcl
		extends Ofsetbl_D2_Drawbl_TMplat_Projectn<Drawbl_Crcl_TMplat>
	{
		@Override @Finishd(Is_Finishd=false)
		public void Get_Bordr_Out_Box_StRt(double[] Box)
		{}
		@Override @Finishd(Is_Finishd=false)
		public void Get_Bordr_Out_Box(double[] Box)
		{}

		@Finishd(Is_Finishd=true)
		public Drawbl_Crcl(Drawbl_Crcl_TMplat TMplat)
		{super(TMplat);}
	}
}