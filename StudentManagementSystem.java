import java.util.*;
class StudentManagementSystem{
	public static int len1 = 10000;
	public static int len2 = 10;
	public static String[] names = new String[len1];
	public static int[][] marks = new int[len1][len2];
	public static int mainMenu(){
		Scanner input = new Scanner(System.in);
		String str1 = "-------------------------------------------------------------------------------------------";
		String str2 = "STUDENT MARKS MANAGEMENT SYSTEM";
		String str3 = "|";
		System.out.printf("%s\n%s%60s%30s\n%s\n\n",str1,str3,str2,str3,str1);
		
		System.out.println("\t[1] Input Marks");
		System.out.println("\t[2] Find Total/Average/Highest/Lowest Marks");
		System.out.println("\t[3] Search Studnet Marks");
		System.out.println("\t[4] Best Student Marks");
		System.out.println("\t[5] Display Results");
		System.out.println("\t[6] Exit");
		
		System.out.print("\nEnter an option > ");
		int op = input.nextInt();
		
		return op;
	}
	public static void interface1(){
		String str1 = "---------------------------------------------------------------------------------";
		String str2 = "INPUT STUDNET MARKS";
		String str3 = "|";
		System.out.printf("%s\n%s%50s%30s\n%s\n\n",str1,str3,str2,str3,str1);
	}
	public static void interface2(){
		String str1 = "---------------------------------------------------------------------------------";
		String str2 = "FIND CALCULATIONS";
		String str3 = "|";
		System.out.printf("%s\n%s%50s%30s\n%s\n\n",str1,str3,str2,str3,str1);
		
		System.out.println("\t[1] Find Total");
		System.out.println("\t[2] Find Average");
		System.out.println("\t[3] Find Highest Mark");
		System.out.println("\t[4] Find Lowest Mark");
		System.out.println("\t[5] Exit To Mainmenu");
	}
	public static void interface3(){
		String str1 = "---------------------------------------------------------------------------------";
		String str2 = "FIND TOTAL";
		String str3 = "|";
		System.out.printf("%s\n%s%45s%35s\n%s\n\n",str1,str3,str2,str3,str1);
	}
	public static void interface4(){
		String str1 = "---------------------------------------------------------------------------------";
		String str2 = "FIND AVERAGE";
		String str3 = "|";
		System.out.printf("%s\n%s%45s%35s\n%s\n\n",str1,str3,str2,str3,str1);
	}
	public static void interface5(){
		String str1 = "---------------------------------------------------------------------------------";
		String str2 = "FIND HIGHEST MARK";
		String str3 = "|";
		System.out.printf("%s\n%s%45s%35s\n%s\n\n",str1,str3,str2,str3,str1);
	}
	public static void interface6(){
		String str1 = "---------------------------------------------------------------------------------";
		String str2 = "FIND LOWEST MARK";
		String str3 = "|";
		System.out.printf("%s\n%s%45s%35s\n%s\n\n",str1,str3,str2,str3,str1);
	}
	public static void interface7(){
		String str1 = "---------------------------------------------------------------------------------";
		String str2 = "SEARCH STUDNET MARKS";
		String str3 = "|";
		System.out.printf("%s\n%s%45s%35s\n%s\n\n",str1,str3,str2,str3,str1);
		
		System.out.println("\t[1] Find No of Subjects that Studnet Added");
		System.out.println("\t[2] Search Marks");
		System.out.println("\t[3] Exit to Mainmenu");
	}
	public static void interface8(){
		String str1 = "---------------------------------------------------------------------------------";
		String str2 = "NUMBER OF SUBJECTS";
		String str3 = "|";
		System.out.printf("%s\n%s%45s%35s\n%s\n\n",str1,str3,str2,str3,str1);
	}
	public static void interface9(){
		String str1 = "---------------------------------------------------------------------------------";
		String str2 = "SEARCH MARKS";
		String str3 = "|";
		System.out.printf("%s\n%s%45s%35s\n%s\n\n",str1,str3,str2,str3,str1);
	}
	public static void interface10(){
		String str1 = "---------------------------------------------------------------------------------";
		String str2 = "STUDENET BEST MARKS TABLE";
		String str3 = "|";
		System.out.printf("%s\n%s%50s%30s\n%s\n\n",str1,str3,str2,str3,str1);
	}
	public static void interface11(){
		String str1 = "---------------------------------------------------------------------------------";
		String str2 = "STUDENTS RESULTS SHEET";
		String str3 = "|";
		System.out.printf("%s\n%s%50s%30s\n%s\n\n",str1,str3,str2,str3,str1);
	}
	public static void requirements(int count){
		Scanner input = new Scanner(System.in);
		String name = "";
		boolean isDup = false;
		L1:do{
			//System.out.println(Arrays.toString(names));
			System.out.print("Enter Studnet name : ");
			name = input.next();
			for(int i=0;i<names.length;i++){
				if(names[i]==null){
					continue;
				}
				if(names[i].equalsIgnoreCase(name)){
					isDup=true;
					System.out.println("\t"+name+" has already added marks, Please give a another name\n");
					continue L1;
				}
				else{
					isDup=false;
				}
			}
			if(!isDup){
				break L1;
			}
		}while(true);
		int num = 0;  
		do{
			System.out.print("Enter no of Subjects(Max.No. is 10) - ");
			num = input.nextInt();
			if(num>0&&num<11){
				break;
			}
			else{
				System.out.println("\tSorry!! Invalid input, Please try again...\n");
				continue;
			}
		}while(true);
		int mark = 0;
		int[] temp = new int[num];
		for(int i=0;i<num;i++){
			L1:do{
				System.out.print("\tEnter the Subject "+(i+1)+" Marks - ");
				mark = input.nextInt();
				if(!(mark>0&&mark<101)){
					System.out.println("\tSorry!! Invalid input, Please try again...\n");
					continue L1;
				}
				else{
					break;
				}
			}while(true);
			temp[i]=mark;
		}
		//System.out.println(Arrays.toString(temp));
		
		do{
			System.out.print("\n\tAre you confirming the Marks?(Y/N) > ");
			String op = input.next();
			
			if(op.equalsIgnoreCase("y")||op.equalsIgnoreCase("yes")){
				for(int i=count;i<count+1;i++){
					names[i]=name;
					for(int j=0;j<temp.length;j++){
						marks[i][j]=temp[j];
					}
				}
				System.out.println("\tMarks are added to the system successfully...");
				break;
			}
			else if(op.equalsIgnoreCase("n")||op.equalsIgnoreCase("no")){
				System.out.println("\tMarks are not added to the system...");
				break;
			}
			else{
				System.out.println("Sorry!! Invalid Input, Please try again...");
				continue;
			}
		}while(true);
		//System.out.println(Arrays.toString(names));
		//System.out.println(Arrays.toString(marks[0]));
		//System.out.println(Arrays.toString(marks[1]));
		//System.out.println(Arrays.toString(marks[2]));
	}
	public static int inputMarks(int count){
		Scanner input = new Scanner(System.in);
		String opt;
		do{
			clearConsole();
			interface1();
			requirements(count);
			System.out.print("\nDo you want to Input another Subject Marks?(Y/N) > ");
			opt = input.next();
			if(opt.equalsIgnoreCase("y")||opt.equalsIgnoreCase("yes")){
				count++;
				continue;
			}
			else if(opt.equalsIgnoreCase("n")||opt.equalsIgnoreCase("no")){
				break;
			}
			else{
				System.out.println("Sorry!! Invalid Input, Please try again...");
				continue;
			}
		}while(true);
		return count;
	}
	public static void findTotal(){
		interface3();
		String name = promptOne();
		int total = 0;
		boolean isValid = false;
	/*	System.out.println(Arrays.toString(names));
		System.out.println(Arrays.toString(marks[0]));
		System.out.println(Arrays.toString(marks[1]));
		System.out.println(Arrays.toString(marks[2]));
		System.out.println(Arrays.toString(marks[3]));
		System.out.println(Arrays.toString(marks[4]));
		System.out.println(names.length);*/
		for(int i=0;i<names.length;i++){
			if(names[i]==null){
				continue;
			}
			if(names[i].equalsIgnoreCase(name)){
				isValid=true;
				for(int j=0;j<len2;j++){
					if(marks[i][j]!=0){
						System.out.println("Subject "+(j+1)+" : "+marks[i][j]);
					}
					total+=marks[i][j];
				}
			}
		}
		if(!isValid){
			System.out.println("\n"+name+" hasn't add any marks yet...");
		}
		else{
			System.out.println("\nTotal Value of Marks : "+total);
		}
	}
	public static void findAvg(){
		interface4();
		String name = promptOne();
		double avg = 0;
		int total = 0;
		boolean isValid = false;
		int subno = 0;
		for(int i=0;i<names.length;i++){
			if(names[i]==null){
				continue;
			}
			if(names[i].equalsIgnoreCase(name)){
				isValid=true;
				for(int j=0;j<len2;j++){
					if(marks[i][j]!=0){
						subno++;
					}
					total+=marks[i][j];
				}
			}
		}
		//System.out.println(total);
		//System.out.println(subno);
		avg=(double)total/subno;
		//System.out.println(avg);
		if(!isValid){
			System.out.println("\n"+name+" hasn't add any marks yet...");
		}
		else{
			System.out.printf("\nAverage Value of Marks : %.2f\n",avg);
		}
	}
	public static void findMax(){
		interface5();
		String name = promptOne();
		int max = marks[0][0];
		boolean isValid = false;
		for(int i=0;i<names.length;i++){
			if(names[i]==null){
				continue;
			}
			if(names[i].equalsIgnoreCase(name)){
				isValid=true;
				for(int j=0;j<len2;j++){
					if(marks[i][j]!=0){
						if(marks[i][j]>max){
							max=marks[i][j];
						}
					}
				}
			}
		}
		if(!isValid){
			System.out.println("\n"+name+" hasn't add any marks yet...");
		}
		else{
			System.out.printf("\nHighest Value of Marks : %d\n",max);
		}
	}
	public static void findMin(){
		interface6();
		String name = promptOne();
		boolean isValid = false;
		int min = 0;
		for(int i=0;i<names.length;i++){
			if(names[i]==null){
				continue;
			}
			if(names[i].equalsIgnoreCase(name)){
				min = marks[i][0];
				isValid=true;
				for(int j=0;j<len2;j++){
					if(marks[i][j]!=0){
						if(marks[i][j]<min){
							min=marks[i][j];
						}
					}
				}
			}
		}
		if(!isValid){
			System.out.println("\n"+name+" hasn't add any marks yet...");
		}
		else{
			System.out.printf("\nLowest Value of Marks : %d\n",min);
		}
	}
	public static String promptOne(){
		Scanner input = new Scanner(System.in);
		System.out.print("\nEnter Student Name : ");
		String name = input.next();
		System.out.println();
		return name;
	}
	public static void findCals(){
		Scanner input = new Scanner(System.in);
		String opt;
		int total=0;
		L1:do{
			clearConsole();
			interface2();
			System.out.print("\nEnter an option > ");
			int op = input.nextInt();
			switch(op){
				case 1:
					clearConsole();
					findTotal();
					break;
				case 2:
					clearConsole();
					findAvg();
					break;
				case 3:
					clearConsole();
					findMax();
					break;
				case 4:
					clearConsole();
					findMin();
					break;
				case 5:
					break L1;
				default:
					System.out.println("Sorry!! Invalid Input, Please try again...");
			}
			System.out.print("\nDo you want to Find another Calculation?(Y/N) > ");
			opt = input.next();
			if(opt.equalsIgnoreCase("y")||opt.equalsIgnoreCase("yes")){
				continue;
			}
			else if(opt.equalsIgnoreCase("n")||opt.equalsIgnoreCase("no")){
				break;
			}
			else{
				System.out.println("Sorry!! Invalid Input, Please try again...");
				continue;
			}
		}while(true);
	}
	public static void findNoOfSub(){
		interface8();
		String name = promptOne();
		int subno = 0;
		for(int i=0;i<names.length;i++){
			if(names[i]==null){
				continue;
			}
			if(names[i].equalsIgnoreCase(name)){
				for(int j=0;j<len2;j++){
					if(marks[i][j]!=0){
						subno++;
					}
				}
			}
		}
		System.out.println("Number Of Subjects That "+name+" was added - "+subno);
	}
	public static void searchMarks2(){
		Scanner input = new Scanner(System.in);
		interface9();
		String name = promptOne();
		boolean isValid=false;
		boolean isValid2=false;
		int num = 0;
		for(int i=0;i<names.length;i++){
			if(names[i]==null){
				continue;
			}
			if(names[i].equalsIgnoreCase(name)){
				isValid2=true;
				System.out.print("Enter the Subject number : ");
				num = input.nextInt();
				for(int j=0;j<len2;j++){
					if(marks[i][j]!=0&&j==num-1){
						isValid=true;
						System.out.println("The Marks of Subject No "+num+" : "+marks[i][j]);
					}
				}
			}
		}
		if(!isValid2){
			System.out.println("Sorry!! "+name+" has not added any marks yet...");
		}
		else if(!isValid){
			System.out.println("Sorry!! "+name+" has not added "+num+" subjects. You can check No of Sub. From Option 01...");
		}
	}
	public static void searchMarks(){
		Scanner input = new Scanner(System.in);
		String opt;
		L1:do{
			clearConsole();
			interface7();
			System.out.print("\nEnter an option > ");
			int op = input.nextInt();
			switch(op){
				case 1:
					clearConsole();
					findNoOfSub();
					break;
				case 2:
					clearConsole();
					searchMarks2();
					break;
				case 3:
					break L1;
				default:
					System.out.println("Sorry!! Invalid Input, Please try again...");
			}
			System.out.print("\nDo you want to Search another Marks?(Y/N) > ");
			opt = input.next();
			if(opt.equalsIgnoreCase("y")||opt.equalsIgnoreCase("yes")){
				continue;
			}
			else if(opt.equalsIgnoreCase("n")||opt.equalsIgnoreCase("no")){
				break;
			}
			else{
				System.out.println("Sorry!! Invalid Input, Please try again...");
				continue;
			}
		}while(true);
	}
	public static void sort(int[] temp){
		for(int i=0;i<temp.length-1;i++){
			for(int j=0;j<temp.length-1-i;j++){
				if(temp[j]<temp[j+1]){
					int t=temp[j+1];
					temp[j+1]=temp[j];
					temp[j]=t;
				}
			}
		}
	}
	public static void bestMarksGrid(){
		Scanner input = new Scanner(System.in);
		String name = promptOne();
		String str1 = "-------------------------------------------------";
		String str2 = "Subject No";
		String str3 = "Marks";
		boolean isValid=false;
		int[] temp = new int[10];
		for(int i=0;i<names.length;i++){
			if(names[i]==null){
				continue;
			}
			if(names[i].equalsIgnoreCase(name)){
				for(int j=0;j<temp.length;j++){
					temp[j]=marks[i][j];
				}
			}
		}
		
		//System.out.println(Arrays.toString(temp));
		sort(temp);
		//System.out.println(Arrays.toString(temp));
		for(int i=0;i<names.length;i++){
			if(names[i]==null){
				continue;
			}
			if(names[i].equalsIgnoreCase(name)){
				isValid=true;
				System.out.printf("%s\n%15s%20s\n%s\n",str1,str2,str3,str1);
				for(int j=0;j<temp.length;j++){
					if(temp[j]!=0){
						System.out.printf("%10d%30d\n%s\n",j+1,temp[j],str1);
					}
				}
			}
		}
		if(!isValid){
			System.out.println("Sorry!! "+name+" hasn't added any marks yet");
		}
	}
	public static void bestMarks(){
		Scanner input = new Scanner(System.in);
		String opt;
		L1:do{
			clearConsole();
			interface10();
			bestMarksGrid();
			System.out.print("\nDo you want to Go Mainmenu?(Y/N) > ");
			opt = input.next();
			if(opt.equalsIgnoreCase("y")||opt.equalsIgnoreCase("yes")){
				break;
			}
			else if(opt.equalsIgnoreCase("n")||opt.equalsIgnoreCase("no")){
				continue;
			}
			else{
				System.out.println("Sorry!! Invalid Input, Please try again...");
				continue;
			}
		}while(true);
	}
	public static void makingResults(){
		Scanner input = new Scanner(System.in);
		String name = promptOne();
		String result = "";
		double avg = 0;
		int total = 0;
		boolean isValid = false;
		int c = 0;
		for(int i=0;i<names.length;i++){
			if(names[i]==null){
				continue;
			}
			if(names[i].equalsIgnoreCase(name)){
				isValid=true;
				for(int j=0;j<len2;j++){
					if(marks[i][j]>=85){
						result="A+";
					}
					else if(marks[i][j]>=75){
						result="A";
					}
					else if(marks[i][j]>=70){
						result="B+";
					}
					else if(marks[i][j]>=65){
						result="B";
					}
					else if(marks[i][j]>=60){
						result="C+";
					}
					else if(marks[i][j]>=50){
						result="C";
					}
					else if(marks[i][j]>=35){
						result="S";
					}
					else{
						result="F";
					}
					if(marks[i][j]!=0){
						System.out.println("Subject "+(j+1)+"  - "+result);
						c++;
					}
					total+=marks[i][j];
				}
			}
		}
		//System.out.println(total);
		//System.out.println(c);
		avg=(double)total/c;
		if(avg>=50){
			System.out.println("\n\t----------------------------------------");
			System.out.println("\t|   Congrats! You're passed the exam   |");
			System.out.println("\t----------------------------------------");
		}
		else{
			System.out.println("\n\t----------------------------------------");
			System.out.println("\t|    Sorry! You're failed the exam     |");
			System.out.println("\t----------------------------------------");
		}
		if(!isValid){
			System.out.println("Sorry!! "+name+" hasn't added any marks yet");
		}
	}
	public static void displayResult(){
		Scanner input = new Scanner(System.in);
		String opt;
		L1:do{
			clearConsole();
			interface11();
			makingResults();
			System.out.print("\nDo you want to Check another result?(Y/N) > ");
			opt = input.next();
			if(opt.equalsIgnoreCase("y")||opt.equalsIgnoreCase("yes")){
				continue;
			}
			else if(opt.equalsIgnoreCase("n")||opt.equalsIgnoreCase("no")){
				break;
			}
			else{
				System.out.println("Sorry!! Invalid Input, Please try again...");
				continue;
			}
		}while(true);
	}
	public static void main(String args[]){
		Scanner input = new Scanner(System.in);
		int count = 0;
		do{
			clearConsole();
			int op = mainMenu(); 
			switch(op){
				case 1:
					count = inputMarks(count);
					break;
				case 2:
					findCals();
					break;
				case 3:
					searchMarks();
					break;
				case 4:
					bestMarks();
					break;
				case 5:
					displayResult();
					break;
				case 6:
					exit();
					break;
			}
			count++;
		}while(true);
	}
	//clear console method
	public final static void clearConsole(){
		try{
			final String os = System.getProperty("os.name"); 
			if(os.contains("Windows")) {
				new ProcessBuilder("cmd", "/c", "cls").inheritIO().start().waitFor();
			}else{
				System.out.print("\033[H\033[2J");
				System.out.flush();
			}
		}catch(final Exception e){
			e.printStackTrace();
			// Handle any exceptions.
		}
	}
	//exit method
	public static void exit(){
		clearConsole();
		System.out.println("\n\t\tYou left the program...\n");
		System.exit(0);
	}
}
