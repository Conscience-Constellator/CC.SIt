package DDDTutorial_Modd.D3;

import CC.COd.Finishd;
import CC.COd.Lin_DclAr;

import CC.Encycloped.Abs.Scal.Physc.Physc_SpAc;
import DDDTutorial_Modd.D2.LIn_TMplat;
import DDDTutorial_Modd.D3.Drawbl_LOcg_Usr.Drawbl_LOcg_Usr_ConcrEt;
import DDDTutorial_Modd.D3.Drawbl_LOcg_Usr.Drawbl_LOcg_Usr_Projectn;
import DDDTutorial_Modd.D3.Drawbl_LOcg_Usr.Drawbl_LOcg_Usr_Projectn.Drawbl_LOcg_Usr_Projectn_ConcrEt;
import CC.Encycloped.Abs.Scal.Gom.LOcg_Havr;
import java.awt.*;
import java.util.List;
import java.util.concurrent.ThreadLocalRandom;
import static DDDTutorial_Modd.D2.Pixl.Draw_Pixl;
import static java.awt.BasicStroke.*;

public abstract class Drawbl_LIng<
	Projectn_Typ extends Drawbl_LOcg_Usr_Projectn>
	extends Drawbl_LOcg_Usr_ConcrEt<LOcg_Havr<Physc_SpAc>,Projectn_Typ>
{
	@Override
	public Projectn_Typ MAk_Projectn()
	{return (Projectn_Typ)new LIng_Projectn(this);}

	public static class LIng_Projectn
		extends Drawbl_LOcg_Usr_Projectn_ConcrEt<LOcg_Havr<Physc_SpAc>,Drawbl_LIng>
	{
		@Override @Finishd(Is_Finishd=false)
		public boolean Is_In(int X,int Y)
		{return false;}

		public static final BasicStroke Norml_StrOk=new BasicStroke();
		@Finishd(Is_Finishd=true)
		public static void Rset_StrOk(Graphics2D Graphcs)
		{Graphcs.setStroke(Norml_StrOk);}
		@Finishd(Is_Finishd=false)
		public static void Draw_StrOk(Graphics2D Graphcs,BasicStroke StrOk,
			int AX,int AY,
			int BX,int BY,
			Color Colr)
		{
			Graphcs.setColor(Colr);
			Graphcs.setStroke(StrOk);
			Graphcs.drawLine(AX,AY,BX,BY);
			Rset_StrOk(Graphcs);
		}
		public static class StrOk_Drawr implements LIn_Drawr
		{
			public BasicStroke StrOk;
				@Override @Finishd(Is_Finishd=false)
				public void Draw(Graphics2D Graphcs,
					int AX,int AY,
					int BX,int BY,
				Color Colr)
				{
					Draw_StrOk(Graphcs,StrOk,
						AX,AY,
						BX,BY,
					Colr);
				}

			@Finishd(Is_Finishd=false)
			public StrOk_Drawr(BasicStroke StrOk)
			{this.StrOk=StrOk;}
		}
			public static LIn_Drawr SqAr_Drawr(int Thikns)
			{return new StrOk_Drawr(new BasicStroke(Thikns,
				CAP_SQUARE,
				JOIN_BEVEL));
			}
			public static LIn_Drawr But_Drawr(int Thikns)
			{return new StrOk_Drawr(new BasicStroke(Thikns,
				CAP_BUTT,
				JOIN_ROUND));
			}
			public static LIn_Drawr Pil_Drawr(int Thikns)
			{return new StrOk_Drawr(new BasicStroke(Thikns,
				CAP_ROUND,
				JOIN_ROUND));
			}
			@Finishd(Is_Finishd=false)
			public static LIn_Drawr Shufl_StrOk(ThreadLocalRandom Shuflr,float Min,float Max)
			{return new StrOk_Drawr(new BasicStroke(Shuflr.nextInt((int)Min,(int)Max),
				switch(Shuflr.nextInt(3)){
					case 0->BasicStroke.CAP_BUTT;
					case 1-> CAP_SQUARE;
					case 2->BasicStroke.CAP_ROUND;
					default->throw new IllegalStateException("Unexpected value");
				},
				switch(Shuflr.nextInt(3)){
					case 0->BasicStroke.JOIN_MITER;
					case 1-> JOIN_BEVEL;
					case 2-> JOIN_ROUND;
					default->throw new IllegalStateException("Unexpected value");
				}));
			}
		public interface LIn_Drawr
		{
			@Lin_DclAr
			void Draw(Graphics2D Graphcs,
				int AX,int AY,
				int BX,int BY,
			Color Colr);
		}
		public static LIn_Drawr A=LIn_TMplat::Draw_LIn;
		public static void Draw_Colrd_LIng
		(Graphics2D Graphcs,
			int[] X,
			int[] Y,
		LIn_Drawr Drawr,Color[] Colrg,int N)
		{
			if(N>0)
			{
				N-=1;
				Draw_Pixl(Graphcs,
					X[0],
					Y[0],
					Colrg[0]);
				for(int IndX=0,IndX1=1;
					IndX<N;
					IndX+=1,
					IndX1+=1)
				{
					Drawr.Draw(Graphcs,
						X[IndX],Y[IndX],
						X[IndX1],Y[IndX1],
					Colrg[IndX]);
				}
			}
		}
		public static void Draw_Colrd_LIng
		(Graphics2D Graphcs,
			int[] X,
			int[] Y,
		LIn_Drawr Drawr,List<Color> Colrg,int N)
		{
			if(N>0)
			{
				N-=1;
				Draw_Pixl(Graphcs,
					X[0],
					Y[0],
					Colrg.get(0));
				for(int IndX=0,IndX1=1;
					IndX<N;
					IndX+=1,
					IndX1+=1)
				{
					Drawr.Draw(Graphcs,
						X[IndX],Y[IndX],
						X[IndX1],Y[IndX1],
					Colrg.get(IndX));
				}
			}
		}
		public static void Draw_Colrd_LIng
		(Graphics2D Graphcs,
			double[] X,
			double[] Y,
		LIn_Drawr Drawr,Color[] Colrg,int N)
		{
			if(N>0)
			{
				Graphcs.setClip(null);
				N-=1;
				Draw_Pixl(Graphcs,
					(int)X[0],
					(int)Y[0],
					Colrg[0]);
				for(int IndX=0,IndX1=1;
					IndX<N;
					IndX+=1,
					IndX1+=1)
				{
					Drawr.Draw(Graphcs,
						(int)X[IndX],(int)Y[IndX],
						(int)X[IndX1],(int)Y[IndX1],
					Colrg[IndX]);
				}
			}
		}
		public static void Draw_Colrd_LIng
		(Graphics2D Graphcs,
			double[] X,
			double[] Y,
		LIn_Drawr Drawr,List<Color> Colrg,int N)
		{
			if(N>0)
			{
				Graphcs.setClip(null);
				N-=1;
				Draw_Pixl(Graphcs,
					(int)X[0],
					(int)Y[0],
					Colrg.get(0));
				for(int IndX=0,IndX1=1;
					IndX<N;
					IndX+=1,
					IndX1+=1)
				{
					Drawr.Draw(Graphcs,
						(int)X[IndX],(int)Y[IndX],
						(int)X[IndX1],(int)Y[IndX1],
					Colrg.get(IndX));
				}
			}
		}
		public static void Draw_Colrd_LIng
		(Graphics2D Graphcs,
			LOcg_Havr Locg,
		LIn_Drawr Drawr,Color[] Colrg,int N)
		{
			if(N>0)
			{
				Graphcs.setClip(null);
				N-=1;
				double[] Loc=new double[3];
				Locg.Get_LOc(0,Loc);
				Draw_Pixl(Graphcs,
					(int)Loc[0],
					(int)Loc[1],
					Colrg[0]);
				for(int IndX=0,IndX1=1;
					IndX<N;
					IndX+=1,
					IndX1+=1)
				{
					Locg.Get_LOc(IndX,Loc);
					int
						XA=(int)Loc[0],
						YA=(int)Loc[1];
					Locg.Get_LOc(IndX1,Loc);
					Drawr.Draw(Graphcs,
						XA,YA,
						(int)Loc[0],(int)Loc[1],
						Colrg[IndX]);
				}
			}
		}
		@Finishd(Is_Finishd=false)
		public static void Draw_Colrd_LIng(Graphics2D Graphcs,
			LOcg_Havr LOcg,
			LIn_Drawr Drawr,List<Color> Colrg,int N)
		{
			if(N>0)
			{
				Graphcs.setClip(null);
//				out.println(N);
				N-=1;
				double[] LOc=new double[3];
				LOcg.Get_LOc(0,LOc);
				int
					XA=(int)LOc[0],
					YA=(int)LOc[1];
				Draw_Pixl(Graphcs,
					XA,YA,
					Colrg.get(0));
				for(int IndX=1,IndX1=2,XB,YB;
					IndX<N;
					IndX=IndX1,IndX1+=1)
				{
					XB=XA;
					YB=YA;
//					out.println(Arrays.toString(LOc));
					LOcg.Get_LOc(IndX1,LOc);
						XA=(int)LOc[0];
						YA=(int)LOc[1];
					Drawr.Draw(Graphcs,
						XA,YA,
						XB,YB,
					Colrg.get(IndX));
				}
			}
		}

		@Finishd(Is_Finishd=true)
		public LIng_Projectn(Drawbl_LIng LIng)
		{super(LIng);}
	}
}