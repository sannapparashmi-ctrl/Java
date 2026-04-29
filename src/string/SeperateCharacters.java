package string;

public class SeperateCharacters {

	public static void main(String[] args) 
	{
		String s="Tomato@30Rs";
		String lc="";
		String uc="";
		String num="";
		String sc="";
	for(int i=0; i<s.length();i++)	
	{
		char ch=s.charAt(i);
		if(ch>='A'&& ch<='Z')
			uc=uc+ch;
		else if(ch>='a'&& ch<='z')
			lc=lc+ch;
		else if(ch>='0'&& ch>='9')
			num=num+ch;
		else 
			sc=sc+ch;
		
	}
		System.out.println(lc);
		System.out.println(uc);
		System.out.println(num);
		System.out.println(sc);
		
	}

}
