package StructuralDesignPattern;

import java.util.HashMap;
import java.util.Map;

interface VideoDownloader{
	String downloadVideo(String videoUrl);
}

class RealvideoDownloader implements VideoDownloader{
	
	
	@Override
	public String downloadVideo(String videoUrl) {
		System.out.println("Downloading video from URL: " + videoUrl);
		return "Video Conetent from :" +videoUrl;
	}
}

class CacheVideoDownloader implements VideoDownloader{
	private RealvideoDownloader realvideodownloader;
	private Map<String,String> cache;
	
	public CacheVideoDownloader() {
		this.realvideodownloader=new RealvideoDownloader();
		this.cache=new HashMap<> ();
	}
	
	@Override
	public String downloadVideo(String videoUrl) {
		if(cache.containsKey(videoUrl)) {
			System.out.println("Returning cached video for: " + videoUrl);
			return cache.get(videoUrl);
		}
		System.out.println("Cache miss. Downloading...");
		String video=realvideodownloader.downloadVideo(videoUrl);
		cache.put(videoUrl, video);
		return video;
		
	}
}

public class proxyPattern {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		VideoDownloader cachevideodownloader=new CacheVideoDownloader();
		System.out.println("User 1 tries to download the video.");
		cachevideodownloader.downloadVideo("https://video.com/proxy-pattern");
		
	}

}
