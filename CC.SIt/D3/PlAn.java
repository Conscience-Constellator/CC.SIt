package DDDTutorial_Modd.D3;

import CC.Encycloped.Abs.Scal.Gom.ArA_LOcg;
import CC.Encycloped.Abs.Scal.Gom.ShAp.D3_Polygon;
import CC.Encycloped.Abs.Scal.Gom.Hyp_Vectr;

import static CC.List.BAs_ArA.ABC;

public class PlAn
{
	public Hyp_Vectr A,B,Norml;
		public void Set_Vectrs(
			Hyp_Vectr A,
			Hyp_Vectr B)
		{
			this.A=A;
			this.B=B;
			Norml=A.Cros_Product(B);
		}
	public double[] Point=new double[3];

	public void Set(
		Hyp_Vectr A,
		Hyp_Vectr B,
	double[] Point)
	{
		Set_Vectrs(A,B);
		this.Point=Point;
	}

	public PlAn(
		double XA,double XB,double XC,
		double YA,double YB,double YC,
		double ZA,double ZB,double ZC)
	{
		Set(
			new Hyp_Vectr(
				XB-XA,
				YB-YA,
				ZB-ZA),
			new Hyp_Vectr(
				XC-XA,
				YC-YA,
				ZC-ZA),
		ABC(XA,YA,ZA));
	}
		public PlAn(ArA_LOcg Locg)
		{
			this(
				Locg.X[0],Locg.X[1],Locg.X[2],
				Locg.Y[0],Locg.Y[1],Locg.Y[2],
				Locg.Z[0],Locg.Z[1],Locg.Z[2]);
		}
			public PlAn(D3_Polygon<?,ArA_LOcg<?>> Polygon)
			{this(Polygon.Get_Rapd_LOcg());}
	public PlAn(
		Hyp_Vectr A,
		Hyp_Vectr B,
	double[] Point)
	{Set(A,B,Point);}
}
