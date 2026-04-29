package methodOverriding;

class ChatGPT_V1
{
	void prompt()
	{
		System.out.println("Text prompt");
	}
}

class ChatGPT_V2 extends ChatGPT_V1
{
	void prompt()
	{
		System.out.println("Text prompt, image prompt, voice prompt");
	}
}
public class User2 {

	public static void main(String[] args) {
	
		ChatGPT_V2 c=new ChatGPT_V2();
		c.prompt();
		
	}

}
