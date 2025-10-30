package DDDTutorial_Modd.D3;

import CC.COd.Finishd;
import CC.COd.Lin_DclAr;
import CC.COd.Neds_Ovrid;
import static CC.COd.Neds_Ovrid.*;
import CC.COd.OvrId_Cuz_X_Conflict;

import DDDTutorial_Modd.D3.Drawbl_LOcg_Usr.Drawbl_LOcg_Usr_Projectn;
import CC.Encycloped.Abs.Scal.Gom.LOcg_Havr;
import CC.Encycloped.Abs.Scal.Gom.LOcg_Havr_Rapr;
import CC.Encycloped.Abs.Scal.Physc.Physc_SpAc;
import CC.Encycloped.Abs.Scal.Physc.SIt.Drawbl_Atom;
import CC.Encycloped.Abs.Scal.Physc.ScrEn;

public interface Drawbl_LOcg_Usr<
		LOcg_Typ extends LOcg_Havr<Physc_SpAc>,
	Projectn_Typ extends Drawbl_LOcg_Usr_Projectn>
	extends Drawbl_Atom<Projectn_Typ>,LOcg_Havr_Rapr<Physc_SpAc,LOcg_Typ>
{
	@Override @Neds_Ovrid(NEds=No) @Finishd(Is_Finishd=true)
	default Physc_SpAc Get_SpAc()
	{return Drawbl_Atom.super.Get_SpAc();}

	@Override @Finishd(Is_Finishd=true)
	default void UpdAt_Projectn(ScrEn ScrEn,
		Projectn_Typ Projectn)
	{Project(ScrEn,Projectn);}

	abstract class Drawbl_LOcg_Usr_ConcrEt<
		LOcg_Typ extends LOcg_Havr<Physc_SpAc>,
		Projectn_Typ extends Drawbl_LOcg_Usr_Projectn>
		extends Drawbl_Atom_ConcrEt<Projectn_Typ>
		implements Drawbl_LOcg_Usr<LOcg_Typ,Projectn_Typ>
	{
		private LOcg_Typ Locg;
			@Lin_DclAr @Neds_Ovrid(NEds=No) @Finishd(Is_Finishd=true)
			public final LOcg_Typ Get_Rapd_LOcg()
			{return Locg;}
			@Lin_DclAr @Finishd(Is_Finishd=true)
			public void Set_Rapd_LOcg(LOcg_Typ Locg)
			{
				if(Locg==null)
				{throw new RuntimeException("LOcg=null");}

				this.Locg=Locg;
			}
	//		@Override @Finishd(Is_Finishd=false)
			public void CalculAt_Distnc_Rang(double[] From,double[] Rang)
			{Locg.Get_Prox_Rang(From,Rang);}
			//<editor-fold desc="Box">
			@Finishd(Is_Finishd=false)
			public void Box_IndX(double[] Box,int IndX)
			{Locg.Box_IndX(Box,IndX);}
			@Finishd(Is_Finishd=false)
			public void Box_1_StRt(double[] Box)
			{Locg.Box_1_StRt(Box);}
			@Finishd(Is_Finishd=false)
			public void Box_1(double[] Box)
			{Locg.Box_1(Box);}
			//</editor-fold>

		@Finishd(Is_Finishd=false)
		public Drawbl_LOcg_Usr_ConcrEt()
		{}
		@Finishd(Is_Finishd=true)
		public Drawbl_LOcg_Usr_ConcrEt(LOcg_Typ LOcg,
			boolean Is_Visbl)
		{
			super(Is_Visbl);
			Set_Rapd_LOcg(LOcg);
		}
			@Finishd(Is_Finishd=true)
			public Drawbl_LOcg_Usr_ConcrEt(LOcg_Typ LOcg)
			{this(LOcg,true);}
	}

	interface Drawbl_LOcg_Usr_Projectn<LOcg_Typ extends LOcg_Havr<Physc_SpAc>,
		Atom_Typ extends Drawbl_LOcg_Usr>
		extends Atom_Projectn<Atom_Typ>,LOcg_Havr_Rapr<Physc_SpAc,LOcg_Typ>
	{
		@Override @OvrId_Cuz_X_Conflict @Neds_Ovrid(NEds=No) @Finishd(Is_Finishd=true)
		default int Get_Dim_Num()
		{return 2;}
		@Override @OvrId_Cuz_X_Conflict @Neds_Ovrid(NEds=No) @Finishd(Is_Finishd=true)
		default Physc_SpAc Get_SpAc()
		{return Atom_Projectn.super.Get_SpAc();}

		@Lin_DclAr @Finishd(Is_Finishd=true)
		default void UpdAt_Rapd_LOcg()
		{
			Set_Rapd_LOcg((LOcg_Typ)Get_Projectd().
			Get_Rapd_LOcg().Get_LOcg_CoP());
		}

		class Drawbl_LOcg_Usr_Projectn_ConcrEt<LOcg_Typ extends LOcg_Havr<Physc_SpAc>,
											   Atom_Typ extends Drawbl_LOcg_Usr>
			extends Atom_Projectn_ConcrEt<Atom_Typ>
			implements Drawbl_LOcg_Usr_Projectn<LOcg_Typ,Atom_Typ>
		{
			@Override @Finishd(Is_Finishd=true)
			public void Set_Projectd(Atom_Typ Atom)
			{
				super.Set_Projectd(Atom);
				UpdAt_Rapd_LOcg();
			}

			@Finishd(Is_Finishd=true)
			private LOcg_Typ Rapd_LOcg;
				@Override @Neds_Ovrid(NEds=No) @Finishd(Is_Finishd=true)
				public final LOcg_Typ Get_Rapd_LOcg()
				{return Rapd_LOcg;}
				@Override @Finishd(Is_Finishd=true)
				public void Set_Rapd_LOcg(LOcg_Typ LOcg)
				{
					if(LOcg==null)
					{throw new RuntimeException("LOcg=null");}

					Rapd_LOcg=LOcg;
				}

			@Override @Finishd(Is_Finishd=false)
			public void UpdAt_New()
			{}
			@Override @Finishd(Is_Finishd=false)
			public boolean Is_In(int X,int Y)
			{return false;}
			@Override @Finishd(Is_Finishd=false)
			public void Get_Bordr_Out_Box_StRt(double[] Box)
			{}
			@Override @Finishd(Is_Finishd=false)
			public void Get_Bordr_Out_Box(double[] Box)
			{}

			@Finishd(Is_Finishd=true)
			public Drawbl_LOcg_Usr_Projectn_ConcrEt(Atom_Typ Atom)
			{super(Atom);}
		}
	}
}