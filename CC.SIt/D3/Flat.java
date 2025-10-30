package DDDTutorial_Modd.D3;

import CC.COd.Lin_DclAr;
import CC.COd.Neds_Ovrid;
import static CC.COd.Neds_Ovrid.*;

import CC.Encycloped.Abs.Scal.Physc.SIt.Filr;
import CC.Encycloped.Abs.Scal.Gom.Hyp_Vectr;

public interface Flat<
	Projectn_Typ extends D3_Projectn>
	extends D3_Drawbl_Atom<Projectn_Typ>
{
	@Lin_DclAr
	byte Get_Latrl();
	@Lin_DclAr
	void Set_Latrl(byte Latrl);
	@Lin_DclAr
	Hyp_Vectr CoP_FAc_Norml();
	@Lin_DclAr
	void UpdAt_FAc_Norml();

	//<editor-fold desc="SCul">
	@Lin_DclAr @Neds_Ovrid(NEds=No)
	default void Set_Atom(
		boolean Is_Visbl,Filr Filr,boolean Is_TRgetbl)
	{
		Set_Is_Visbl(Is_Visbl);
		Set_Filr(Filr);
		Set_Is_TRgetbl(Is_TRgetbl);
	}
	@Lin_DclAr @Neds_Ovrid(NEds=No)
	default void Set_Atom(
		Polyhedron Polyhedron)
	{
//		out.println("Ad");

//		if(!Atom.Is_Visbl())
		{
//			out.println("Ad");

			Set_Is_Visbl(true);
			Polyhedron.Gar_Has_Drawbl_Atom(this);
		}
	}
		@Lin_DclAr @Neds_Ovrid(NEds=No)
		default void Set_Atom(
			Polyhedron Polyhedron,
			Filr Filr,boolean Is_TRgetbl)
		{
			Set_Atom(Polyhedron);
			Set_Filr(Filr);
			Set_Is_TRgetbl(Is_TRgetbl);
		}
			@Lin_DclAr @Neds_Ovrid(NEds=No)
			default void Set_Atom(
				Polyhedron Polyhedron,
				Filr Filr,boolean Is_TRgetbl,byte Latrl)
			{
				Set_Atom(Polyhedron,Filr,Is_TRgetbl);
				Set_Latrl(Latrl);
			}
	@Lin_DclAr @Neds_Ovrid(NEds=No)
	default void Cul_Atom(
		Polyhedron Polyhedron)
	{
//		if(Atom.Is_Visbl())
		{
			this.Set_Is_Visbl(false);
			this.Set_Is_TRgetbl(false);
			Polyhedron.Gar_Hasnt_Drawbl_Atom(this);
		}
	}
	@Lin_DclAr @Neds_Ovrid(NEds=No)
	default void SCul_Atom(boolean Shud_B_IntegrAtd,
		Polyhedron Polyhedron,
		Filr Filr,boolean Is_TRgetbl,byte Latrl)
	{
		if(Shud_B_IntegrAtd)
		{Set_Atom(Polyhedron,Filr,Is_TRgetbl,Latrl);}
		else
		{Cul_Atom(Polyhedron);}
	}
		@Lin_DclAr @Neds_Ovrid(NEds=No)
		default void SCul_Atom(boolean Shud_B_IntegrAtd,
			Polyhedron Polyhedron,
			Filr Filr,boolean Is_TRgetbl)
		{
			if(Shud_B_IntegrAtd)
			{Set_Atom(Polyhedron,Filr,Is_TRgetbl);}
			else
			{Cul_Atom(Polyhedron);}
		}
	//</editor-fold>
}