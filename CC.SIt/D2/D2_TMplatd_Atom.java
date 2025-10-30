package DDDTutorial_Modd.D2;

import CC.COd.Finishd;
import CC.COd.Neds_Ovrid;
import static CC.COd.Neds_Ovrid.*;

import DDDTutorial_Modd.D2.D2_Drawbl_TMplat.D2_Drawbl_TMplat_Projectn;
import DDDTutorial_Modd.D2.D2_TMplatd_Atom.D2_TMplatd_Projectn;
import CC.Encycloped.Abs.Scal.Gom.LOcg_By_LOc;
import CC.Encycloped.Abs.Scal.Gom.LOcg_Havr;
import CC.Encycloped.Abs.Scal.Gom.RL_LOc_Havr;
import CC.Encycloped.Abs.Scal.Gom.RL_LOc_Havr.RL_LOc_Havr_ConcrEt;
import CC.Encycloped.Abs.Scal.Physc.SIt.TMplatd_Atom;

public class D2_TMplatd_Atom<
	Projectn_Typ extends D2_TMplatd_Projectn<?,TMplat_Typ,TMplat_Projectn_Typ>,
	TMplat_Typ extends D2_Drawbl_TMplat<TMplat_Projectn_Typ>,
	TMplat_Projectn_Typ extends D2_Drawbl_TMplat_Projectn<TMplat_Typ>
	> extends TMplatd_Atom<Projectn_Typ,TMplat_Typ,TMplat_Projectn_Typ>
//	implements D2_Drawbl_Atom<Projectn_Typ>
{
	@Override @Neds_Ovrid(NEds=No) @Finishd(Is_Finishd=true)
	public int Get_Dim_Num()
	{return 2;}

	@Override @Finishd(Is_Finishd=false)
	public double[] Get_Box()
	{return Get_TMplat().Get_Box(Get_Rapd_LOcg());}
//	@Override @Neds_Ovrid(NEds=No) @Finishd(Is_Finishd=false)
//	public boolean Is_In(int X,int Y)
//	{return Get_TMplat().Is_In(X,Y,Get_Rapd_LOcg());}

//	@Override @Finishd(Is_Finishd=true)
//	public void Draw(ScrEn ScrEn,Graphics2D Graphcs)
//	{
//		Get_TMplat().Draw_Projectn(ScrEn,Graphcs,
//			Get_Rapd_LOcg());
//	}

	@Override @Finishd(Is_Finishd=true)
	public Projectn_Typ MAk_Projectn()
	{return (Projectn_Typ)new D2_TMplatd_Projectn<>(this);}

	@Finishd(Is_Finishd=false)
	public D2_TMplatd_Atom(TMplat_Typ TMplat,LOcg_Havr LOcg,
		boolean Is_Visbl)
	{
		super(TMplat,LOcg,Is_Visbl);

		UpdAt();
	}
		@Finishd(Is_Finishd=true)
		public D2_TMplatd_Atom(TMplat_Typ TMplat,LOcg_Havr LOcg)
		{super(TMplat,LOcg,true);}
		@Finishd(Is_Finishd=false)
		public static LOcg_Havr D2(RL_LOc_Havr Parnt,float... COrdg)
		{
			int LOc_Num=COrdg.length/2;
			RL_LOc_Havr[] List=new RL_LOc_Havr[LOc_Num];
			for(int IndX=0,COrd=0;
				IndX<LOc_Num;
				IndX+=1,COrd+=2)
			{
				List[IndX]=new RL_LOc_Havr_ConcrEt(Parnt,
					COrdg[COrd],
					COrdg[COrd+1],
					0);
			}

			return new LOcg_By_LOc(List);
		}
		@Finishd(Is_Finishd=true)
		public D2_TMplatd_Atom(RL_LOc_Havr Parnt,
			TMplat_Typ TMplat,float... COrdg)
		{this(TMplat,D2(Parnt,COrdg));}

	public static class D2_TMplatd_Projectn<
		Atom_Typ extends D2_TMplatd_Atom<? extends D2_TMplatd_Projectn,TMplat_Typ,TMplat_Projectn_Typ>,
		TMplat_Typ extends D2_Drawbl_TMplat<TMplat_Projectn_Typ>,
		TMplat_Projectn_Typ extends D2_Drawbl_TMplat_Projectn<TMplat_Typ>>
		extends TMplatd_Projectn<Atom_Typ,TMplat_Typ,TMplat_Projectn_Typ>
//			implements D2_Projectn<Atom_Typ>
	{
		public D2_TMplatd_Projectn(Atom_Typ Atom)
		{super(Atom);}
	}
}