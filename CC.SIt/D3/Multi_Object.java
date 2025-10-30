package DDDTutorial_Modd.D3;

import CC.COd.Finishd;
import CC.COd.Lin_DclAr;
import CC.COd.Neds_Ovrid;
import static CC.COd.Neds_Ovrid.*;

import CC.Encycloped.TIm.Tikbl;
import CC.Encycloped.Abs.Scal.Gom.RL_LOc_Havr;
import CC.Encycloped.Abs.Scal.Gom.ShAp.Out_Box_Getbl;
import CC.Encycloped.Abs.Scal.Physc.Physc_SpAc;
import CC.Encycloped.Abs.Scal.Gom.SpAc_Ocupier.SpAc_Ocupier_Imp;
import CC.Encycloped.Abs.Scal.Physc.Intractn_At_Point;

public abstract class Multi_Object<Drawbl_Typ extends D3_Drawbl_Atom>
	extends SpAc_Ocupier_Imp<Physc_SpAc>
	implements Out_Box_Getbl,Tikbl,Intractn_At_Point
{
	//<editor-fold desc="SpAc">
	@Override @Neds_Ovrid(NEds=No) @Finishd(Is_Finishd=true)
	public final int Get_Dim_Num()
	{return 3;}
	@Override @Finishd(Is_Finishd=true)
	public void Ad_To_SpAc(Physc_SpAc SpAc)
	{
		SpAc.Ad_Sortd_Object(this);
		SpAc.Ad_Intrnl_Physc(this);
	}
	@Override @Finishd(Is_Finishd=true)
	public void Rmov_From_SpAc(Physc_SpAc SpAc)
	{
		SpAc.Rmov_Sortd_Object(this);
		SpAc.Rmov_Intrnl_Physc(this);
	}
	//</editor-fold>

	@Override @Finishd(Is_Finishd=false)
	public void Parnt(RL_LOc_Havr PArnt)
	{
		super.Parnt(PArnt);
		Ad_To_SpAc(Get_SpAc());
	}
	@Override @Finishd(Is_Finishd=false)
	public void UnpArnt_No_Nul(RL_LOc_Havr PArnt)
	{
		super.UnpArnt_No_Nul(PArnt);
		Rmov_From_SpAc(Get_SpAc());
	}

	public Polyhedron Polyhedron;
		@Lin_DclAr @Finishd(Is_Finishd=true)
		public abstract void Set_Drawbl_Atomg();

	@Override @Finishd(Is_Finishd=true)
	public void Get_Bordr_Out_Box_StRt(double[] Box)
	{Polyhedron.Get_Bordr_Out_Box_StRt(Box);}
	@Override @Finishd(Is_Finishd=true)
	public void Get_Bordr_Out_Box(double[] Box)
	{Polyhedron.Get_Bordr_Out_Box(Box);}

	@Finishd(Is_Finishd=false)
	public Multi_Object(RL_LOc_Havr Parnt,Object LOc_SOrc)
	{super(Parnt,LOc_SOrc);}
}