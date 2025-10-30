package DDDTutorial_Modd.D3;

import CC.COd.Finishd;
import CC.COd.Lin_DclAr;
import CC.COd.Neds_Ovrid;
import static CC.COd.Neds_Ovrid.*;

import CC.Encycloped.Abs.Scal.Physc.SIt.Drawbl_Atom.Atom_Projectn;
import java.util.List;
import static CC.List.List_X.Sort;

public interface D3_Projectn<
	Atom_Typ extends D3_Drawbl_Atom>
	extends Atom_Projectn<Atom_Typ>
{

	@Override @Neds_Ovrid(NEds=No) @Finishd(Is_Finishd=true)
	Atom_Typ Get_Projectd();
	@Override @Finishd(Is_Finishd=true)
	void Set_Projectd(Atom_Typ Atom);

	@Override @Finishd(Is_Finishd=true)
	default void Get_Avrg_LOc(double[] LOc)
	{Get_Projectd().Get_Avrg_LOc(LOc);}

	@Lin_DclAr @Finishd(Is_Finishd=true)
	void UpdAt_New();

	abstract class D3_Projectn_ConcrEt<Atom_Typ extends D3_Drawbl_Atom>
		extends Atom_Projectn_ConcrEt<Atom_Typ>
		implements D3_Projectn<Atom_Typ>
	{
		//<editor-fold desc="Distnc">
			public double Distnc_Avrg;
			@Finishd(Is_Finishd=false)
			public static <Projectn_Typ extends D3_Projectn>int UpdAt_Ordr(
				List<Projectn_Typ> List,
				List<Projectn_Typ> New_Ordr)
			{
				int Do_Draw_Num=0,IndX=0;
				for(;IndX<List.size()&&Do_Draw_Num<New_Ordr.size()
					;IndX+=1)
				{
					Projectn_Typ Atom=List.get(IndX);
					if(Atom.Do_Draw())
					{
						New_Ordr.set(Do_Draw_Num,Atom);
						Do_Draw_Num+=1;
					}
				}
				for(;IndX<List.size()
					;IndX+=1)
				{
					Projectn_Typ Atom=List.get(IndX);
					if(Atom.Do_Draw())
					{
						New_Ordr.add(Atom);
						Do_Draw_Num+=1;
					}
				}
				Sort(New_Ordr,D3_Projectn::Get_Distnc,Do_Draw_Num);

				return Do_Draw_Num;
			}
		//</editor-fold>

		@Finishd(Is_Finishd=true)
		public D3_Projectn_ConcrEt(Atom_Typ Atom)
		{super(Atom);}
	}
}