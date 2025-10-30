package DDDTutorial_Modd.D3;

import CC.COd.Finishd;
import CC.COd.Neds_Ovrid;
import static CC.COd.Neds_Ovrid.*;

import CC.COd.OvrId_Cuz_X_Conflict;
import CC.Encycloped.Abs.Scal.Physc.Physc_SpAc;
import DDDTutorial_Modd.D3.Drawbl_LOcg.Drawbl_LOcg_Projectn;
import DDDTutorial_Modd.D3.Drawbl_LOcg_Usr.Drawbl_LOcg_Usr_ConcrEt;
import CC.Encycloped.Abs.Scal.Gom.LOcg_Havr;
import CC.Encycloped.Abs.Scal.Gom.LOcg_Havr_Rapr;

public abstract class Drawbl_LOcg<
	Projectn_Typ extends Drawbl_LOcg_Projectn>
	extends Drawbl_LOcg_Usr_ConcrEt<LOcg_Havr<Physc_SpAc>,Projectn_Typ>
{
	@Finishd(Is_Finishd=true)
	public Drawbl_LOcg(LOcg_Havr LOcg,boolean Is_Visbl)
	{super(LOcg,Is_Visbl);}
		@Finishd(Is_Finishd=true)
		public Drawbl_LOcg(LOcg_Havr LOcg)
		{super(LOcg);}

	public interface Drawbl_LOcg_Projectn<LOcg_Typ extends LOcg_Havr<Physc_SpAc>,
		Atom_Typ extends Drawbl_LOcg>
		extends Drawbl_LOcg_Usr_Projectn<LOcg_Typ,Atom_Typ>,
		LOcg_Havr_Rapr<Physc_SpAc,LOcg_Typ>,Out_Box_Getbl_IndX
	{
		@Override @OvrId_Cuz_X_Conflict @Neds_Ovrid(NEds=No) @Finishd(Is_Finishd=true)
		default int Get_Dim_Num()
		{return 2;}

		@Override @OvrId_Cuz_X_Conflict @Finishd(Is_Finishd=false)
		default void Get_Avrg_LOc(double[] LOc)
		{Drawbl_LOcg_Usr_Projectn.super.Get_Avrg_LOc(LOc);}

		@Override @Finishd(Is_Finishd=false)
		default void Get_Box_CoP(double[] Box)
		{Get_Bordr_Out_Box(Box);}

		@Override @Finishd(Is_Finishd=false)
		default void UpdAt_New()
		{
			int Num=Get_LOc_Num();
			Set_Rapd_LOcg((LOcg_Typ)Get_Projectd().
			Get_Rapd_LOcg().Get_LOcg_CoP());
		}

		abstract class Drawbl_LOcg_Projectn_ConcrEt<LOcg_Typ extends LOcg_Havr<Physc_SpAc>,
			Atom_Typ extends Drawbl_LOcg>
			extends Atom_Projectn_ConcrEt<Atom_Typ>
			implements Drawbl_LOcg_Projectn<LOcg_Typ,Atom_Typ>
		{
			private LOcg_Typ Rapd_Locg;
				@Override @Neds_Ovrid(NEds=No) @Finishd(Is_Finishd=true)
				public LOcg_Typ Get_Rapd_LOcg()
				{return Rapd_Locg;}
				@Override @Finishd(Is_Finishd=true)
				public void Set_Rapd_LOcg(LOcg_Typ Locg)
				{
					if(Locg==null)
					{throw new RuntimeException("LOcg=null");}

					Rapd_Locg=Locg;
				}

			@Finishd(Is_Finishd=true)
			public Drawbl_LOcg_Projectn_ConcrEt(Atom_Typ Projectd)
			{super(Projectd);}
		}
	}
}