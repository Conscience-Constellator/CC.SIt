package DDDTutorial_Modd.D2;

import CC.COd.Finishd;
import CC.COd.Neds_Ovrid;
import static CC.COd.Neds_Ovrid.*;

import CC.Encycloped.Abs.Scal.Physc.Colr.Colr_Havr;
import CC.Encycloped.Abs.Scal.Physc.SIt.RsOrc_Filr;
import CC.Encycloped.Abs.Scal.Physc.SIt.RsOrc_Filr.Bound_RsOrc_Filr;
import CC.$.Q$Q.Int1$1;
import java.awt.*;
import static CC.Encycloped.Abs.Scal.Physc.Colr.Colr.New_Colr;
import static CC.Encycloped.Abs.Scal.Physc.Colr.Colr.Shufl_Colr;
import static MAn.MAn.Warnng_Colr;

public class Bound_Colr_Filr extends Bound_RsOrc_Filr<Color> implements Colr_Havr
{
	@Override @Neds_Ovrid(NEds=No) @Finishd(Is_Finishd=true)
	public Color Get_Colr()
	{return Get_RsOrc();}
//	@Override @Finishd(Is_Finishd=true)
//	public void Set_RsOrc(Color Colr)
//	{
//		if(Colr.getRGB()==0)
//		{throw new RuntimeException();}
//		super.Set_RsOrc(Colr);
//		out.println(Get_Colr());
//	}
	@Override @Finishd(Is_Finishd=true)
	public void Set_Colr(Color Colr)
	{Set_RsOrc(Colr);}
	@Override @Finishd(Is_Finishd=true)
	public void Mod(Int1$1 Mod)
	{Mod_Colr(Mod);}

	@Override @Finishd(Is_Finishd=true)
	public boolean NEds_Prev_Data()
	{return false;}

	@Override @Finishd(Is_Finishd=true)
	public String toString()
	{return "Bound_Colr_Filr("+Get_RsOrc()+')';}

	@Finishd(Is_Finishd=false)
	public Bound_Colr_Filr(Color Colr)
	{super(RsOrc_Filr.Colr_Filr.Inst,Colr);}
		@Finishd(Is_Finishd=true)
		public Bound_Colr_Filr(int Colr)
		{this(New_Colr(Colr));}

	@Finishd(Is_Finishd=true)
	public static final Bound_Colr_Filr Colr_Shuflr=new Bound_Colr_Filr(Warnng_Colr)
	{
		@Override @Finishd(Is_Finishd=true)
		public Color Get_RsOrc()
		{return Shufl_Colr();}
	};
}