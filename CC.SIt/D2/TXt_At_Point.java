package DDDTutorial_Modd.D2;

import CC.COd.Finishd;
import CC.COd.Neds_Ovrid;
import static CC.COd.Neds_Ovrid.*;

import DDDTutorial_Modd.D2.Ofsetbl_D2_Drawbl_TMplat.Ofsetbl_D2_Drawbl_TMplat_ConcrEt;
import DDDTutorial_Modd.D2.TXt_At_Point.TXt_At_Point_Projectn;
import CC.Encycloped.Abs.Scal.Gom.LOcg_Havr;
import CC.Encycloped.Abs.Scal.Physc.Colr.Colr_Havr;
import CC.Encycloped.Abs.Scal.Physc.SIt.TMplatd_Atom.TMplatd_Projectn;
import CC.Encycloped.Abs.Scal.Physc.ScrEn;
import CC.$.$Q.$Point;
import static CC.Util.Prim.Point_Havr.Gar_SOrc;
import java.awt.*;
import static CC.Encycloped.Abs.Scal.Physc.SIt.Filr.No_Filr;

public class TXt_At_Point//<
//	Projectn_Typ extends TXt_At_Point_Projectn>
	extends Ofsetbl_D2_Drawbl_TMplat_ConcrEt<TXt_At_Point_Projectn> implements Colr_Havr
{
	@Override
	public int Get_LOc_Num()
	{return 1;}

	@Override
	public void Get_Box(double[] Box,LOcg_Havr LOcg)
	{}
////	@Override
//	public void Get_Box(double[] Box,
//		TMplatd_Projectn<?,?,? extends TXt_At_Point_Projectn> Projectn,Locg_Havr Locg,int Tran)
//	{
//		int
//			X=(int)Locg.Get_Cord(0,0),
//			Y=(int)Locg.Get_Cord(1,0);
//
//		Box[0]=X;
//		Box[1]=X;
//		Box[2]=Y;
//		Box[3]=Y;
//	}
	@Override
	public boolean Is_In(int X,int Y,
		TMplatd_Projectn<?,?,? extends TXt_At_Point_Projectn> Projectn)
	{return false;}

	public $Point<String> String_SOrc;
	private Color Colr;
		@Override @Neds_Ovrid(NEds=No) @Finishd(Is_Finishd=true)
		public Color Get_Colr()
		{return Colr;}
		@Override @Finishd(Is_Finishd=true)
		public void Set_Colr(Color Colr)
		{this.Colr=Colr;}

	public static void Draw_String(Graphics Graphcs,String String,
		int X,
		int Y,
		Color Colr)
	{
		Graphcs.setColor(Colr);
		Graphcs.drawString(String,X,Y);
	}
	@Override @Finishd(Is_Finishd=true)
	public void Draw_Projectn(ScrEn ScrEn,Graphics2D Graphcs,
		TMplatd_Projectn<?,?,? extends TXt_At_Point_Projectn> Projectn,LOcg_Havr Locg,int Tran)
	{
		Draw_String(Graphcs,String_SOrc.$Point(),
			(int)Locg.Get_COrd(0,0),
			(int)Locg.Get_COrd(1,0),
		Colr);
	}

	@Override @Neds_Ovrid(NEds=No) @Finishd(Is_Finishd=true)
	public TXt_At_Point_Projectn MAk_Projectn()
	{return new TXt_At_Point_Projectn(this);}

	@Finishd(Is_Finishd=false)
	public TXt_At_Point(Color Colr)
	{
		super(No_Filr);
		Set_Colr(Colr);
	}
	@Finishd(Is_Finishd=false)
	public TXt_At_Point($Point<String> SOrc,Color Colr)
	{
		this(Colr);
		this.String_SOrc=SOrc;
	}
		@Finishd(Is_Finishd=false)
		public TXt_At_Point(Object SOrc,Color Colr)
		{this(Gar_SOrc(SOrc),Colr);}

	public static class TXt_At_Point_Projectn
		extends Ofsetbl_D2_Drawbl_TMplat_Projectn<TXt_At_Point>
	{
		@Override @Finishd(Is_Finishd=false)
		public void Get_Bordr_Out_Box_StRt(double[] Box)
		{}
		@Override @Finishd(Is_Finishd=false)
		public void Get_Bordr_Out_Box(double[] Box)
		{}

		@Finishd(Is_Finishd=true)
		public TXt_At_Point_Projectn(TXt_At_Point Atom)
		{super(Atom);}
	}
}