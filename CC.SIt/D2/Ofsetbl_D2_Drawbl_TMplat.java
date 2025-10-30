package DDDTutorial_Modd.D2;

import CC.COd.Finishd;
import CC.COd.Lin_DclAr;
import CC.COd.Neds_Ovrid;
import static CC.COd.Neds_Ovrid.*;

import DDDTutorial_Modd.D2.D2_Drawbl_TMplat.D2_Drawbl_TMplat_Projectn;
import CC.Encycloped.Abs.Scal.Gom.LOcg_Havr;
import CC.Encycloped.Abs.Scal.Physc.SIt.TMplatd_Atom.TMplatd_Projectn;
import CC.Encycloped.Abs.Scal.Physc.ScrEn;
import java.awt.*;

public interface Ofsetbl_D2_Drawbl_TMplat<
	Projectn_Typ extends D2_Drawbl_TMplat_Projectn>
	extends D2_Drawbl_TMplat<Projectn_Typ>
{
	@Lin_DclAr @Finishd(Is_Finishd=true)
	void Draw_Projectn(ScrEn ScrEn,Graphics2D Graphcs,
		TMplatd_Projectn<?,?,? extends Projectn_Typ> Projectn,LOcg_Havr Locg,int Ofset);
		@Lin_DclAr @Neds_Ovrid(NEds=No) @Finishd(Is_Finishd=true)
		default void Draw_Projectn(ScrEn ScrEn,Graphics2D Graphcs,
			TMplatd_Projectn<?,?,? extends Projectn_Typ> Projectn)
		{Draw_Projectn(ScrEn,Graphcs,Projectn,Projectn.Get_Rapd_LOcg(),0);}

	@Lin_DclAr @Finishd(Is_Finishd=true)
	default void UpdAt_Projectn(ScrEn ScrEn,
		TMplatd_Projectn<?,?,? extends Projectn_Typ> Projectn,int Tran)
	{
		Projectn.Get_Projectd().Project(ScrEn,
			Projectn);
	}
		@Lin_DclAr @Neds_Ovrid(NEds=No) @Finishd(Is_Finishd=true)
		default void UpdAt_Projectn(
			ScrEn ScrEn,
			TMplatd_Projectn<?,?,? extends Projectn_Typ> Projectn)
		{UpdAt_Projectn(ScrEn,Projectn,0);}

	abstract class Ofsetbl_D2_Drawbl_TMplat_ConcrEt<
		Projectn_Typ extends D2_Drawbl_TMplat_Projectn>
		extends D2_Drawbl_TMplat_ConcrEt<Projectn_Typ>
		implements Ofsetbl_D2_Drawbl_TMplat<Projectn_Typ>
	{
		public Ofsetbl_D2_Drawbl_TMplat_ConcrEt(Object Filr_SOrc)
		{super(Filr_SOrc);}
	}

	abstract class Ofsetbl_D2_Drawbl_TMplat_Projectn<
		TMplat_Typ extends D2_Drawbl_TMplat>
		extends D2_Drawbl_TMplat_Projectn<TMplat_Typ>
	{
		@Finishd(Is_Finishd=true)
		public Ofsetbl_D2_Drawbl_TMplat_Projectn(TMplat_Typ TMplat)
		{super(TMplat);}
	}
}