public class StopWatch {
    private long starttime;
    private long stoptime;
    public StopWatch(){
        starttime = System.currentTimeMillis();
    }
    public long getstarttime() {
        return starttime;
    }
    public long getstoptime() {
        return stoptime;
    }
    public void start() {
        this.starttime = System.currentTimeMillis();
    }
    public void stop() {
        this.stoptime=System.currentTimeMillis();
    }

    public long gettime(){
        return stoptime-starttime;
    }

}