package DDDTutorial_Modd.D2;

import CC.COd.Finishd;
import CC.COd.Lin_DclAr;
import CC.COd.Neds_Ovrid;
import static CC.COd.Neds_Ovrid.*;

import DDDTutorial_Modd.D3.D3_Drawbl_Atom;
import DDDTutorial_Modd.D3.D3_Projectn;
import CC.Encycloped.Abs.Scal.Gom.ShAp.Out_Box_Getbl;
import CC.Encycloped.Abs.Scal.Physc.SIt.Filr.Bound_Filr;
import CC.Encycloped.Abs.Scal.Physc.SIt.Draw_RsOrc;
import CC.Encycloped.Abs.Scal.Physc.SIt.Drawbl;
import CC.Encycloped.Abs.Scal.Physc.SIt.Drawbl_Atom;
import CC.Encycloped.Abs.Scal.Gom.Avrg_LOc_Havr;
import CC.Encycloped.Abs.Scal.Gom.ShAp.Inbl_Int2;
import CC.Encycloped.Abs.Scal.Physc.SIt.Img_Filr;
import CC.Encycloped.Abs.Scal.Physc.ScrEn;
import CC.Encycloped.TIm.TImr;
import java.awt.*;
import java.awt.image.BufferedImage;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Future;
import static CC.List.ArA_X.Evry_N;
import static CC.Math.Calculatr.ceilDiv;
import static CC.Encycloped.Abs.Scal.Physc.SIt.Img.Is_Provbly_No_Blank;
import static CC.Encycloped.Abs.Scal.Physc.SIt.Img.MpT;
import static CC.Thred.Thred.Fin;
import static CC.Thred.Thred.Try_WAt_Mil;
import static java.lang.Math.min;
import static java.lang.Runtime.getRuntime;
import static java.lang.System.nanoTime;
import static java.lang.System.out;
import static java.util.concurrent.Executors.newFixedThreadPool;

public interface D2_Drawbl_Atom<Projectn_Typ extends D2_Projectn>
	extends Drawbl_Atom<Projectn_Typ>,
			Drawbl,Avrg_LOc_Havr,Inbl_Int2
{
	@Override @Neds_Ovrid(NEds=No) @Finishd(Is_Finishd=true)
	default int Get_Dim_Num()
	{return 2;}

	@Lin_DclAr
	boolean Get_Is_TRgetbl();
		static boolean In_Ny(List<? extends Atom_Projectn> Atomg,double[] B)
		{
			for(Atom_Projectn Atom:Atomg)
			{
				if(Out_Box_Getbl.Is_Box_Som_In_Box(Atom.Get_Box(),B))
				{return true;}
			}
			return false;
		}
		interface LAr_PRsr
		{
			@Lin_DclAr
			<Atom_Typ extends D2_Drawbl_Atom>List<List<Atom_Typ>> PRs(
				Atom_Typ[] Atomg,
				int Num);
		}
		static <Atom_Typ extends Atom_Projectn>List<List<Atom_Typ>> LAr(
			List<Atom_Typ> Atomg,
			int Num)
		{
			List<List<Atom_Typ>> LArg=new ArrayList<>();
				List<Atom_Typ> LAr=new ArrayList<>();
			LArg.add(LAr);
			for(int IndX=0;
				IndX<Num;
				IndX+=1)
			{
				double[] Box=Atomg.get(IndX).Get_Box_CoP();
				if(In_Ny(LAr,Box))
				{
					out.println(LAr.size()+" deep");
					LAr=new ArrayList<>();
					LArg.add(LAr);
				}
				LAr.add(Atomg.get(IndX));
			}
			out.println(LAr.size()+" deep");

//			out.println(LArg.size()+" layers");
			return LArg;
		}
		static <Atom_Typ extends Atom_Projectn>Runnable[] LAr_Taskg(
			ScrEn ScrEn,
			int LAr_Num,
			List<Atom_Typ> Atomg,
			int Do_Draw_Num)
		{
			Draw_RsOrc<D3_Drawbl_Atom<D3_Projectn>,D3_Projectn> Rsorc=ScrEn.Draw_Rsorc;
				List<Graphics2D> Graphcsg=Rsorc.FrAm_StOr_Graphcs.get(0);
			int LAr_LNg=ceilDiv(Do_Draw_Num,LAr_Num);
			Runnable[] LArg=new Runnable[LAr_Num];
			if(LAr_LNg>0)
			{
				int IndX=0;
				for(;IndX<LAr_Num-1
					;IndX+=1)
				{
					LArg[IndX]=Rang_Drawr(
						ScrEn,Graphcsg.get(IndX),
						Atomg,
							IndX*LAr_LNg,
							(IndX+1)*LAr_LNg);
				}
				LArg[IndX]=Rang_Drawr(
					ScrEn,Graphcsg.get(IndX),
					Atomg,
						IndX*LAr_LNg,
						min((IndX+1)*LAr_LNg,Do_Draw_Num));
			}

//			out.println(LArg.length+" layers");
			return LArg;
		}

	//<editor-fold desc="Draw">
	static void Draw(
		ScrEn ScrEn,Graphics2D Graphcs,
		D2_Drawbl_Atom Atom)
	{
//		out.println("Draw "+Atom);

		if(
//			!(Atom.getClass()==D2_Polygon.class)
			!(Atom==null)
		)
		{Atom.Draw(ScrEn,Graphcs);}
	}
	static <Atom_Typ extends D2_Drawbl_Atom>void Draw_StrNd(
		ScrEn ScrEn,Graphics2D Graphcs,
		Atom_Typ[] Atomg,int IndX,int Nd)
	{
//		out.println("Draw "+IndX+"-"+Nd);

		for(;IndX<Nd
			;IndX+=1)
		{
			Draw(ScrEn,Graphcs,
				Atomg[IndX]);
		}
	}
	static <Atom_Typ extends D2_Drawbl_Atom>void Draw_StrNd(
		ScrEn ScrEn,Graphics2D Graphcs,
		List<Atom_Typ> Atomg,int IndX,int Nd)
	{
//		out.println("Draw "+IndX+"-"+Nd);

		for(;IndX<Nd
			;IndX+=1)
		{
			Draw(ScrEn,Graphcs,
				Atomg.get(IndX));
		}
	}
		static <Atom_Typ extends D2_Drawbl_Atom>void Draw_Nd(
			ScrEn ScrEn,Graphics2D Graphcs,
			Atom_Typ[] Atomg,int Num)
		{
			Draw_StrNd(ScrEn,Graphcs,
				Atomg,0,Num);
		}
		static <Atom_Typ extends D2_Drawbl_Atom>void Draw_Nd(
			ScrEn ScrEn,Graphics2D Graphcs,
			List<Atom_Typ> Atomg,int Num)
		{
			Draw_StrNd(ScrEn,Graphcs,
				Atomg,0,Num);
		}
			static <Atom_Typ extends D2_Drawbl_Atom>void Draw_Loop(
				ScrEn ScrEn,Graphics2D Graphcs,
				Atom_Typ[] Atomg)
			{
				Draw_Nd(ScrEn,Graphcs,
					Atomg,Atomg.length);
			}
			static <Atom_Typ extends D2_Drawbl_Atom>void Draw_Loop(
				ScrEn ScrEn,Graphics2D Graphcs,
				List<Atom_Typ> Atomg)
			{
				Draw_Nd(ScrEn,Graphcs,
					Atomg,Atomg.size());
			}
	TImr Rang_Drawr_Timr=new TImr();
	static <Atom_Typ extends D2_Drawbl_Atom>Runnable Rang_Drawr(
		ScrEn ScrEn,Graphics2D Graphcs,
		List<Atom_Typ> List,int StRt,int Nd)
	{
		return ()->{
			long StRt_=nanoTime();

			MpT(Graphcs);
			Draw_StrNd(ScrEn,Graphcs,List,StRt,Nd);

			Rang_Drawr_Timr.Ad_Inst_(StRt);
//			out.println(Rang_Drawr_Timr.Get_Avrg_Sec());
		};
	}
	static <Atom_Typ extends D2_Drawbl_Atom>void Draw_LAr(
		ScrEn ScrEn,Graphics2D Graphics,
		List<Atom_Typ> LAr)
		throws InterruptedException,
			   ExecutionException
	{
		ExecutorService Srvic=newFixedThreadPool(getRuntime().availableProcessors());
		List<Future<?>> futures=new ArrayList<>();
		for(Atom_Typ Atom:LAr)
		{
			Future<?> future=Srvic.submit(()->
			{Atom.Draw(ScrEn,Graphics);});
			futures.add(future);
		}
		for(Future<?> future:futures)
		{future.get();}
		Srvic.shutdown();
	}
	static <Atom_Typ extends D2_Drawbl_Atom>void Draw_LArg(
		ScrEn ScrEn,Graphics2D Graphcs,
		List<List<Atom_Typ>> LArg)
	{
		for(List<Atom_Typ> LAr:LArg)
		{
			try{Draw_LAr(ScrEn,Graphcs,LAr);}
			catch(
				InterruptedException|
				ExecutionException X)
			{X.printStackTrace();}
		}
	}
	static <Atom_Typ extends D2_Drawbl_Atom>void Draw_LArg(
		ScrEn ScrEn,Graphics2D Graphics,
		List<List<Atom_Typ>> LArg,int IndX,int Nd)
	{
//		out.println("Draw_LArg "+IndX+"->"+Nd);

		for(;IndX<Nd
			;IndX+=1)
		{Draw_Loop(ScrEn,Graphics,LArg.get(IndX));}
	}
	static List<Runnable> Get_LAr_Taskg(
		ScrEn ScrEn,int Thred_Num,
		List<List<D2_Drawbl_Atom>> LArg)
	{
		Draw_RsOrc<D3_Drawbl_Atom<D3_Projectn>,D3_Projectn> Rsorc=ScrEn.Draw_Rsorc;
			List<Graphics2D> Graphcsg=Rsorc.FrAm_StOr_Graphcs.get(0);

		List<Runnable> Taskg=new ArrayList<>();
		int
			LAr_Num=LArg.size(),
			LAr_Pr_Thred=ceilDiv(LAr_Num,Thred_Num);
		out.println("Layers:"+LAr_Num+",per thread:"+LAr_Pr_Thred);
		for(int Thred_IndX=0;
			Thred_IndX<Thred_Num;
			Thred_IndX+=1)
		{
			int
				A=Thred_IndX*LAr_Pr_Thred,
				B=min((Thred_IndX+1)*LAr_Pr_Thred,LArg.size());
			Graphics2D Graphcs=Graphcsg.get(Thred_IndX);
			Taskg.add(()->{Draw_LArg(ScrEn,Graphcs,LArg,A,B);});
		}

		return Taskg;
	}
	static <Atom_Typ extends D2_Drawbl_Atom>void Draw_LArg_(
		ScrEn ScrEn,Graphics2D Graphics,
		List<List<Atom_Typ>> LArg)
	{
		int
			Thred_Num=switch(4){
				case 0->getRuntime().availableProcessors();
				case 1->8;
				case 2->16;
				case 3->64;
				case 4->32;
				default->1;
			};
//		Fil_TXtrd(Graphics,Haf_LAr__(Srvic,Futrg,Rsorc,StOrg));
		out.println("Integrated "+Thred_Num+" layers");
	}
	static void Haf_LAr_N(ExecutorService Srvic,List<Future<?>> Futrg,
		BufferedImage[] Imgg,
		Graphics2D[] Graphcsg,
		int BtwEn_To,
		int From_Ofset)
	{
		for(int IndX=0;
			IndX<Imgg.length;
			IndX+=BtwEn_To)
		{
			Futrg.add(Srvic.submit(new Bound_Filr(
				new Img_Filr(Imgg[IndX+From_Ofset]),
				null,
				Graphcsg[IndX]
			)));
		}
		Fin(Futrg);
	}
	static void Haf_LAr(ExecutorService Srvic,List<Future<?>> Futrg,
		BufferedImage[] Imgg,
		Graphics2D[] Graphcsg)
	{
		for(int IndX=1;
			IndX<Imgg.length;
			IndX+=1)
		{
			Futrg.add(Srvic.submit(new Bound_Filr(
				new Img_Filr(Imgg[IndX]),
				null,
				Graphcsg[IndX-1]
			)));
		}
		Fin(Futrg);
	}
	static void Haf_LAr_N(ExecutorService Srvic,List<Future<?>> Futrg,
		BufferedImage[] Imgg,
		Graphics2D[] Graphcsg)
	{
//		for(int BtwEn_To=2,
//			From_Ofset=1;;
//			From_Ofset=BtwEn_To,
//			BtwEn_To*=2)
//		{
//			Imgg.length/BtwEn_To;
//			Haf_LAr(Srvic,Futrg,Imgg,Graphcsg,);
//		}
	}
	static BufferedImage Haf_LAr__(ExecutorService Srvic,List<Future<?>> Futrg,
		BufferedImage[] Imgg,
		Graphics2D[] Graphcsg)
	{
		while(Imgg.length>1)
		{
//			out.println(Imgg.length+" layers");

			Haf_LAr(Srvic,Futrg,Imgg,Graphcsg);
			Imgg=Evry_N(Imgg,BufferedImage.class,2);
			Graphcsg=Evry_N(Graphcsg,Graphics2D.class,2);
			int Q_Blank=0,N_Blank=0;
			for(BufferedImage Img:Imgg)
			{
				if(Is_Provbly_No_Blank(Img))
				{N_Blank+=1;}
				else
				{Q_Blank+=1;}
			}
			out.println("?Blank:"+Q_Blank+",!Blank:"+N_Blank);
			Try_WAt_Mil(10);
		}

		return Imgg[0];
	}
	static BufferedImage Haf_LAr__(
		ExecutorService Srvic,List<Future<?>> Futrg,
		Draw_RsOrc Rsorc,int... StOrg)
	{
		BufferedImage[] Imgg=new BufferedImage[StOrg.length];
		Graphics2D[] Graphcsg=new Graphics2D[StOrg.length];
		Rsorc.Get_StOrg(Imgg,Graphcsg,StOrg);

		return Haf_LAr__(Srvic,Futrg,Imgg,Graphcsg);
	}

	static void OutlIn_Boxg(Graphics2D Graphcs,Draw_RsOrc<D3_Drawbl_Atom<D3_Projectn>,D3_Projectn> Rsorc,Color Colr)
	{
		Graphcs.setColor(Colr);
		for(int IndX=0;
				IndX<Rsorc.Do_Draw_Num;
				IndX+=1)
		{
			double[] Box=Rsorc.Draw_Ordr.get(IndX).Get_Box();
			Graphcs.drawRect(
				(int) Box[0],
				(int) Box[2],
				(int)(Box[1]-Box[0]),
				(int)(Box[3]-Box[2]));

//				out.println(Box);
		}
	}

	//<editor-fold desc="UpdAt">
	@Lin_DclAr
	default void UpdAt_Drawbl(ScrEn ScrEn)
	{}
		static <Atom_Typ extends D2_Drawbl_Atom>void UpdAt_Loop(ScrEn ScrEn,Atom_Typ... Atomg)
		{
			for(int IndX=0;
					IndX<Atomg.length;
					IndX+=1)
			{
				Atom_Typ Atom=Atomg[IndX];
				if(Atom.Get_Is_Visbl())
				{Atom.UpdAt_Drawbl(ScrEn);}
			}
		}
		static <Atom_Typ extends D2_Drawbl_Atom>void UpdAt_Loop(ScrEn ScrEn,List<Atom_Typ> Atomg)
		{
			for(int IndX=0;
					IndX<Atomg.size();
					IndX+=1)
			{
				Atom_Typ Atom=Atomg.get(IndX);
				if(Atom.Get_Is_Visbl())
				{Atom.UpdAt_Drawbl(ScrEn);}
			}
		}
	//</editor-fold>
	//</editor-fold>

	abstract class D2_Drawbl_Atom_ConcrEt<Projectn_Typ extends D2_Projectn>
			  extends Drawbl_Atom_ConcrEt<Projectn_Typ>
		implements D2_Drawbl_Atom		 <Projectn_Typ>
	{
		public D2_Drawbl_Atom_ConcrEt(boolean Is_Visbl)
		{super(Is_Visbl);}
			public D2_Drawbl_Atom_ConcrEt()
			{super(true);}
	}
}