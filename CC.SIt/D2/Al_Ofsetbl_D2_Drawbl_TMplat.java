package DDDTutorial_Modd.D2;

import CC.COd.Finishd;
import CC.Encycloped.Abs.Scal.Physc.ScrEn;
import DDDTutorial_Modd.D2.Al_Ofsetbl_D2_Drawbl_TMplat.Al_Ofsetbl_D2_Drawbl_TMplat_Projectn;
import DDDTutorial_Modd.D2.D2_Drawbl_TMplat.D2_Drawbl_TMplat_ConcrEt;
import CC.Encycloped.Abs.Scal.Gom.LOcg_Havr;
import CC.Encycloped.Abs.Scal.Physc.SIt.TMplatd_Atom.TMplatd_Projectn;

import java.awt.*;
import static CC.Encycloped.Abs.Scal.Physc.SIt.Projectbl.MAk_Projectng;
import static java.lang.Math.max;

public class Al_Ofsetbl_D2_Drawbl_TMplat
	extends D2_Drawbl_TMplat_ConcrEt<Al_Ofsetbl_D2_Drawbl_TMplat_Projectn>
	implements Ofsetbl_D2_Drawbl_TMplat<Al_Ofsetbl_D2_Drawbl_TMplat_Projectn>
{
	public Ofsetbl_D2_Drawbl_TMplat[] List;
		@Override @Finishd(Is_Finishd=false)
		public int Get_LOc_Num()
		{
			int Num=0;
			for(Ofsetbl_D2_Drawbl_TMplat Item:List)
			{Num=max(Num,Item.Get_LOc_Num());}

			return Num;
		}
		@Override @Finishd(Is_Finishd=false)
		public void Get_Box(double[] Box,LOcg_Havr LOcg)
		{
			int
				X=(int)LOcg.Get_COrd(0,0),
				Y=(int)LOcg.Get_COrd(1,0);

			Box[0]=X;
			Box[1]=X;
			Box[2]=Y;
			Box[3]=Y;
		}
		/**Or-gate of List items Is_In.*/
		@Override @Finishd(Is_Finishd=false)
		public boolean Is_In(int X,int Y,
			TMplatd_Projectn<?,?,? extends Al_Ofsetbl_D2_Drawbl_TMplat_Projectn> Locg)
		{
			for(Ofsetbl_D2_Drawbl_TMplat Item:List)
			{
				if(Item.Is_In(X,Y,Locg))
				{return true;}
			}
			return false;
		}
		@Override @Finishd(Is_Finishd=false)
		public void Draw_Projectn(ScrEn ScrEn,Graphics2D Graphcs,
			TMplatd_Projectn<?,?,? extends Al_Ofsetbl_D2_Drawbl_TMplat_Projectn> Projectn,LOcg_Havr Locg,int Ofset)
		{
			Ofsetbl_D2_Drawbl_TMplat[] TMplatg=List;
			TMplatd_Projectn<?,?,? extends Ofsetbl_D2_Drawbl_TMplat_Projectn>[] Projectng=Projectn.Get_TMplat_Projectn().List;
			for(int IndX=0;
				IndX<Projectng.length;
				IndX+=1)
			{TMplatg[IndX].Draw_Projectn(ScrEn,Graphcs,Projectng[IndX],Locg,Ofset);}
		}

		@Override
		public void UpdAt_Projectn(ScrEn ScrEn,
			TMplatd_Projectn<?,?,? extends Al_Ofsetbl_D2_Drawbl_TMplat_Projectn> Projectn,int Tran)
		{
			Ofsetbl_D2_Drawbl_TMplat[] TMplatg=List;
			TMplatd_Projectn[] Projectng=Projectn.Get_TMplat_Projectn().List;
			for(int IndX=0;
				IndX<Projectng.length;
				IndX+=1)
			{TMplatg[IndX].UpdAt_Projectn(ScrEn,Projectng[IndX],Tran);}
		}
		@Override @Finishd(Is_Finishd=false)
		public void UpdAt_Projectn(ScrEn ScrEn,
			TMplatd_Projectn<?,?,? extends Al_Ofsetbl_D2_Drawbl_TMplat_Projectn> Projectn)
		{}

		@Override
		public Al_Ofsetbl_D2_Drawbl_TMplat_Projectn MAk_Projectn()
		{return new Al_Ofsetbl_D2_Drawbl_TMplat_Projectn<>(this);}

	public Al_Ofsetbl_D2_Drawbl_TMplat(Ofsetbl_D2_Drawbl_TMplat... List)
	{
		super(null);
		this.List=List;
	}

	class Al_Ofsetbl_D2_Drawbl_TMplat_Projectn<
		TMplat_Typ extends Al_Ofsetbl_D2_Drawbl_TMplat>
		extends Ofsetbl_D2_Drawbl_TMplat_Projectn<TMplat_Typ>
	{
		@Override @Finishd(Is_Finishd=true)
		public void Set_Projectd(TMplat_Typ TMplat)
		{
			super.Set_Projectd(TMplat);
			UpdAt_List();
		}
		public TMplatd_Projectn<?,?,? extends Ofsetbl_D2_Drawbl_TMplat_Projectn>[] List;
			public void UpdAt_List()
			{List=MAk_Projectng(Get_Projectd().List,TMplatd_Projectn.class);}

		public Al_Ofsetbl_D2_Drawbl_TMplat_Projectn(TMplat_Typ TMplat)
		{super(TMplat);}
		@Override
		public void Get_Bordr_Out_Box_StRt(double[] Box)
		{}
		@Override
		public void Get_Bordr_Out_Box(double[] Box)
		{}
	}
}