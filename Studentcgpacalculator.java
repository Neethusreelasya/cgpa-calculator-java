import java.util.Scanner;
public class Studentcgpacalculator
{
public static void main(String args[])
{
int gradepoints,marks,i,sub,sem,j;
double sgpa=0,totalsgpa=0,credits=0,totalcredits=0,cgpa=0,tcgpa=0,tcredits=0;
Scanner a=new Scanner(System.in);
System.out.println("Enter the number of semesters");
sem =a.nextInt();
for(i=1;i<=sem;i++)
{
System.out.println("Enter  number of subjects in sem"+i);
sub=a.nextInt();
for(j=1;j<=sub;j++)
{
System.out.println("Enter subject marks"+j);
marks=a.nextInt();
if(marks>=90&&marks<=100)
{
System.out.println("Grade s");

gradepoints=10;
}
else if(marks>=80&&marks<=89)
{
System.out.println("Grade A");
gradepoints=9;
}
else if(marks>=70&&marks<=79)
{
System.out.println("Grade B");
gradepoints=8;
}
else if(marks>=60&&marks>=69)
{
System.out.println("Grade C");
gradepoints=7;
}
else if(marks>=50&&marks>=59)
{
System.out.println("Grade D");
gradepoints=6;
}
else if(marks>=40&&marks>=49)
{
System.out.println("Grade E");
gradepoints=5;
}
else
{
System.out.println("FAIL");
gradepoints=0;
}
System.out.println("Enter credits for subject"+j);
credits=a.nextDouble();
sgpa=(sgpa+(credits*gradepoints));
totalcredits=(totalcredits+credits);
tcredits=tcredits+credits;
credits=0;
}
if(sgpa==0)
{
System.out.println("Fail!!");
}
else{
totalsgpa=(sgpa)/totalcredits;
System.out.println("sgpa:"+totalsgpa);
}

sgpa=0;

cgpa=(cgpa+(totalcredits*totalsgpa));
totalsgpa=0;
totalcredits=0;
}
tcgpa=(cgpa)/tcredits;
System.out.println("cgpa:"+tcgpa);
}
}

