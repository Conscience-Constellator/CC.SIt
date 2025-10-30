package DDDTutorial_Modd.D2;

import CC.COd.Finishd;

import DDDTutorial_Modd.D2.D2_Drawbl_TMplat.D2_Drawbl_TMplat_Projectn;
import CC.Encycloped.Abs.Scal.Physc.SIt.Drawbl_TMplat;

public interface D2_Drawbl_TMplat<
	Projectn_Typ extends D2_Drawbl_TMplat_Projectn>
	extends Drawbl_TMplat<Projectn_Typ>
{
	@Finishd(Is_Finishd=true)
	abstract class D2_Drawbl_TMplat_ConcrEt<
		Projectn_Typ extends D2_Drawbl_TMplat_Projectn>
		extends Drawbl_TMplat_ConcrEt<Projectn_Typ>
		implements D2_Drawbl_TMplat<Projectn_Typ>
	{
		@Finishd(Is_Finishd=true)
		public D2_Drawbl_TMplat_ConcrEt(Object Filr_SOrc)
		{super(Filr_SOrc);}
	}

	@Finishd(Is_Finishd=true)
	abstract class D2_Drawbl_TMplat_Projectn<
		TMplat_Typ extends D2_Drawbl_TMplat>
		extends Drawbl_TMplat_Projectn<TMplat_Typ>
	{
		@Override @Finishd(Is_Finishd=true)
		public int Get_Dim_Num()
		{return 2;}

		@Finishd(Is_Finishd=true)
		public D2_Drawbl_TMplat_Projectn(TMplat_Typ TMplat)
		{super(TMplat);}
	}
}