import java.io.*;
public class Song{   
    static double k,_$ni,$ni,sa,_re,re,_ga,ga,ma,ma_,pa,_dha,dha,_ni,ni,sa$,_re$,re$,_ga$,ga$,ma$,all[];
    public Song(double s){
        all=new double[0];
        k=Math.pow(2,(1/12.0));
        sa=s;
        _re=sa*k;
        re=_re*k;
        _ga=re*k;
        ga=_ga*k;
        ma=ga*k;
        ma_=ma*k;
        pa=ma_*k;
        _dha=pa*k;
        dha=_dha*k;
        _ni=dha*k;
        ni=_ni*k;
        sa$=ni*k;
        _re$=sa$*k;
        re$=_re$*k;
        _ga$=re$*k;
        ga$=_ga$*k;
        ma$=ga$*k;
        $ni=sa/k;
        _$ni=$ni/k;
    }

    private static double[] concat(double[] array1,double[] array2) {
        int aLen = array1.length;
        int bLen = array2.length;
        double[] result = new double[aLen + bLen];
        System.arraycopy(array1, 0, result, 0, aLen);
        System.arraycopy(array2, 0, result, aLen, bLen);
        return result;
    }

    private static void note(double hz, double duration) {
        int n = (int) (StdAudio.SAMPLE_RATE * duration);
        double[] a = new double[n+1];
        double[] r={1,3,3,1.6,1.4,0.31,0.4,0.5,0.4,0.3,0.1,0.01};//custom waveform
        double sum=0;
        for(int i=0;i<r.length;i++) sum+=r[i];
        for (int i = 0; i <= n; i++){
            double s=0;
            for(int j=0;j<r.length;j++) s+=r[j]*Math.sin((j+1) * Math.PI * i * hz / StdAudio.SAMPLE_RATE);
            a[i] = s/sum;
        }
        all=concat(all,a);
        StdAudio.play(a);//comment to not play sound(only save)
    }

    private static void play(double[] a,double duration){
        double d=duration;
        boolean f=false,t=false,td=false;
        for(int i=0;i<a.length;i++)
            if(a[i]==-1)
                if(!f){
                    d=d/2;
                    f=true;
                }
                else{
                    d=2*d;
                    f=false;
                }
            else if(a[i]==-0.1)
                if(!t){
                    d=d/3;
                    t=td=true;
                }
                else {
                    d=d*3/2;
                    t=false;
                }
            else if(a[i]<0)
                for(int j=1;j<=(int)Math.abs(a[i])-1;j++) note(a[i-1],d);
            else{
                note(a[i],d);
                if(td){   
                    td=false;
                    d=d*2;
                }
            }
    }

    static void AgniBina()
    {
        Song s=new Song(233.081880759044958);
        double tempo=60.0/140;
        double _1[]={sa,sa,re,re,pa,-1,ma,_ga,-1,_ga,re,sa,sa,re,_ga,re,_ga,sa,re,sa,$ni,$ni,sa,sa};
        double _2[]={ma,pa,-5,ma,-1,pa,_ni,-1,_ni,_ni,dha,dha,pa,dha,ma,pa,dha,-1,ma,pa,dha,pa,ma,_ga,-1,re};
        double _3[]={ni,-6,sa$,-5,ni,sa$,sa$,-1,sa$,re$,-1,sa$,sa$,_ni,dha,pa,dha,ma,pa,dha,-1,ma,pa,dha,pa,ma,_ga,-1,_ga};
        double _4[]={sa$,re$,-4,_ga$,-4,ma$,re$,re$,sa$,pa,-1,pa,_ni,-1,pa,pa,-1,ma,pa,dha,pa,ma,_ga,-1,re};
        double _5[]={sa,ga,ga,ma,ma,-1,ga,ma,-1,pa,ma,_ga,re,_ga,re,sa,-3,_ni,dha,-1,pa,ma,-1,ga,ma,ma,pa,-7,-1,pa,dha,-1,pa,pa,ma,ga,ma,ma,-1,ma,pa,-1,ma,ma,_ga,re,sa,sa};
        double _6[]={sa$,sa$,re$,-3,_ga$,-4,ma$,re$,re$,sa$,pa,-1,pa,_ni,-1,pa,pa,-1,ma,pa,dha,pa,ma,_ga,-1,re};
        play(_1,tempo);
        play(_2,tempo);
        play(_1,tempo);
        play(_3,tempo);
        play(_3,tempo);
        play(_4,tempo);
        play(_1,tempo);
        play(_5,tempo);
        play(_5,tempo);
        play(_3,tempo);
        play(_3,tempo);
        play(_6,tempo);
        play(_1,tempo);
        //StdAudio.save("AgniBina2.wav",all);//uncomment to save
    }

    static void AmarMukti() throws FileNotFoundException
    {
        Song s=new Song(233.081880759044958);
        double tempo=60.0/140;
        double _1[]={-1,pa,dha,-1,-0.1,dha,pa,-0.1,pa,ma,ma,re,re,sa,-1,sa,ma,-1,ma,-1,ma,ga,pa,ma_,-1,pa,pa};
        double _2[]={pa,sa$,sa$,-1,dha,ni,-1,ni,-1,dha,pa,-1,pa};
        double _3[]={sa,-3,re,-5,ga,re,ga,-3,ma,ma,pa,dha,-1,ma,pa,-1,pa,-1,ma,ga,-1,ma,ma,sa$,sa$,-1,dha,ni,-1,ni,-1,dha,pa,-1,pa};
        double _4[]={pa,dha,pa,-1,pa,ni,-1,dha,ni,ni,sa$,-4,ni,-1,re$,sa$,-1,sa$,sa$,-1,ni,sa$,-1,dha,sa$,dha,-1,ni,re$,-1,re$,sa$,sa$,ni,-1,ni,sa$,-1,dha,pa,pa};
        double _5[]={-1,sa$,ga$,-1,ga$,ga$,re$,re$,sa$,ni,-1,ni,re$,-1,sa$,sa$,dha,dha,pa,pa,sa,ma,ma,-1,ma,ga,pa,ma_,-1,pa,-3,sa$,sa$,-1,dha,ni,-1,ni,-1,dha,pa,-1,pa};
        double _6[]={sa,-3,re,-5,-1,ga,re,-1,ga,ma,ma,pa,pa,ma_,pa,-1,ma_,dha,-1,-0.1,dha,pa,-0.1,pa,ma,ma,ga$,-7,-1,ga$,ma$,-1,ma$,re$,re$,sa$,sa$,-1,sa,ma,-1,ma,-3,ga,ma,ma};
        double _7[]={pa,dha,pa,ni,dha,ni,ni,sa$,-4,ni,sa$,-4,dha,sa$,-3,re$,sa$,sa$,ni,-1,ni,sa$,-1,sa$,dha,pa};
        double _8[]={-1,sa$,ga$,-1,ga$,ga$,re$,re$,sa$,ni,-1,sa$,ga$,-1,ga$,re$,re$,sa$,sa$,sa,ma,ma,-1,ma,ga,pa,ma_,-1,pa,-3,sa$,sa$,-1,dha,ni,-1,ni,-1,dha,pa,-1,pa};
        play(_1,tempo);
        play(_2,tempo);
        play(_1,tempo);
        play(_3,tempo);
        play(_1,tempo);
        play(_4,tempo);
        play(_4,tempo);
        play(_5,tempo);
        play(_1,tempo);
        play(_2,tempo);
        play(_6,tempo);
        play(_6,tempo);
        play(_7,tempo);
        play(_7,tempo);
        play(_8,tempo);
        play(_1,tempo);
        play(_2,tempo);
        play(_1,tempo);

        //StdAudio.save("AmarMukti.wav",all);//uncomment to save

    }

    
}

