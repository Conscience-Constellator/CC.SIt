package DDDTutorial_Modd.D2;

import CC.COd.Finishd;

import CC.Encycloped.Abs.Scal.Physc.ScrEn;
import DDDTutorial_Modd.D2.D2_Drawbl_Atom.D2_Drawbl_Atom_ConcrEt;
import CC.Encycloped.Abs.Scal.Gom.LOc;
import CC.Encycloped.Abs.Scal.Physc.SIt.Filr;

import java.awt.*;
import static CC.Encycloped.Abs.Scal.Gom.LOc.Gar_LOc;

public class Trand_Drawbl<Projectn_Typ extends D2_Projectn>
		extends D2_Drawbl_Atom_ConcrEt<Projectn_Typ>
{
	public D2_Drawbl_Atom Rapd_Drawbl;
	public LOc Tran;

	@Override @Finishd(Is_Finishd=true)
	public Filr Get_Filr()
	{return Rapd_Drawbl.Get_Filr();}
	@Override @Finishd(Is_Finishd=true)
	public void Set_Filr(Filr Filr)
	{Rapd_Drawbl.Set_Filr(Filr);}

	@Override @Finishd(Is_Finishd=false)
	public void UpdAt_Projectn(ScrEn ScrEn,Projectn_Typ Projectn)
	{}

	@Override @Finishd(Is_Finishd=false)
	public void Draw_Projectn(ScrEn ScrEn,Graphics2D Graphcs,
		Projectn_Typ Projectn)
	{}
	@Override @Finishd(Is_Finishd=false)
	public void Draw(ScrEn ScrEn,Graphics2D Graphcs)
	{}

	@Override @Finishd(Is_Finishd=false)
	public double[] Get_Box()
	{return new double[0];}
	@Override @Finishd(Is_Finishd=false)
	public void Get_Bordr_Out_Box_StRt(double[] Box)
	{}
	@Override @Finishd(Is_Finishd=false)
	public void Get_Bordr_Out_Box(double[] Box)
	{}
	@Override @Finishd(Is_Finishd=false)
	public boolean Is_In(int X,int Y)
	{return false;}

	@Override @Finishd(Is_Finishd=false)
	public Projectn_Typ MAk_Projectn()
	{return null;}

	@Finishd(Is_Finishd=true)
	public Trand_Drawbl(D2_Drawbl_Atom Rapd,Object Tran,
		boolean Is_Visbl)
	{
		super(Is_Visbl);
		Rapd_Drawbl=Rapd;
		this.Tran=Gar_LOc(Tran);
	}
		@Finishd(Is_Finishd=true)
		public Trand_Drawbl(D2_Drawbl_Atom Rapd,Object Tran)
		{this(Rapd,Tran,true);}
}