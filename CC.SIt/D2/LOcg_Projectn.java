package DDDTutorial_Modd.D2;

import CC.COd.Finishd;

import CC.Encycloped.Abs.Scal.Physc.Physc_SpAc;
import DDDTutorial_Modd.D3.Drawbl_LOcg.Drawbl_LOcg_Projectn.Drawbl_LOcg_Projectn_ConcrEt;
import DDDTutorial_Modd.D3.Drawbl_LOcg;
import CC.Encycloped.Abs.Scal.Gom.LOcg_Havr;

import static DDDTutorial_Modd.D2.Pixl.SAm;

public class LOcg_Projectn<Atom_Typ extends Drawbl_LOcg>
	extends Drawbl_LOcg_Projectn_ConcrEt<LOcg_Havr<Physc_SpAc>,Atom_Typ>
{
	@Override @Finishd(Is_Finishd=false)
	public boolean Is_In(int X,int Y)
	{
		double[] LOc=new double[3];
		for(int IndX=0;
			IndX<Get_LOc_Num();
			IndX+=1)
		{
			Get_LOc(IndX,LOc);
			if(SAm(
				X,Y,
				(int)LOc[0],(int)LOc[1]))
			{return true;}
		}
		return false;
	}

	@Finishd(Is_Finishd=false)
	public LOcg_Projectn(Atom_Typ Locg)
	{super(Locg);}
}