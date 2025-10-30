package DDDTutorial_Modd.D3;

import CC.COd.Finishd;
import CC.COd.Neds_Ovrid;
import static CC.COd.Neds_Ovrid.*;

import CC.Encycloped.Abs.Scal.Physc.ScrEn;
import DDDTutorial_Modd.D2.D2_Drawbl_TMplat;
import DDDTutorial_Modd.D2.D2_Drawbl_TMplat.D2_Drawbl_TMplat_Projectn;
import DDDTutorial_Modd.D3.D2$3.D2$3_Projectn;
import CC.Encycloped.Abs.Scal.Gom.LOcg_By_LOc;
import CC.Encycloped.Abs.Scal.Gom.RL_LOc_Havr;
import CC.Encycloped.Abs.Scal.Physc.SIt.TMplatd_Atom;

import static CC.Encycloped.Abs.Org.Comput.Bi.Wrd_GAt.Or;

public class D2$3<
	TMplat_Typ extends D2_Drawbl_TMplat<TMplat_Projectn_Typ>,
	TMplat_Projectn_Typ extends D2_Drawbl_TMplat_Projectn<TMplat_Typ>
	> extends TMplatd_Atom<
		D2$3_Projectn<TMplat_Typ,TMplat_Projectn_Typ>,
		TMplat_Typ,
		TMplat_Projectn_Typ>
	implements D3_Drawbl_Atom<
		D2$3_Projectn<TMplat_Typ,TMplat_Projectn_Typ>>
{
	@Override @Neds_Ovrid(NEds=No) @Finishd(Is_Finishd=true)
	public int Get_Dim_Num()
	{return 3;}

	@Override @Finishd(Is_Finishd=false)
	public void UpdAt_Projectn(ScrEn ScrEn,
		D2$3_Projectn<TMplat_Typ,TMplat_Projectn_Typ> Projectn)
	{
		Projectn.Set_Do_Draw(Or.Int$Bool(Project(ScrEn,Projectn)));
		Get_TMplat().UpdAt_Projectn(ScrEn,Projectn);
	}

	@Override @Finishd(Is_Finishd=true)
	public D2$3_Projectn<TMplat_Typ,TMplat_Projectn_Typ> MAk_Projectn()
	{return new D2$3_Projectn<>(this);}

	@Finishd(Is_Finishd=true)
	public D2$3(TMplat_Typ TMplat,boolean Is_Visbl,
		LOcg_By_LOc Locg)
	{super(TMplat,Locg,Is_Visbl);}
		@Finishd(Is_Finishd=true)
		public D2$3(TMplat_Typ TMplat,boolean Is_Visbl,
			RL_LOc_Havr... Pointg)
		{this(TMplat,Is_Visbl,new LOcg_By_LOc(Pointg));}
			@Finishd(Is_Finishd=true)
			public D2$3(TMplat_Typ TMplat,
				RL_LOc_Havr... Pointg)
			{this(TMplat,true,Pointg);}

	public static class D2$3_Projectn<
		TMplat_Typ extends D2_Drawbl_TMplat<TMplat_Projectn_Typ>,
		TMplat_Projectn_Typ extends D2_Drawbl_TMplat_Projectn<TMplat_Typ>>
		extends TMplatd_Projectn<
			D2$3<TMplat_Typ,TMplat_Projectn_Typ>,
				TMplat_Typ,
				TMplat_Projectn_Typ>
		implements D3_Projectn<
			D2$3<TMplat_Typ,TMplat_Projectn_Typ>>
	{
		@Finishd(Is_Finishd=true)
		public D2$3_Projectn(D2$3<TMplat_Typ,TMplat_Projectn_Typ> Atom)
		{super(Atom);}
	}
}