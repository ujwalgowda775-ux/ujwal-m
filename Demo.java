class student
{
string name;
static string college= "Akash";
}
class main() 
{
public static void main (string[] arg)
{
student s1 = new student[];

s1.name = "Ram";
s1.name = "Arjun";

student s2=new student ();
s2.name="Vijay";

system.out.println(s1.name+"_"+s1.college);
system.out.println(s2.name+" "+s2.college);
    