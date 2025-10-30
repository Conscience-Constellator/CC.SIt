package DDDTutorial_Modd.D3;

import CC.Encycloped.Abs.Scal.Gom.LOcg_Havr;
import CC.Encycloped.Abs.Scal.Gom.RL_LOc_Havr;
import CC.Encycloped.Abs.Scal.Physc.Physc_SpAc;
import CC.Encycloped.Abs.Scal.Gom.*;
import CC.Encycloped.Abs.Scal.Gom.ShAp.Out_Box_Getbl;
import CC.Encycloped.Abs.Scal.Gom.ShAp.D3_Polygon;
import CC.Encycloped.Abs.Scal.Gom.SpAc_Ocupier.SpAc_Ocupier_Imp;
import java.awt.*;
import java.util.ArrayList;
import java.util.concurrent.ThreadLocalRandom;
import static CC.Encycloped.Abs.Scal.Gom.Gom.LOc_Shuflr.Hyp_Shuflr;
import static java.util.concurrent.ThreadLocalRandom.current;

public class TerAn extends SpAc_Ocupier_Imp<Physc_SpAc> implements Out_Box_Getbl
{
	@Override
	public int Get_Dim_Num()
	{return 3;}
	@Override
	public void Ad_To_SpAc(Physc_SpAc SpAc)
	{SpAc.Ad_Sortd_Object(this);}
	@Override
	public void Rmov_From_SpAc(Physc_SpAc SpAc)
	{SpAc.Rmov_Sortd_Object(this);}

	public RL_LOc_Havr[][] VrtXg;

	public Drawbl_D3_Polygon<D3_Polygon<Physc_SpAc,LOcg_Havr<Physc_SpAc>>>[][] Polygong;
	public Polyhedron Polyhedron;

	@Override
	public void Get_Bordr_Out_Box_StRt(double[] Box)
	{Polyhedron.Get_Bordr_Out_Box_StRt(Box);}
	@Override
	public void Get_Bordr_Out_Box(double[] Box)
	{Polyhedron.Get_Bordr_Out_Box(Box);}

	public TerAn(RL_LOc_Havr Parnt,Object Loc_Sorc,double SIz,int A_LNg,int B_LNg,Color Colr)
	{
		super(Parnt,Loc_Sorc);

		VrtXg=new RL_LOc_Havr[B_LNg+1][A_LNg+1];
		ThreadLocalRandom Shuflr=current();
		for(int B=0;
			B<B_LNg+1;
			B+=1)
		{
			for(int A=0;
				A<A_LNg+1;
				A+=1)
			{
				VrtXg[B][A]=new RL_LOc_Havr_ConcrEt(this,
					A*SIz,
					B*SIz,
					0);
				VrtXg[B][A].Mov(Hyp_Shuflr.Shufl(Shuflr,SIz/2));
			}
		}

		this.Polygong=new Drawbl_D3_Polygon[B_LNg][A_LNg*2];
		Polyhedron=new Polyhedron(this,null);
		ArrayList<Drawbl_D3_Polygon<D3_Polygon<Physc_SpAc,LOcg_Havr<Physc_SpAc>>>> Polygong=new ArrayList<>();
		for(int B=0;
			B<B_LNg;
			B+=1)
		{
			for(int A=0;
				A<A_LNg;
				A+=1)
			{
				int A_=A*2;
				RL_LOc_Havr
					BB=VrtXg[B][A],
					BT=VrtXg[B][A+1],
					TB=VrtXg[B+1][A],
					TT=VrtXg[B+1][A+1];
				Drawbl_D3_Polygon<D3_Polygon<Physc_SpAc,LOcg_Havr<Physc_SpAc>>> Polygon=new Drawbl_D3_Polygon<>(new D3_Polygon<>(
					BB,TB,BT
				),Colr);
				this.Polygong[B][A_]=Polygon;
				Polygong.add(Polygon);
				Polygon=new Drawbl_D3_Polygon<>(new D3_Polygon<>(
					TB,BT,TT
				),Colr);

				this.Polygong[B][A_+1]=Polygon;
				Polygong.add(Polygon);
			}
		}
		Polyhedron.Set_Drawbl_Atomg(Polygong);
	}
}