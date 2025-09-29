import java.io.*;
import javax.sound.sampled.*;
public final class StdAudio 
{
    public static final int SAMPLE_RATE=44100;
    private static final int BYTES_PER_SAMPLE=2,BITS_PER_SAMPLE=16,MAX_16_BIT=32768,SAMPLE_BUFFER_SIZE=4096,MONO=1;      
    private static final boolean LITTLE_ENDIAN=false,BIG_ENDIAN=true,SIGNED=true;
    private static SourceDataLine line;   // to play the sound
    private static byte[] buffer;         // our internal buffer
    private static int bufferSize=0;    // number of samples currently in internal buffer
    private StdAudio(){}

    static {
        init();
    }

    private static void init() {
        try {
            AudioFormat format=new AudioFormat((float) SAMPLE_RATE, BITS_PER_SAMPLE, MONO, SIGNED, LITTLE_ENDIAN);
            DataLine.Info info=new DataLine.Info(SourceDataLine.class, format);
            line=(SourceDataLine) AudioSystem.getLine(info);
            line.open(format, SAMPLE_BUFFER_SIZE * BYTES_PER_SAMPLE);
            buffer=new byte[SAMPLE_BUFFER_SIZE * BYTES_PER_SAMPLE/3];
        }
        catch (LineUnavailableException e) {
            System.out.println(e.getMessage());
        }
        // no sound gets made before this call
        line.start();
    }

    public static void play(double[] samples) {
        if (samples == null) throw new IllegalArgumentException("argument to play() is null");
        for (int i=0; i < samples.length; i++) 
        {  
            double sample=samples[i];
            if (Double.isNaN(sample)) throw new IllegalArgumentException("sample is NaN");
            if (sample < -1.0) sample=-1.0;
            else if (sample > +1.0) sample=+1.0;
            short s=(short) (MAX_16_BIT * sample);
            if (sample == 1.0) s=Short.MAX_VALUE;   // special case since 32768 not a short
            buffer[bufferSize++]=(byte) s;
            buffer[bufferSize++]=(byte) (s >> 8);   // little endian  
            if (bufferSize >= buffer.length) {
                line.write(buffer, 0, buffer.length);
                bufferSize=0;
            } 
        }
    }

    public static void save(String filename, double[] samples) {
        if (filename == null) 
            throw new IllegalArgumentException("filenameis null");
        if (samples == null) 
            throw new IllegalArgumentException("samples[] is null");
        AudioFormat format=new AudioFormat(SAMPLE_RATE, 16, MONO, SIGNED, LITTLE_ENDIAN);
        byte[] data=new byte[2 * samples.length];
        for (int i=0; i < samples.length; i++) {
            int temp=(short) (samples[i] * MAX_16_BIT);
            if (samples[i] == 1.0) temp=Short.MAX_VALUE;
            data[2*i + 0]=(byte) temp;
            data[2*i + 1]=(byte) (temp >> 8);   // little endian
        }
        try {
            ByteArrayInputStream bais=new ByteArrayInputStream(data);
            AudioInputStream ais=new AudioInputStream(bais, format, samples.length);
            if (filename.toLowerCase().endsWith(".wav")) 
                AudioSystem.write(ais, AudioFileFormat.Type.WAVE, new File(filename));
            else 
                throw new IllegalArgumentException("file type for saving must be .wav");
        }
        catch (IOException ioe) {
            throw new IllegalArgumentException("unable to save file \'" + filename + "\'", ioe);
        }
    }
}
