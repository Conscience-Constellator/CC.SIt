package DDDTutorial_Modd.D3;

import CC.COd.Lin_DclAr;

import CC.Encycloped.Abs.Scal.Gom.ShAp.Out_Box_Getbl;
import CC.Encycloped.Abs.Scal.Gom.RL_LOc_Havr;
import CC.Encycloped.Abs.Scal.Physc.SIt.Graphc_Object;

public abstract class Polyhedron_ extends Graphc_Object implements Out_Box_Getbl
{
	@Override
	public int Get_Dim_Num()
	{return 3;}

	@Override
	public void Parnt(RL_LOc_Havr PArnt)
	{
		super.Parnt(PArnt);
		Get_SpAc().Ad_Sortd_Object(this,Get_List_NAm());
	}
	@Override
	public void UnpArnt_No_Nul(RL_LOc_Havr PArnt)
	{
		super.UnpArnt_No_Nul(PArnt);
		PArnt.Get_SpAc().Rmov_Sortd_Object(this,Get_List_NAm());
	}

	@Lin_DclAr
	public abstract int Polygon_Num();

	@Lin_DclAr
	public abstract void UpdAt_Polygong();
	@Override
	public void UpdAt()
	{
		UpdAt_Polygong();
		super.UpdAt();
	}

	public int Box_Num()
	{return Polygon_Num();}

	public Polyhedron_(RL_LOc_Havr Parnt,Object Loc_Sorc)
	{
		super(Parnt,Loc_Sorc);
		List_In().add(this);
	}
}