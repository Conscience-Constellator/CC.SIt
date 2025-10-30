package DDDTutorial_Modd.D3;

import CC.COd.Finishd;
import CC.COd.Neds_Ovrid;
import static CC.COd.Neds_Ovrid.*;

import DDDTutorial_Modd.D2.*;
import DDDTutorial_Modd.D3.D2$3_Flat.D2$3_Flat_Projectn;
import DDDTutorial_Modd.D3.D3_Drawbl_Atom.D3_Drawbl_Atom_ConcrEt;
import DDDTutorial_Modd.D3.D3_Projectn.D3_Projectn_ConcrEt;
import CC.Encycloped.Abs.Scal.Physc.SIt.Filr;
import CC.Encycloped.Abs.Scal.Physc.ScrEn;
import java.awt.*;

public class D2$3_Flat
	extends D3_Drawbl_Atom_ConcrEt<D2$3_Flat_Projectn>
{
	public D2_Drawbl_Atom D2;
		@Override @Neds_Ovrid(NEds=No) @Finishd(Is_Finishd=true)
		public Filr Get_Filr()
		{return D2.Get_Filr();}
		@Override @Finishd(Is_Finishd=true)
		public void Set_Filr(Filr Filr)
		{D2.Set_Filr(Filr);}
	public double Z;
		@Override @Finishd(Is_Finishd=false)
		public double CalculAt_Distnc_Avrg(double[] From)
		{return Z;}

	//<editor-fold desc="Box">
	@Finishd(Is_Finishd=true)
	public void Set_Box_Z(double[] Box)
	{
		Box[4]=Z;
		Box[5]=Z;
	}
	@Override @Finishd(Is_Finishd=true)
	public void Get_Bordr_Out_Box_StRt(double[] Box)
	{
		D2.Get_Bordr_Out_Box_StRt(Box);
		Set_Box_Z(Box);
	}
	@Override @Finishd(Is_Finishd=true)
	public void Get_Bordr_Out_Box(double[] Box)
	{
		D2.Get_Bordr_Out_Box(Box);
		Set_Box_Z(Box);
	}
	//</editor-fold>
	@Override @Finishd(Is_Finishd=true)
	public void Get_Avrg_LOc(double[] LOc)
	{
		D2.Get_Avrg_LOc(LOc);
		LOc[2]=Z;
	}

	@Override @Finishd(Is_Finishd=true)
	public void Draw_Projectn(ScrEn ScrEn,Graphics2D Graphcs,
		D2$3_Flat_Projectn Projectn)
	{
//		out.println("Draw_Projectn");

		D2.Draw(ScrEn,Graphcs);
	}

	@Override @Finishd(Is_Finishd=true)
	public void UpdAt_Projectn(ScrEn ScrEn,
		D2$3_Flat_Projectn Projectn)
	{D2.UpdAt_Drawbl(ScrEn);}

	@Override @Finishd(Is_Finishd=true)
	public D2$3_Flat_Projectn MAk_Projectn()
	{return new D2$3_Flat_Projectn(this);}

	@Finishd(Is_Finishd=false)
	public D2$3_Flat(D2_Drawbl_Atom D2)
	{
		super();
		this.D2=D2;
	}

	public static class D2$3_Flat_Projectn
		extends D3_Projectn_ConcrEt<D2$3_Flat>
	{
		@Override @Finishd(Is_Finishd=false)
		public void Get_Box_CoP(double[] Box)
		{Get_Projectd().D2.Get_Box_CoP(Box);}
		@Override @Finishd(Is_Finishd=false)
		public void Get_Bordr_Out_Box_StRt(double[] Box)
		{
			Get_Box_CoP(Box);
			double Z=Get_Projectd().Z;
				Box[4]=Z;
				Box[5]=Z;
		}
		@Override @Finishd(Is_Finishd=false)
		public void Get_Bordr_Out_Box(double[] Box)
		{
			D2$3_Flat D3=Get_Projectd();
			D3.D2.Get_Box_CoP(Box);
			double Z=D3.Z;
				Box[4]=Z;
				Box[5]=Z;
		}
		@Override @Finishd(Is_Finishd=true)
		public boolean Is_In(int X,int Y)
		{return Get_Projectd().D2.Is_In(X,Y);}

		@Override @Finishd(Is_Finishd=false)
		public boolean Do_Draw()
		{return true;}

		@Override @Finishd(Is_Finishd=false)
		public void UpdAt_New()
		{}

		@Finishd(Is_Finishd=true)
		public D2$3_Flat_Projectn(D2$3_Flat Atom)
		{super(Atom);}
	}
}