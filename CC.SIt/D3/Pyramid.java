package DDDTutorial_Modd.D3;

import CC.COd.Finishd;

import CC.Encycloped.Abs.Scal.Gom.LOc;
import CC.Encycloped.Abs.Scal.Gom.ShAp.D3_Polygon;
import CC.Encycloped.Abs.Scal.Physc.SIt.Filr;
import CC.Encycloped.Abs.Scal.Gom.ArA_LOcg;
import CC.Encycloped.Abs.Scal.Physc.Physc_SpAc;
import java.awt.*;

import static CC.Cam_CalculAtr.Pi4th;
import static CC.Encycloped.Abs.Scal.Gom.Gom.Hyp;
import static CC.Encycloped.Abs.Scal.Physc.SIt.Filr.Gar_Filr;
import static CC.List.BAs_ArA.*;
import static java.lang.Math.*;

public class Pyramid extends Colrd_Polyhedron
{
	public double
		X1,X2,X3,X4,X5,
		Y1,Y2,Y3,Y4,Y5;

	@Override
	public int[] Drawblg_ShAp()
	{return new int[]{4,3,3,3,3};}
	@Override
	public void Set_Polygong
	(Polyhedron Polyhedron,D3_Drawbl_Atom[] Polygong,
		double X,double Y,double Z,
		double X_LNg,double Y_LNg,double Z_LNg,
	Object Filr_SOrc,boolean Is_Visbl)
	{
		Filr Filr=Gar_Filr(Filr_SOrc);
		double
			X_Top=X+X_LNg,
			Y_Top=Y+Y_LNg,
			Z_Top=Z+Z_LNg;
		Physc_SpAc SpAc=Get_SpAc();

		Polygong[0]=new Drawbl_D3_Polygon<>(
			new D3_Polygon(new ArA_LOcg(SpAc,
				ABBA(X,X_Top),
				AABB(Y,Y_Top),
				A4(Z))),
			Filr,Is_Visbl);
		Polygong[1]=new Drawbl_D3_Polygon<>(
			new D3_Polygon(new ArA_LOcg(SpAc,
				AAB(X,X_Top),
				A3(Y),
				ABB(Z,Z_Top))),
			Filr,Is_Visbl);
		Polygong[2]=new Drawbl_D3_Polygon<>(
			new D3_Polygon(new ArA_LOcg(SpAc,
				A3(X_Top),
				AAB(Y,Y_Top),
				ABB(Z,Z_Top))),
			Filr,Is_Visbl);
		Polygong[3]=new Drawbl_D3_Polygon<>(
			new D3_Polygon(new ArA_LOcg(SpAc,
				AAB(X,X_Top),
				A3(Y_Top),
				ABB(Z,Z_LNg))),
			Filr,Is_Visbl);
		Polygong[4]=new Drawbl_D3_Polygon<>(
			new D3_Polygon(new ArA_LOcg(SpAc,
				A3(X),
				AAB(Y,Y_Top),
				ABB(Z,Z_Top))),
			Filr,Is_Visbl);
	}

	@Override @Finishd(Is_Finishd=false)
	public void Set_Rot_Ad()
	{
		Angl=new double[6];

		double
			X=X_LNg+.00001,
			Y=Y_LNg+.00001;

		double
			X_Dif=-X,
			Y_Dif=-Y;
		Angl[0]=atan(Y_Dif/X_Dif);
		if(X_Dif<0)
		{Angl[0]+=PI;}

		X_Dif=X;
		Y_Dif=-Y;
		Angl[1]=atan(Y_Dif/X_Dif);
		if(X_Dif<0)
		{Angl[1]+=PI;}

		X_Dif=X;
		Y_Dif=Y;
		Angl[2]=atan(Y_Dif/X_Dif);
		if(X_Dif<0)
		{Angl[2]+=PI;}

		X_Dif=-X;
		Y_Dif=Y;
		Angl[3]=atan(Y_Dif/X_Dif);
		if(X_Dif<0)
		{Angl[3]+=PI;}

		Rot_Ad[0]=Angl[0]+Pi4th;
		Rot_Ad[1]=Angl[1]+Pi4th;
		Rot_Ad[2]=Angl[2]+Pi4th;
		Rot_Ad[3]=Angl[3]+Pi4th;
	}

	@Override @Finishd(Is_Finishd=false)
	public void UpdAt_Dr(double To_X,double To_Y)
	{
		LOc RL_LOc=Get_RL_LOc();
		double X_Dif=To_X-(RL_LOc.Get_COrd(0)+X_LNg/2)+.00001;
		double Y_Dif=To_Y-(RL_LOc.Get_COrd(1)+Y_LNg/2)+.00001;

		double Angl_T=atan(Y_Dif/X_Dif)+.75*PI;

		if(X_Dif<0)
		{Angl_T+=PI;}

		RotAtn=Angl_T;
		UpdAt_Polygong();
	}
	@Override @Finishd(Is_Finishd=false)
	public void UpdAt_Polygong(double X,double Y,double Z)
	{
		Do_Somthing_W_Polygong();

		double
			Rad_Haf=Hyp(X_LNg,Y_LNg)*.5,
			X_Rad=X+(X_LNg*.5),
			Y_Rad=Y+(Y_LNg*.5),
			Z_Top=Z+Z_LNg;

			X1=X_Rad+Rad_Haf*cos(RotAtn+Rot_Ad[0]);
			X2=X_Rad+Rad_Haf*cos(RotAtn+Rot_Ad[1]);
			X3=X_Rad+Rad_Haf*cos(RotAtn+Rot_Ad[2]);
			X4=X_Rad+Rad_Haf*cos(RotAtn+Rot_Ad[3]);
			X5=X_Rad;

			Y1=Y_Rad+Rad_Haf*sin(RotAtn+Rot_Ad[0]);
			Y2=Y_Rad+Rad_Haf*sin(RotAtn+Rot_Ad[1]);
			Y3=Y_Rad+Rad_Haf*sin(RotAtn+Rot_Ad[2]);
			Y4=Y_Rad+Rad_Haf*sin(RotAtn+Rot_Ad[3]);
			Y5=Y_Rad;

		double[]
			ZBBT=AAB(Z,Z_Top),
			ZBTB=ABA(Z,Z_Top);

		Set_XYZ(0,
			ABCD(X1,X2,X3,X4),
			ABCD(Y1,Y2,Y3,Y4),
			A4(Z));
		Set_XYZ(1,
			ABC(X1,X5,X2),
			ABC(Y1,Y5,Y2),
			ZBTB);
		Set_XYZ(2,
			ABC(X3,X2,X5),
			ABC(Y3,Y2,Y5),
			ZBBT);
		Set_XYZ(3,
			ABC(X3,X5,X4),
			ABC(Y3,Y5,Y4),
			ZBTB);
		Set_XYZ(4,
			ABC(X1,X4,X5),
			ABC(Y1,Y4,Y5),
			ZBBT);
	}

	@Override @Finishd(Is_Finishd=true)
	public String Get_List_NAm()
	{return "Pyramid";}

	@Override @Finishd(Is_Finishd=true)
	public int Polygon_Num()
	{return 5;}

	@Override @Finishd(Is_Finishd=false)
	public int Rot_Ad_Num()
	{return 4;}

	@Finishd(Is_Finishd=false)
	public Pyramid(Physc_SpAc SpAc,Object LOc_SOrc,
		double X_LNg,double Y_LNg,double Z_LNg,
	Color Colr)
	{
		super(SpAc,LOc_SOrc,
			X_LNg,Y_LNg,Z_LNg,
		Colr);
	}
		@Finishd(Is_Finishd=false)
		public Pyramid(Physc_SpAc SpAc,Object LOc_SOrc,
			double LNg,
		Color Colr)
		{
			super(SpAc,LOc_SOrc,
				LNg,
			Colr);
		}
}