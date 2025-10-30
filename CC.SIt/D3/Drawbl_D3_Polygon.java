package DDDTutorial_Modd.D3;

import CC.COd.Finishd;
import CC.COd.Lin_DclAr;
import CC.COd.Neds_Ovrid;
import static CC.COd.Neds_Ovrid.*;

import CC.Encycloped.Abs.Scal.Gom.ShAp.D3_Polygon;
import CC.Encycloped.Abs.Scal.Physc.SIt.*;
import CC.Encycloped.Abs.Scal.Gom.LOcg_Havr;
import CC.Encycloped.Abs.Scal.Physc.Physc_SpAc;
import CC.Encycloped.Abs.Scal.Gom.Hyp_Vectr;
import CC.Encycloped.Abs.Scal.Physc.SIt.Polygon_Projectn.Polygon_Projectn_ConcrEt;
import CC.Encycloped.Abs.Scal.Physc.ScrEn;
import DDDTutorial_Modd.D3.Drawbl_D3_Polygon.D2_Polygon;
import CC.Encycloped.Abs.Scal.Physc.Lit.LIt_SOrc;
import java.awt.*;
import java.awt.geom.AffineTransform;
import java.awt.image.BufferedImageOp;
import java.util.ArrayList;
import java.util.List;
import static CC.List.BAs_ArA.ABC;
import static CC.Encycloped.Abs.Org.Comput.Bi.Wrd_GAt.Or;
import static CC.Math.Calculatr.ConfIn;
import static CC.Math.SIn.UnsIn;
import static DDDTutorial_Modd.D2.AWT_X.MAk_Polygon;
import static CC.Encycloped.Abs.Scal.Physc.Colr.Colr.MAk_Litng_Colr;
import static CC.Encycloped.Abs.Scal.Physc.SIt.Img.*;
import static CC.Encycloped.Abs.Scal.Gom.Gom.*;
import static DDDTutorial_Modd.Util.Cast;
import static java.lang.System.out;

public class Drawbl_D3_Polygon<Polygon_Typ extends D3_Polygon<Physc_SpAc,LOcg_Havr<Physc_SpAc>>>
	   extends Drawbl_Polygon<D2_Polygon,Polygon_Typ>
	   implements Flat<D2_Polygon>
{
	@Override @Neds_Ovrid(NEds=No) @Finishd(Is_Finishd=true)
	public final int Get_Dim_Num()
	{return 3;}

	@Finishd(Is_Finishd=true)
	private Polygon_Typ Polygon;
		@Override @Neds_Ovrid(NEds=No) @Finishd(Is_Finishd=true)
		public Polygon_Typ Get_Rapd_LOcg()
		{return Polygon;}
		@Override @Finishd(Is_Finishd=true)
		public void Set_Rapd_LOcg(Polygon_Typ Polygon)
		{
			if(Polygon==null)
			{throw new RuntimeException("Polygon=null");}

			this.Polygon=Polygon;
		}
	@Override @Finishd(Is_Finishd=true)
	public double Get_Distnc_To_LOc(double[] From,int IndX)
	{return Get_Rapd_LOcg().Get_Distnc_To_LOc(From,IndX);}
	@Lin_DclAr @Finishd(Is_Finishd=true)
	public void Set_Polygon(Polygon_Typ Polygon,Filr Filr,boolean Is_Visbl)
	{
		Set_Rapd_LOcg(Polygon);
		Set_Filr(Filr);
		Set_Is_Visbl(Is_Visbl);
	}

	private byte Latrl;
		@Override @Neds_Ovrid(NEds=No) @Finishd(Is_Finishd=true)
		public final byte Get_Latrl()
		{return Latrl;}
		@Override @Finishd(Is_Finishd=true)
		public void Set_Latrl(byte Latrl)
		{this.Latrl=Latrl;}
	@Override @Neds_Ovrid(NEds=No) @Finishd(Is_Finishd=true)
	public final Hyp_Vectr CoP_FAc_Norml()
	{return Get_Rapd_LOcg().CoP_FAc_Norml();}
	@Override @Finishd(Is_Finishd=false)
	public void UpdAt_FAc_Norml()
	{Get_Rapd_LOcg().UpdAt_FAc_Norml();}

	//<editor-fold desc="Litng">
//	@Lin_DclAr @Neds_Ovrid(NEds=No) @Finishd(Is_Finishd=false)
//	public void CalculAt_Litng(Physc_SpAc SpAc)
//	{
//		double Litng=CalculAt_Opositn(Get_Rapd_LOcg().CoP_FAc_Norml(),SpAc.Lit_Dr);
//			Set_Litng_RGB(
//				Gar_No_MOr1(Litng),
//				Gar_No_MOr1(Litng),
//				Gar_No_MOr1(Litng));
//	}
	@Lin_DclAr @Finishd(Is_Finishd=false)
	public void UpdAt_LItng(Physc_SpAc SpAc)
	{
		ClEr_Litng();
		LIt_SOrc.IluminAt(this,new double[3],
			(List<LIt_SOrc>)Cast(SpAc.Get_Physc_LMNt("Lit_Sorc")));
	}
	//</editor-fold>

	@Override @Neds_Ovrid(NEds=No) @Finishd(Is_Finishd=false)
	public void Draw_Projectn(ScrEn ScrEn,Graphics2D Graphcs,
							  D2_Polygon Projectn)
	{
		if(CalculAt_SimilariT(
			   ScrEn.VEw_Vectr,
			   CoP_FAc_Norml()
		   )<ScrEn.Dr_Rang)
		{
//			out.println(Get_Filr()+"(Drawbl_D3_Polygon)");
			List<BufferedImageOp> Opg=new ArrayList<>();
			Ad_Opg(Opg,Projectn);
			Projectn.Ad_Opg(Opg,Projectn);
			Drawbl_Atom.Draw_ShAp(ScrEn,Graphcs,
				Projectn.Get_AWT_ShAp(),Projectn,
				Get_Filr(),Opg);
		}
		else
		{
			ScrEn.Drawn-=1;
			ScrEn.Bak_FAc_Culd+=1;
//			out.println("Bak fAc cul");
		}
	}

	//<editor-fold desc="UpdAt">
	@Lin_DclAr @Finishd(Is_Finishd=false)
	public void UpdAt_Projectn(D2_Polygon Projectn)
	{
		double[] LOc=new double[3];
		for(int IndX=0;
				IndX<Get_LOc_Num();
				IndX+=1)
		{
			Get_LOc(IndX,LOc);
			Projectn.Set_LOc(IndX,LOc);
		}

		Projectn.UpdAt_Polygon();
	}
	@Lin_DclAr @Finishd(Is_Finishd=false)
	public void UpdAt_Drawbl_LS3_SAf(ScrEn ScrEn,
		D2_Polygon Projectn)
	{
		int Do_Draw=Project(ScrEn,Projectn);
		Projectn.Set_Do_Draw(Or.Int$Bool(Do_Draw,1)
//			&&(Is(Do_Draw,2))
		);
		Projectn.Do_Rvrs=Or.Int$Bool(Do_Draw,2);
		Projectn.UpdAt_Polygon();
		if(Get_Filr() instanceof Img_Clip Clip)
		{
			Set_Tran(Projectn.Tran,
				Clip.X,
				Clip.Y,
				Projectn.Get_AWT_ShAp());
		}
		Projectn.UpdAt_Box_();
	}
	@Override @Finishd(Is_Finishd=false)
	public void UpdAt_Projectn(
		ScrEn ScrEn,
		D2_Polygon Projectn)
	{
		UpdAt_Drawbl_LS3_SAf(ScrEn,Projectn);
		UpdAt_FAc_Norml();
		Projectn.Angl_To_POV=CalculAt_SimilariT(
			CoP_FAc_Norml(),
			CalculAt_Dr_BtwEn(ScrEn.LOc_Cach,Get_Avrg_LOc()));
		UpdAt_LItng(ScrEn.Get_SpAc());
		if(Projectn.Do_Draw()&&Projectn.Do_Rvrs)
		{Projectn.Clip(ScrEn);}
	}
	//</editor-fold>

	@Override @Finishd(Is_Finishd=false)
	public D2_Polygon MAk_Projectn()
	{
		int VrtX_Num=Get_LOc_Num();
		D2_Polygon ScrEn_Polygon=
			new D2_Polygon(this
//				,Get_SpAc().Drawbl_Atomg.size()
			);
		ScrEn_Polygon.UpdAt_New();

		return ScrEn_Polygon;
	}

	@Finishd(Is_Finishd=false)
	public Efect LItng_Op()
	{
		return (Projectn)->{return Litng(
			Get_LItng_R(),
			Get_LItng_G(),
			Get_LItng_B());};
	}
	@Finishd(Is_Finishd=false)
	public Efect ShEn_Op()
	{
		return (Projectn)->{
			return new Colr_Transitn_Op(
				MAk_Litng_Colr(
					Get_LItng_R(),
					Get_LItng_G(),
					Get_LItng_B()),
				UnsIn((((D2_Polygon)Projectn).Angl_To_POV*2)-1)
//					Unsin((Angl_To_POV*2)-1)*4
//					CalculAt_Opositn_Flor(Angl_To_POV)
			);};
	}

	@Finishd(Is_Finishd=false)
	public Drawbl_D3_Polygon()
	{}
	@Finishd(Is_Finishd=true)
	public Drawbl_D3_Polygon(Polygon_Typ Polygon,
		Object Filr_Sorc,boolean Is_Visbl)
	{super(Polygon,Filr_Sorc,Is_Visbl);}
		@Finishd(Is_Finishd=true)
		public Drawbl_D3_Polygon(Polygon_Typ Polygon,
			Object Filr_SOrc)
		{this(Polygon,Filr_SOrc,true);}

	public static class D2_Polygon
				  extends Polygon_Projectn_ConcrEt<Drawbl_D3_Polygon,LOcg_Havr<Physc_SpAc>>
				  implements   D3_Projectn		  <Drawbl_D3_Polygon>
	{
		@Override @Finishd(Is_Finishd=false)
		public void Set_Projectd(Drawbl_D3_Polygon Atom)
		{
			super.Set_Projectd(Atom);
			Set_AWT_ShAp(MAk_Polygon(Atom.Get_LOc_Num()));
		}
		public double Angl_To_POV;
			public AffineTransform Tran=new AffineTransform();
		public boolean
			Do_Rvrs=false,
			Is_Rvrs=false;

		@Finishd(Is_Finishd=false)
		public void Clip(
			double X_Bot,double X_Top,
			double Y_Bot,double Y_Top)
		{
			int VrtX_Num=Get_LOc_Num();
			double[] VrtX=new double[3];
			for(int IndX=0;
				IndX<VrtX_Num;
				IndX+=1)
			{
				Get_LOc(IndX,VrtX);
				if(VrtX[2]<0)
				{
					VrtX[0]=ConfIn(VrtX[0],X_Bot,X_Top);
					VrtX[1]=ConfIn(VrtX[1],Y_Bot,Y_Top);
				}
			}
		}
		@Finishd(Is_Finishd=false)
		public void Clip_(
			double X_Bot,double X_Top,
			double Y_Bot,double Y_Top)
		{
			int VrtX_Num=Get_LOc_Num();
			List<double[]> VrtX_List=new ArrayList<>();
			double[]
				Crnt=new double[3],
				NXt=new double[3];
			for(int IndX=0;
				IndX<VrtX_Num;
				IndX+=1)
			{
				Get_LOc(IndX,Crnt);
				Get_LOc((IndX+1)%VrtX_Num,NXt);
				if(Crnt[2]>=0)
				{VrtX_List.add(Crnt);}
				if(
					(Crnt[2]>=0&&NXt[2]<0)||
					(Crnt[2]<0&&NXt[2]>=0))
				{
					double t=Crnt[2]/(Crnt[2]-NXt[2]);
					double ix=Crnt[0]+t*(NXt[0]-Crnt[0]);
					double iy=Crnt[1]+t*(NXt[1]-Crnt[1]);
					VrtX_List.add(ABC(ix,iy,0));
				}
			}
			VrtX_Num=VrtX_List.size();
			Set_Polygon_VrtX_Num(VrtX_Num);
			Polygon Polygon=this.Get_AWT_ShAp();
			int[]
				X=Polygon.xpoints,
				Y=Polygon.ypoints;
			for(int IndX=0;
				IndX<VrtX_List.size();
				IndX+=1)
			{
				double[] VrtX=VrtX_List.get(IndX);
				X[IndX]=(int)VrtX[0];
				Y[IndX]=(int)VrtX[1];
			}
		}
		@Finishd(Is_Finishd=false)
		public void Clip(ScrEn ScrEn)
		{Clip(
			0,ScrEn.getWidth(),
			0,ScrEn.getHeight());
		}
		//<editor-fold desc="UpdAt">
		@Lin_DclAr @Finishd(Is_Finishd=false)
		public void UpdAt_Polygon()
		{
			;
			Polygon Polygon=this.Get_AWT_ShAp();
			Polygon.reset();
			double[] LOc=new double[3];
			int LNg=Get_LOc_Num();
			for(int IndX=0;
				IndX<LNg;
				IndX+=1)
			{
				Get_LOc(IndX,LOc);
				Polygon.xpoints[IndX]=(int)LOc[0];
				Polygon.ypoints[IndX]=(int)LOc[1];
				Polygon.npoints=LNg;
			}
		}
		@Lin_DclAr @Finishd(Is_Finishd=false)
		public void UpdAt_Polygon(
			int[] X,
			int[] Y)
		{
			Polygon Polygon=this.Get_AWT_ShAp();
			Polygon.reset();
			for(int IndX=0;
				IndX<X.length;
				IndX+=1)
			{
				Polygon.xpoints[IndX]=X[IndX];
				Polygon.ypoints[IndX]=Y[IndX];
				Polygon.npoints=X.length;
			}
		}
		//</editor-fold>
		@Finishd(Is_Finishd=false)
		public void Rvrs()
		{
			out.println("Rvrs");

			Polygon Polygon=this.Get_AWT_ShAp();
			int[]
				X=Polygon.xpoints,
				Y=Polygon.ypoints;
			int Num=Get_LOc_Num();
			for(int i=0;
				i<Num/2;
				i+=1)
			{
				int j=Num-1-i;

				int tempX=X[i];
				int tempY=Y[i];

				X[i]=X[j];
				Y[i]=Y[j];

				X[j]=tempX;
				Y[j]=tempY;
			}
			Is_Rvrs=!Is_Rvrs;
		}

		@Override @Finishd(Is_Finishd=false)
		public void UpdAt_New()
		{super.UpdAt_New();}

		@Finishd(Is_Finishd=false)
		public D2_Polygon(Drawbl_D3_Polygon Atom,
			int N)
		{super(Atom);}
			@Finishd(Is_Finishd=false)
			public D2_Polygon(Drawbl_D3_Polygon Atom)
			{this(Atom,-1);}
		@Finishd(Is_Finishd=false)
		public D2_Polygon CoP()
		{
			Polygon Polygon=this.Get_AWT_ShAp();
			int N=Polygon.npoints;
			D2_Polygon CoP=new D2_Polygon(Get_Projectd(),
				N);
			CoP.Get_AWT_ShAp().xpoints=new int[N];
			CoP.Get_AWT_ShAp().ypoints=new int[N];
			CoP.UpdAt_Polygon(
				Polygon.xpoints,
				Polygon.ypoints);

			return CoP;
		}
	}
}