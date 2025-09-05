package creational.singleton;

public class Downloader {

	//Eager version
//	private static Downloader downloader = new Downloader();
	
	//Lazy version
	private static Downloader downloader;
	
	private Downloader() {
		// TODO Auto-generated constructor stub
	}
	
	public static Downloader getInstance() {
		if(downloader==null)
			downloader = new Downloader();
		
		return Downloader.downloader;
	}
	
	public void startDownloading() {
		System.out.println("Start downloading data from the web.");
	}
}
