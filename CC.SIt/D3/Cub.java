package DDDTutorial_Modd.D3;

import CC.COd.Finishd;

import CC.Encycloped.Abs.Scal.Gom.LOc;
import CC.Encycloped.Abs.Scal.Physc.Physc_SpAc;
import CC.Encycloped.Abs.Scal.Physc.SIt.Filr;
import CC.Encycloped.Abs.Scal.Gom.ArA_LOcg;
import CC.Encycloped.Abs.Scal.Gom.ShAp.D3_Polygon;
import CC.Encycloped.Abs.Scal.Gom.RL_LOc_Havr;
import java.awt.Color;

import static CC.Encycloped.Abs.Scal.Gom.Gom.Hyp;
import static CC.Encycloped.Abs.Scal.Physc.SIt.Filr.Gar_Filr;
import static CC.List.BAs_ArA.*;
import static java.lang.Math.*;

public class Cub extends Colrd_Polyhedron
{
	public double
		X1,X2,X3,X4,
		Y1,Y2,Y3,Y4;

	@Override
	public int[] Drawblg_ShAp()
	{return new int[]{4,4,4,4,4,4};}
	@Override
	public void Set_Polygong
	(Polyhedron Polyhedron,D3_Drawbl_Atom[] Polygong,
		double X,double Y,double Z,
		double X_LNg,double Y_LNg,double Z_LNg,
	Object Filr_Sorc,boolean Is_Visbl)
	{
		Filr Filr=Gar_Filr(Filr_Sorc);
		double
			X_Top=X+X_LNg,
			Y_Top=Y+Y_LNg,
			Z_Top=Z+Z_LNg;

		double[]
			ZBTTB=ABBA(Z,Z_Top),
			XBTTB=ABBA(X,X_Top),
			XBBTT=AABB(X,X_Top),
			YBBTT=AABB(Y,Y_Top);
		Physc_SpAc SpAc=Get_SpAc();

		Polygong[ZB_IndX]=new Drawbl_D3_Polygon<>(new D3_Polygon(new ArA_LOcg(SpAc,
			XBTTB,
			YBBTT,
			A4(Z))),
		Filr,Is_Visbl);
		Polygong[ZT_IndX]=new Drawbl_D3_Polygon<>(new D3_Polygon(new ArA_LOcg(SpAc,
			XBTTB,
			YBBTT,
			A4(Z_Top))),
		Filr,Is_Visbl);

		Polygong[YB_IndX]=new Drawbl_D3_Polygon<>(new D3_Polygon(new ArA_LOcg(SpAc,
			XBBTT,
			A4(Y),
			ZBTTB)),
		Filr,Is_Visbl);
		Polygong[YT_IndX]=new Drawbl_D3_Polygon<>(new D3_Polygon(new ArA_LOcg(SpAc,
			XBBTT,
			A4(Y_Top),
			ZBTTB)),
		Filr,Is_Visbl);

		Polygong[XB_IndX]=new Drawbl_D3_Polygon<>(new D3_Polygon(new ArA_LOcg(SpAc,
			A4(X),
			YBBTT,
			ZBTTB)),
		Filr,Is_Visbl);
		Polygong[XT_IndX]=new Drawbl_D3_Polygon<>(new D3_Polygon(new ArA_LOcg(SpAc,
			A4(X_Top),
			YBBTT,
			ZBTTB)),
		Filr,Is_Visbl);
	}

	@Override
	public int Rot_Ad_Num()
	{return 4;}
	public void Set_Rot_Ad()
	{
		Angl=new double[4];

		double
			X=X_LNg/2+.00001,
			Y=Y_LNg/2+.00001;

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

		Rot_Ad[0]=Angl[0]+.25*PI;
		Rot_Ad[1]=Angl[1]+.25*PI;
		Rot_Ad[2]=Angl[2]+.25*PI;
		Rot_Ad[3]=Angl[3]+.25*PI;
	}

	@Override
	public void UpdAt_Dr(double To_X,double To_Y)
	{
		LOc RL_LOc=Get_RL_LOc();
		double
			X_Dif=To_X-(RL_LOc.Get_COrd(0)+X_LNg/2)+.00001,
			Y_Dif=To_Y-(RL_LOc.Get_COrd(1)+Y_LNg/2)+.00001;

		double Angl_T=atan(Y_Dif/X_Dif)+.75*PI;

		if(X_Dif<0)
		{Angl_T+=PI;}

		RotAtn=Angl_T;
		UpdAt_Polygong();
	}
	@Override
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

		Y1=Y_Rad+Rad_Haf*sin(RotAtn+Rot_Ad[0]);
		Y2=Y_Rad+Rad_Haf*sin(RotAtn+Rot_Ad[1]);
		Y3=Y_Rad+Rad_Haf*sin(RotAtn+Rot_Ad[2]);
		Y4=Y_Rad+Rad_Haf*sin(RotAtn+Rot_Ad[3]);

		double[] ZBTTB=ABBA(Z,Z_Top);

		Set_XYZ(ZB_IndX,
			ABCD(X1,X2,X3,X4),
			ABCD(Y1,Y2,Y3,Y4),
			A4(Z));
		Set_XYZ(ZT_IndX,
			ABCD(X4,X3,X2,X1),
			ABCD(Y4,Y3,Y2,Y1),
			A4(Z_Top));

		Set_XYZ(YB_IndX,
			AABB(X1,X2),
			AABB(Y1,Y2),
			ZBTTB);
		Set_XYZ(YT_IndX,
			AABB(X3,X4),
			AABB(Y3,Y4),
			ZBTTB);

		Set_XYZ(XB_IndX,
			AABB(X4,X1),
			AABB(Y4,Y1),
			ZBTTB);
		Set_XYZ(XT_IndX,
			AABB(X2,X3),
			AABB(Y2,Y3),
			ZBTTB);
	}

	@Override @Finishd(Is_Finishd=true)
	public String Get_List_NAm()
	{return "Cub";}

	public static final int
		ZB_IndX=0,ZT_IndX=1,
		YB_IndX=2,YT_IndX=4,
		XB_IndX=5,XT_IndX=3;
	@Override
	public int Polygon_Num()
	{return 6;}
	
	public Cub(RL_LOc_Havr Parnt,Object Loc_Sorc,
		double X_LNg,double Y_LNg,double Z_LNg,
		Color Colr)
	{
		super(Parnt,Loc_Sorc,
			X_LNg,Y_LNg,Z_LNg,
		Colr);
	}
		public Cub(RL_LOc_Havr Parnt,Object Loc_Sorc,
			double LNg,
			Color Colr)
		{super(Parnt,Loc_Sorc,LNg,Colr);}
}