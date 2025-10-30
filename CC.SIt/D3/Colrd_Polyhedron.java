package DDDTutorial_Modd.D3;

import CC.COd.Lin_DclAr;
import CC.COd.Neds_Ovrid;
import static CC.COd.Neds_Ovrid.*;

import CC.Encycloped.Abs.Scal.Physc.Physc_SpAc;
import CC.Encycloped.Abs.Scal.Gom.LOcg_Havr;
import CC.Encycloped.Abs.Scal.Gom.ShAp.D3_Polygon;
import CC.Encycloped.Abs.Scal.Physc.SIt.Filr;
import CC.Encycloped.Abs.Scal.Gom.RL_LOc_Havr;
import DDDTutorial_Modd.D3.Polyhedron.Standrdizd_Polyhedron;

import static CC.Encycloped.Abs.Scal.Physc.SIt.Filr.Gar_Filr;

public abstract class	   Colrd_Polyhedron
			  extends Standrdizd_Polyhedron
{
	public double X_LNg,
				  Y_LNg,
				  Z_LNg;
		public void Set_LNg(double X,
							double Y,
							double Z)
		{
			X_LNg=X;
			Y_LNg=Y;
			Z_LNg=Z;
		}
	public Filr Filr;
		public void Set_Filr(Object SOrc)
		{this.Filr=Gar_Filr(SOrc);}
	public boolean Is_Visbl=true;

	@Lin_DclAr
	public abstract void Set_Polygong
	(Polyhedron Polyhedron,D3_Drawbl_Atom[] Polygong,
		double X,double Y,double Z,
		double X_Top,double Y_Top,double Z_Top,
	Object Filr_Sorc,boolean Is_Visbl);
	@Override
	@Neds_Ovrid(NEds=No)
	public void							   Set_Polygong(
		Polyhedron Polyhedron,D3_Drawbl_Atom[] Polygong,
		double X,double Y,double Z)
	{
		Set_Polygong(Polyhedron,Polygong,
			X,Y,Z,
			X_LNg,Y_LNg,Z_LNg,
		Filr,Is_Visbl);
	}

	@Lin_DclAr
	public void Set_XYZ(int IndX,double[] X,double[] Y,double[] Z)
	{
		((Drawbl_D3_Polygon<D3_Polygon<Physc_SpAc,LOcg_Havr<Physc_SpAc>>>)Drawbl_Atomg[IndX]).
			Get_BAs_LOcg_Havr().Set_LOcg(X,Y,Z);
	}

	@Override
	public int Rot_Ad_Num()
	{return 0;}
	@Override
	public void Set_Rot_Ad()
	{}

	@Override
	public void UpdAt_Dr(double To_X,double To_Y)
	{}

	public Colrd_Polyhedron(RL_LOc_Havr Parnt,Object LOc_SOrc)
	{super(Parnt,LOc_SOrc);}
	public Colrd_Polyhedron(RL_LOc_Havr Parnt,Object LOc_SOrc,
		double X_LNg,double Y_LNg,double Z_LNg,
		Object Filr_SOrc)
	{
		this(Parnt,LOc_SOrc);
		Set_LNg(X_LNg,Y_LNg,Z_LNg);
		Set_Filr(	 Filr_SOrc);
		Init_Drawblg(LOc_SOrc);
	}
		public Colrd_Polyhedron(RL_LOc_Havr Parnt,Object LOc_SOrc,double LNg,
			Object Filr_SOrc)
		{this(Parnt,LOc_SOrc,LNg,LNg,LNg,Filr_SOrc);}
}