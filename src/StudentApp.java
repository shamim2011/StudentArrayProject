import java.util.Scanner;
public class StudentApp {
	public static void main(String args[]) {
		
		
//		// 1st Method
//		Student s1=new Student(11,"Azay",88);
//		Student s2=new Student(22,"Azay",99);
//		Student s3=new Student(33,"Azay",100);
//		
//		// creating a Student array
//		Student[] arr=new Student[3];
//		arr[0]=s1;arr[1]=s2;arr[2]=s3;
//		
//		// Displaying the student objects details stored in the array
//		
//		System.out.println("The student details are:");
//		for(int i=0;i<arr.length;i++) {
//			//System.out.println(arr[i]);  // This only print the references(s1,s2,s3)
//			System.out.println(arr[i].rollNo+" "+arr[i].name+" "+arr[i].age); // Print all correct
//		}
		
		
		
		// 2nd Methods
		Scanner sc=new Scanner(System.in);
		// ASking the total no of student
		System.out.println("Enter the number of the student:");
		int studentCount=sc.nextInt();
		//Creating the array for storing the student objects
		Student [] arr=new Student[studentCount];
		
		//Creating and storing in the array of the students objects
		for(int i=0;i<arr.length;i++) {
			System.out.println("Enter the rollNo,name and age of the student:"+(i+1));
			arr[i]=new Student(sc.nextInt(),sc.next(),sc.nextInt());
		}
		
		// Displaying the student objects details stored in the array
		
		System.out.println("The student details are:");
		for(int i=0;i<arr.length;i++) {
			System.out.println(arr[i].rollNo+" "+arr[i].name+" "+arr[i].age);
		}
		
	}

}
