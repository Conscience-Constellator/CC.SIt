package DDDTutorial_Modd.D3;

import CC.Encycloped.Abs.Scal.Gom.ShAp.Out_Box_Getbl;
import CC.Encycloped.Abs.Scal.Gom.RL_LOc_Havr;
import CC.Encycloped.Abs.Scal.Physc.Physc_LMNt;
import CC.Encycloped.Abs.Scal.Physc.SpAc_Object;
import java.util.HashMap;
import java.util.Map;

public class Point_ extends SpAc_Object implements Out_Box_Getbl
{
	public Point_(RL_LOc_Havr Parnt,Object Loc_Sorc,
		Map<String,Physc_LMNt> Physcg)
	{
		super(Parnt,Loc_Sorc);
		Set_Physcg(Physcg);

		UpdAt();
	}
		public Point_(RL_LOc_Havr Parnt,Object Loc_Sorc)
		{this(Parnt,Loc_Sorc,new HashMap<>());}

	@Override
	public void Get_Bordr_Out_Box_StRt(double[] Box)
	{((Out_Box_Getbl)Get_Physc_LMNt("SEn")).Get_Bordr_Out_Box_StRt(Box);}
	@Override
	public void Get_Bordr_Out_Box(double[] Box)
	{((Out_Box_Getbl)Get_Physc_LMNt("SEn")).Get_Bordr_Out_Box(Box);}
}