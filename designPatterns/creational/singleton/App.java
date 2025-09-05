package creational.singleton;

public class App {

	public static void main(String[] args) {
		Downloader downloader1 = Downloader.getInstance();
		Downloader downloader2 = Downloader.getInstance();
		
		downloader1.startDownloading();
		
		if(downloader1 == downloader2)
			System.out.println("They are the same reference.");
		
		SingletonClass.ISNTANCE.setCounter(10);
		System.out.println(SingletonClass.ISNTANCE.getCounter());
	}

}
