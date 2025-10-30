package DDDTutorial_Modd.D3;

import CC.COd.Finishd;
import CC.COd.Neds_Ovrid;
import static CC.COd.Neds_Ovrid.*;

import CC.Encycloped.Abs.Scal.Physc.SIt.Drawbl_Atom.Atom_Projectn;
import CC.Encycloped.Abs.Scal.Physc.SIt.Filr;
import CC.Encycloped.Abs.Scal.Physc.SIt.Drawbl_Atom;
import static DDDTutorial_Modd.Util.Nul_Chek;

public interface Fild_Area<
	Projectn_Typ extends Atom_Projectn>
	extends Drawbl_Atom<Projectn_Typ>
{
	abstract class Fild_Area_ConcrEt<
		Projectn_Typ extends Atom_Projectn>
		extends Drawbl_Atom_ConcrEt<Projectn_Typ>
		implements Fild_Area<Projectn_Typ>
	{
		private Filr Filr;
			@Override @Neds_Ovrid(NEds=No) @Finishd(Is_Finishd=true)
			public final Filr Get_Filr()
			{return Filr;}
			@Override @Finishd(Is_Finishd=false)
			public void Set_Filr(Filr Filr)
			{this.Filr=Nul_Chek(Filr);}

		@Finishd(Is_Finishd=false)
		public Fild_Area_ConcrEt(Object Filr_SOrc,boolean Is_Visbl)
		{
			Set_Filr(Filr_SOrc);
			Set_Is_Visbl(Is_Visbl);
		}
			@Finishd(Is_Finishd=true)
			public Fild_Area_ConcrEt(Object Filr_SOrc)
			{this(Filr_SOrc,true);}
		@Finishd(Is_Finishd=false)
		public Fild_Area_ConcrEt(boolean Is_Visbl)
		{Set_Is_Visbl(Is_Visbl);}
			@Finishd(Is_Finishd=true)
			public Fild_Area_ConcrEt()
			{this(true);}
	}
}