package DDDTutorial_Modd.D3;

import CC.Encycloped.Abs.Scal.Gom.ArA_LOcg;
import CC.Encycloped.Abs.Scal.Gom.LOcg_Havr;
import CC.Encycloped.Abs.Scal.Gom.ShAp.D3_Polygon;
import CC.Encycloped.Abs.Scal.Gom.LOc;
import CC.Encycloped.Abs.Scal.Gom.RL_LOc_Havr;
import CC.Encycloped.Abs.Scal.Physc.Physc_SpAc;

import static CC.List.BAs_ArA.*;

public class Cros_SqAr extends Colrd_Polyhedron
{
	@Override
	public int Rot_Ad_Num(){return 0;}
	@Override
	public void Set_Rot_Ad(){}
	@Override
	public int Polygon_Num()
	{return 3;}
	@Override
	public int[] Drawblg_ShAp()
	{return new int[]{4,4,4};}
	public void Set_Polygong(Drawbl_D3_Polygon[] Polygong,
		double X,double Y,double Z,
		double X_LNg,double Y_LNg,double Z_LNg,
		Object Filr_Sorc,boolean Is_Visbl)
	{}

	@Override
	public void Set_Polygong
	(Polyhedron Polyhedron,D3_Drawbl_Atom[] Polygong,
		double X,double Y,double Z,
		double X_LNg,double Y_LNg,double Z_LNg,
		Object Filr_Sorc,boolean Is_Visbl)
	{
		double
			X_Rad=X_LNg/2,
				X_Bot=X-X_Rad,
				X_Top=X+X_Rad,
			Y_Rad=Y_LNg/2,
				Y_Bot=Y-Y_Rad,
				Y_Top=Y+Y_Rad,
			Z_Rad=Z_LNg/2,
				Z_Bot=Z-Z_Rad,
				Z_Top=Z+Z_Rad;
		Physc_SpAc SpAc=Get_SpAc();

		Polygong[0]=new Drawbl_D3_Polygon<>(
			new D3_Polygon(
			new ArA_LOcg(SpAc,
				A4(X),
				ABBA(Y_Bot,Y_Top),
				AABB(Z_Bot,Z_Top))),
			Filr_Sorc,Is_Visbl);
		Polygong[1]=new Drawbl_D3_Polygon<>(
			new D3_Polygon(
				new ArA_LOcg(SpAc,
					ABBA(X_Bot,X_Top),
					A4(Y),
					AABB(Z_Bot,Z_Top))),
			Filr_Sorc,Is_Visbl);
		Polygong[2]=new Drawbl_D3_Polygon<>(
			new D3_Polygon(
				new ArA_LOcg(SpAc,
					ABBA(X_Bot,X_Top),
					AABB(Y_Bot,Y_Top),
					A4(Z))),
			Filr_Sorc,Is_Visbl);
	}
	@Override
	public void UpdAt_Polygong(double X,double Y,double Z)
	{
		double
			X_Rad=X_LNg/2,
				X_Bot=X+X_Rad,
				X_Top=X-X_Rad,
			Y_Rad=Y_LNg/2,
				Y_Bot=Y+Y_Rad,
				Y_Top=Y-Y_Rad,
			Z_Rad=Z_LNg/2,
				Z_Bot=Z+Z_Rad,
				Z_Top=Z-Z_Rad;

		((Drawbl_D3_Polygon<D3_Polygon<Physc_SpAc,LOcg_Havr<Physc_SpAc>>>)Drawbl_Atomg[0]).Get_Rapd_LOcg().Get_Rapd_LOcg().Set_LOcg(
			A4(X),
			ABBA(Y_Bot,Y_Top),
			AABB(Z_Bot,Z_Top));
		((Drawbl_D3_Polygon<D3_Polygon<Physc_SpAc,LOcg_Havr<Physc_SpAc>>>)Drawbl_Atomg[1]).Get_Rapd_LOcg().Get_Rapd_LOcg().Set_LOcg(
			ABBA(X_Bot,X_Top),
			A4(Y),
			AABB(Z_Bot,Z_Top));
		((Drawbl_D3_Polygon<D3_Polygon<Physc_SpAc,LOcg_Havr<Physc_SpAc>>>)Drawbl_Atomg[2]).Get_Rapd_LOcg().Get_Rapd_LOcg().Set_LOcg(
			ABBA(X_Bot,X_Top),
			AABB(Y_Bot,Y_Top),
			A4(Z));
	}
	@Override
	public void UpdAt_Dr(
		double To_X,
		double To_Y)
	{}

	public Cros_SqAr(RL_LOc_Havr Parnt,LOc LOc,
		double LNg,
		Object Filr_SOrc)
	{super(Parnt,LOc,LNg,Filr_SOrc);}
}