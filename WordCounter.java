import java.io.*;
class WordCounter{
public static void main(String args[]) throws IOException{
FileReader fr=new FileReader("./temp.txt");
StreamTokenizer input=new StreamTokenizer(fr);
int tok;
int count=0;
while(tok=input.nextToken())!=StreamTokenizer.TT_EOF)
if(tok==StreamTokenizer.TT_WORLD)
{
System.out.println("World Found:"+input.sval);
count++;
}
System.out.println("Found"+count+"words in temp.txt");
}}