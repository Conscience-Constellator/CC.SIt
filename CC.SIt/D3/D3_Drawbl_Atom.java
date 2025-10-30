package DDDTutorial_Modd.D3;

import CC.COd.Neds_Ovrid;
import static CC.COd.Neds_Ovrid.*;

import CC.Encycloped.Abs.Scal.Physc.SIt.Drawbl_Atom;
import static CC.Encycloped.Abs.Scal.Physc.SIt.Img.Litng;
import static CC.Encycloped.Abs.Scal.Physc.Colr.Colr.ShAd;

public interface D3_Drawbl_Atom<
	Projectn_Typ extends D3_Projectn>
	extends Drawbl_Atom<Projectn_Typ>
{
	@Override @Neds_Ovrid(NEds=No)
	default int Get_Dim_Num()
	{return 3;}

//	@Lin_DclAr
//	public void Rmov()
//	{Polyhedron.Drawblg.}

	static <
		Atom_Typ extends D3_Drawbl_Atom
		> D3_Projectn[] MAk_Projectng(Atom_Typ... Atomg)
	{return Drawbl_Atom.MAk_Projectng(D3_Projectn.class,Atomg);}

	abstract class D3_Drawbl_Atom_ConcrEt<Projectn_Typ extends D3_Projectn>
		extends Drawbl_Atom_ConcrEt<Projectn_Typ> implements D3_Drawbl_Atom<Projectn_Typ>
	{
		public D3_Drawbl_Atom_ConcrEt(boolean Is_Visbl)
		{Set_Is_Visbl(Is_Visbl);}
			public D3_Drawbl_Atom_ConcrEt()
			{this(true);}
	}
}