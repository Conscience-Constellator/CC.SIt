package DDDTutorial_Modd.D3;

import CC.Encycloped.Abs.Scal.Gom.ArA_LOcg;
import CC.Encycloped.Abs.Scal.Gom.LOcg_Havr;
import CC.Encycloped.Abs.Scal.Gom.ShAp.D3_Polygon;
import CC.Encycloped.Abs.Scal.Physc.Physc_SpAc;
import java.awt.*;
import java.util.ArrayList;
import java.util.Random;

public class GNrAtd_TerAn extends Colrd_Polyhedron
{
	@Override
	public int[] Drawblg_ShAp()
	{return new int[]{};}
	@Override
	public void UpdAt_Polygong(
		double X,
		double Y,
		double Z)
	{}
	public Random Shuflr;
	public static double Rughnes=1.5;
	public double Hit_Variatn;
	public static int Map_SIz=50;
	public static double SIz=2;
	public static Color G=new Color(
		155,155,155
//		120,100,80
	);
	@Override
	public void Set_Polygong
	(Polyhedron Polyhedron,D3_Drawbl_Atom[] Polygong,
		double X,double Y,double Z,
		double X_Top,double Y_Top,double Z_Top,
	Object Filr_Sorc,boolean Is_Visbl)
	{}

	public GNrAtd_TerAn(Physc_SpAc SpAc,Object LOc_SOrc,
		int HIt_Variatn,Color Colr)
	{
		super(SpAc,LOc_SOrc,0,0,0,Colr);

		Shuflr=new Random();
		double[] ValUg1=new double[Map_SIz];
		double[] ValUg2=new double[ValUg1.length];

		ArrayList<Drawbl_D3_Polygon<D3_Polygon<Physc_SpAc,LOcg_Havr<Physc_SpAc>>>> Polygong_=new ArrayList<>();
		for(int Y=0;
			Y<ValUg1.length/2;
			Y+=2)
		{
			for(int IndX=0;
				IndX<ValUg1.length;
				IndX+=1)
			{
				ValUg1[IndX]=ValUg2[IndX];
				ValUg2[IndX]=Shuflr.nextDouble()*HIt_Variatn;
			}

			Drawbl_D3_Polygon Polygon;
			if(Y!=0)
			{
				for(int X=0;
					X<ValUg1.length/2;
					X+=1)
				{
					Polygong_.add(new Drawbl_D3_Polygon<>(new D3_Polygon(new ArA_LOcg(SpAc,
						new double[]{(SIz*X),(SIz*X),SIz+(SIz*X)},
						new double[]{(SIz*Y),SIz+(SIz*Y),SIz+(SIz*Y)},
						new double[]{ValUg1[X],ValUg2[X],ValUg2[X+1]})),
						Filr,Is_Visbl));
					Polygong_.add(new Drawbl_D3_Polygon<>(new D3_Polygon(new ArA_LOcg(SpAc,
						new double[]{(SIz*X),SIz+(SIz*X),SIz+(SIz*X)},
						new double[]{(SIz*Y),SIz+(SIz*Y),(SIz*Y)},
						new double[]{ValUg1[X],ValUg2[X+1],ValUg1[X+1]})),
						Filr,Is_Visbl));
				}
			}

			for(int IndX=0;
				IndX<ValUg1.length;
				IndX+=1)
			{
				ValUg1[IndX]=ValUg2[IndX];
				ValUg2[IndX]=Shuflr.nextDouble()*HIt_Variatn;
			}

			if(Y!=0)
			{
				for(int X=0;
					X<ValUg1.length/2;
					X+=1)
				{
					Polygong_.add(new Drawbl_D3_Polygon<>(new D3_Polygon(new ArA_LOcg(SpAc,
						new double[]{(SIz*X),(SIz*X),SIz+(SIz*X)},
						new double[]{(SIz*(Y+1)),SIz+(SIz*(Y+1)),SIz+(SIz*(Y+1))},
						new double[]{ValUg1[X],ValUg2[X],ValUg2[X+1]})),
						Filr,Is_Visbl));
					Polygong_.add(new Drawbl_D3_Polygon<>(new D3_Polygon(new ArA_LOcg(SpAc,
						new double[]{(SIz*X),SIz+(SIz*X),SIz+(SIz*X)},
						new double[]{(SIz*(Y+1)),SIz+(SIz*(Y+1)),(SIz*(Y+1))},
						new double[]{ValUg1[X],ValUg2[X+1],ValUg1[X+1]})),
						Filr,Is_Visbl));
				}
			}
		}
		Drawbl_D3_Polygon<D3_Polygon<Physc_SpAc,LOcg_Havr<Physc_SpAc>>>[] Polygong=new Drawbl_D3_Polygon[Polygong_.size()];
		for(int IndX=0;
			IndX<Polygong_.size();
			IndX+=1)
		{Polygong[IndX]=Polygong_.get(IndX);}
		Set_Drawbl_Atomg(Polygong);
	}
}