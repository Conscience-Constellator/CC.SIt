package DDDTutorial_Modd.D3;

import CC.COd.Finishd;
import CC.COd.Lin_DclAr;
import CC.COd.Neds_Ovrid;
import static CC.COd.Neds_Ovrid.*;

import CC.Encycloped.Abs.Scal.Gom.ArA_LOcg;
import CC.Encycloped.Abs.Scal.Gom.LOc;
import CC.Encycloped.Abs.Scal.Gom.RL_LOc_Havr;
import CC.Encycloped.Abs.Scal.Physc.Physc_SpAc;
import DDDTutorial_Modd.D2.D2_Drawbl_Atom;
import CC.Encycloped.Abs.Scal.Gom.*;
import CC.Encycloped.Abs.Scal.Gom.ShAp.Out_Box_Getbl.Out_Box_Getbl_IndX;
import CC.Encycloped.Abs.Scal.Gom.ShAp.D3_Polygon;
import CC.Encycloped.Abs.Scal.Physc.SIt.Efect;
import java.util.List;
import static CC.Cam_CalculAtr.Pi3_4th;
import static CC.List.ArA_X.*;
import static CC.Encycloped.Abs.Scal.Physc.SIt.Filr.No_Filr;

public class Polyhedron
	 extends Polyhedron_ implements Out_Box_Getbl_IndX
{
	public D3_Drawbl_Atom[] Drawbl_Atomg;
		@Override @Finishd(Is_Finishd=false)
		public int Polygon_Num()
		{return (Drawbl_Atomg!=null)?Drawbl_Atomg.length:0;}
		@Lin_DclAr @Finishd(Is_Finishd=false)
		public boolean Has_Drawbl_Atom(D3_Drawbl_Atom Atom)
		{
			for(D3_Drawbl_Atom Atom_:Drawbl_Atomg)
			{
				if(Atom==Atom_)
				{return true;}
			}
			return false;
		}
		@Finishd(Is_Finishd=false)
		public static D3_Drawbl_Atom[] MpT=new D3_Drawbl_Atom[0];
		//<editor-fold desc="Box">
		@Override @Finishd(Is_Finishd=false)
		public void Box_IndX(double[] Box,int IndX)
		{Drawbl_Atomg[IndX].Get_Bordr_Out_Box(Box);}
		@Override @Finishd(Is_Finishd=false)
		public void Box_1_StRt(double[] Box)
		{Drawbl_Atomg[0].Get_Bordr_Out_Box_StRt(Box);}
		//</editor-fold>
		@Lin_DclAr @Finishd(Is_Finishd=false)
		public void Set_Drawbl_Atomg(D3_Drawbl_Atom... Atomg)
		{
			if(this.Drawbl_Atomg!=null)
			{Rmov_From_SpAc();}
			this.Drawbl_Atomg=Atomg;
			Physc_SpAc SpAc=Get_SpAc();
			for(D3_Drawbl_Atom Atom:Atomg)
			{
				SpAc.Ad_Physc_Atom(Atom,"SEn");
				Atom.Set_Parnt(this);
			}
		}
			@Lin_DclAr @Neds_Ovrid(NEds=No) @Finishd(Is_Finishd=false)
			public void Rset_Drawbl_Atomg()
			{Set_Drawbl_Atomg(Drawbl_Atomg);}
			@Lin_DclAr @Finishd(Is_Finishd=false)
			public <Atom_Typ extends D3_Drawbl_Atom>void Set_Drawbl_Atomg(List<Atom_Typ> Atomg)
			{Set_Drawbl_Atomg(Atomg.toArray(new D3_Drawbl_Atom[Atomg.size()]));}
		@Lin_DclAr @Finishd(Is_Finishd=false)
		public void Ad_Drawbl_Atom(D3_Drawbl_Atom Atom)
		{
			D3_Drawbl_Atom[]
				Old_Atomg=Drawbl_Atomg;
			Set_Drawbl_Atomg((Old_Atomg!=null)?
				Ad_Item(Old_Atomg,D3_Drawbl_Atom.class,Atom):
				new D3_Drawbl_Atom[]{Atom});
//			SpAc.Drawbl_Atomg.add(Atom);
		}
			@Lin_DclAr @Neds_Ovrid(NEds=No) @Finishd(Is_Finishd=true)
			public void Gar_Has_Drawbl_Atom(D3_Drawbl_Atom Atom)
			{
				if(!Has_Drawbl_Atom(Atom))
				{Ad_Drawbl_Atom(Atom);}
			}
			@Lin_DclAr @Finishd(Is_Finishd=true)
			public void Ad_Drawbl_Atom(D2_Drawbl_Atom Atom)
			{Gar_Has_Drawbl_Atom(new D2$3_Flat(Atom));}
		@Lin_DclAr @Finishd(Is_Finishd=false)
		public void Rmov_Drawbl_Atom(D3_Drawbl_Atom Atom)
		{
			D3_Drawbl_Atom[]
				Old_Atomg=Drawbl_Atomg;
			Set_Drawbl_Atomg((Old_Atomg!=null)?
				Rmov_Item(Old_Atomg,D3_Drawbl_Atom.class):
				new D3_Drawbl_Atom[0]);
//			SpAc.Drawbl_Atomg.remove(Atom);
		}
			@Lin_DclAr @Neds_Ovrid(NEds=No) @Finishd(Is_Finishd=true)
			public final void Gar_Hasnt_Drawbl_Atom(D3_Drawbl_Atom Atom)
			{
				if(Has_Drawbl_Atom(Atom))
				{Rmov_Drawbl_Atom(Atom);}
			}
		@Lin_DclAr @Neds_Ovrid(NEds=No) @Finishd(Is_Finishd=false)
		public void Do_Somthing_W_Polygong()
		{
//			SpAc SpAc=Get_SpAc();
//			for(int IndX=0;
//				IndX<Drawbl_Atomg.length;
//				IndX+=1)
//			{
//				D3_Drawbl_Atom Atom=Drawbl_Atomg[IndX];
//					SpAc.Drawbl_Atomg.add(Atom);
//					SpAc.Drawbl_Atomg.remove(Atom);
//			}
		}
		@Lin_DclAr @Finishd(Is_Finishd=false)
		public void UpdAt_Polygong()
		{
			Do_Somthing_W_Polygong();

			for(D3_Drawbl_Atom Atom:Drawbl_Atomg)
			{Atom.UpdAt();}
		}
	//<editor-fold desc="Efect">
	@Finishd(Is_Finishd=false)
	public void Ad_Efect(Efect Efect)
	{
		for(D3_Drawbl_Atom Polygon:Drawbl_Atomg)
		{Polygon.Ad_Efect(Efect);}
	}
	@Finishd(Is_Finishd=false)
	public void Rmov_Efect(Efect Efect)
	{
		for(D3_Drawbl_Atom Polygon:Drawbl_Atomg)
		{Polygon.Rmov_Efect(Efect);}
	}
	//</editor-fold>

	@Override @Finishd(Is_Finishd=false)
	public void Rmov_From_SpAc(Physc_SpAc SpAc)
	{
		super.Rmov_From_SpAc(SpAc);
		for(D3_Drawbl_Atom Atom:Drawbl_Atomg)
		{
			SpAc.Rmov_Physc_Atom(Atom);
			Atom.Set_Parnt(null);
		}
	}

	@Finishd(Is_Finishd=false)
	public Polyhedron(RL_LOc_Havr Parnt,Object LOc_SOrc)
	{this(Parnt,LOc_SOrc,MpT);}
	@Finishd(Is_Finishd=false)
	public Polyhedron(RL_LOc_Havr Parnt,Object LOc_SOrc,
		D3_Drawbl_Atom... Atomg)
	{
		super(Parnt,LOc_SOrc);
		Set_Drawbl_Atomg(Atomg);
	}
	@Finishd(Is_Finishd=false)
	public void Rmov()
	{
		Rmov_From_SpAc();
		List_In().remove(this);
	}

	public static abstract class Standrdizd_Polyhedron
						 extends			Polyhedron
	{
		@Lin_DclAr @Neds_Ovrid(NEds=Yes) @Finishd(Is_Finishd=false)
		public abstract int[] Drawblg_ShAp();
		@Lin_DclAr @Neds_Ovrid(NEds=No) @Finishd(Is_Finishd=false)
		public D3_Drawbl_Atom[] Blank_Drawblg(Polyhedron Parnt)
		{
			int[] ShAp=Drawblg_ShAp();
			D3_Drawbl_Atom[] Drawblg=new D3_Drawbl_Atom[ShAp.length];
			for(int IndX=0;
				IndX<ShAp.length;
				IndX+=1)
			{
				Drawblg[IndX]=new Drawbl_D3_Polygon<>(
					new D3_Polygon<>(
						new ArA_LOcg(Get_SpAc(),ShAp[IndX])),
						No_Filr,false);
			}

			return Drawblg;
		}
		@Lin_DclAr @Neds_Ovrid(NEds=Nutrl)
		public abstract void Set_Polygong
		(Polyhedron Polyhedron,D3_Drawbl_Atom[] Polygong,
			double X,
			double Y,
			double Z);
			@Lin_DclAr @Neds_Ovrid(NEds=No)
			public void Mak_Polygong
			(Polyhedron Polyhedron,D3_Drawbl_Atom[] Polygong,Object LOc_SOrc)
			{
				double X,Y,Z;
				if(LOc_SOrc instanceof LOc LOc)
				{
					X=LOc.Get_COrd(0);
					Y=LOc.Get_COrd(1);
					Z=LOc.Get_COrd(2);
				}
				else if(LOc_SOrc instanceof double[] SOrc)
				{
					X=SOrc[0];
					Y=SOrc[1];
					Z=SOrc[2];
				}
				else
				{
					X=0;
					Y=0;
					Z=0;
				}
				Set_Polygong(Polyhedron,Polygong,X,Y,Z);
			}
			@Lin_DclAr @Neds_Ovrid(NEds=No)
			public D3_Drawbl_Atom[] Mak_Polygong
			(Polyhedron Polyhedron,Object LOc_SOrc)
			{
				D3_Drawbl_Atom[] Polygong=Blank_Drawblg(Polyhedron);
				Mak_Polygong(Polyhedron,Polygong,LOc_SOrc);

				return Polygong;
			}
			@Lin_DclAr
			public abstract void UpdAt_Polygong(
				double X,
				double Y,
				double Z);
				@Override @Neds_Ovrid(NEds=No)
				public void UpdAt_Polygong()
				{
					double[] Loc=Get_LOc_CoP_As_ArA();
					UpdAt_Polygong(
						Loc[0],
						Loc[1],
						Loc[2]);
				}

		public double RotAtn=Pi3_4th;
			public void RotAt(double Vectr)
			{
				RotAtn+=Vectr;
				UpdAt_Polygong();
			}

		public double[]
			Angl,
			Rot_Ad=new double[Rot_Ad_Num()];
			public abstract int Rot_Ad_Num();
			public abstract void Set_Rot_Ad();
		public abstract void UpdAt_Dr(double To_X,double To_Y);

		@Lin_DclAr
		public void Init_Drawblg(Object LOc_SOrc)
		{
			Set_Drawbl_Atomg(Mak_Polygong(this,LOc_SOrc));
			Set_Rot_Ad();
			UpdAt_Polygong();
		}
		public Standrdizd_Polyhedron(RL_LOc_Havr Parnt,Object LOc_SOrc)
		{super(Parnt,LOc_SOrc);}
	}
}