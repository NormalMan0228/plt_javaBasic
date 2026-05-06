import java.util.InputMismatchException;
import java.util.Scanner;
import java.util.ArrayList;
//import java.io.*;
//jdoodle

public class Main
{
    public static void main(String[] args)
    {

        Scanner sc = new Scanner(System.in);

        ArrayList<Student> studentList = new ArrayList<>();


        while(true)
        {

            System.out.println("\n---폴리텍 학적 관리 시스템");
            System.out.println("1.학생 등록  2.성적/정보 수정  3.전체 명단 출력  4.종료");
            System.out.print("메뉴 선택: ");

            String menu = sc.nextLine();

            if(menu.equals("1"))
            {
                System.out.println("학생 등록 모드입니다");

                System.out.print("학생 이름 입력: ");
                String name = sc.nextLine();

                Student newStudent = new Student(name);
                studentList.add(newStudent);

                System.out.println("학생 "+ name +" 등록 완료");
            }
            else if(menu.equals("2"))
            {
                System.out.println("성적/정보 수정 모드입니다");

                int number;

                while(true)
                {
                    System.out.print("수정할 학번(260501~260599) : ");
                    number = sc.nextInt();
                    sc.nextLine();
                    if(number >260599 || number < 260501)
                    {
                        System.out.println("다시 입력해주세요.");
                    }
                    else
                    {
                        break;
                    }
                }

                boolean isStudent = false;

                for(Student s : studentList)
                {
                    //System.out.println("find number: " + number);
                    //System.out.println("s.getId(): " + s.getId());

                    if(s.getId() == number)
                    {
                        isStudent = true;

                        System.out.println("일치하는 학번을 찾았습니다.");

                        while(true)
                        {
                            System.out.print("나이를 입력해주세요.");
                            int age = sc.nextInt();
                            sc.nextLine();
                            if(age < 0 || age > 120)
                            {
                                System.out.println("유효한 나이를 입력해주세요.");
                            }
                            else
                            {
                                s.setAge(age);
                                break;
                            }
                        }

                        while(true)
                        {
                            System.out.print("성별을 입력해주세요. 남성 또는 여성 : ");

                            String gender = sc.nextLine();
                            //sc.nextLine();
                            s.setGender(gender);

                            if(gender.equals("남성") || gender.equals("여성"))
                            {
                                break;
                            }
                            else
                            {
                                System.out.println(gender);
                                System.out.println("유효한 성별을 입력해주세요.");
                            }
                        }

                        while(true)
                        {
                            System.out.print("010부터 - 없이 전화번호를 입력해주세요.");
                            String contact = sc.nextLine();
                            s.setContact(contact);

                            if(contact.matches("^010\\d{8}"))
                            {
                                break;
                            }
                            else
                            {
                                System.out.println("올바른 번호를 입력하세요");
                            }
                        }


                        System.out.println("성적을 입력합니다.");
                        for(int i = 1; i <= 4; i++)
                        {
                            while(true)
                            {
                                double grade = 0.0;
                                try {
                                    System.out.print((i) + "학기 성적을 입력해주세요. : ");
                                    grade = sc.nextDouble();
                                    sc.nextLine();

                                    if (grade < 0.0 || grade > 4.5) {
                                        System.out.println("유효한 성적 값을 입력해주세요.");
                                    } else {
                                        s.setGrade(i, grade);
                                        break;
                                    }
                                }catch(InputMismatchException e){
                                    System.out.println("올바른 소수점 형태로 다시 입력해주세요.");
                                    sc.nextLine();
                                }


                            }

                        }

                    }

                    if(isStudent == true)
                    {
                        break;
                    }

                }

                if(isStudent == false)
                {
                    System.out.println("일치하는 학번을 찾지 못했습니다.");
                }


                System.out.println("수정을 종료합니다.");

            }
            else if(menu.equals("3"))
            {
                System.out.println("전체 명단 출력 모드입니다");
                for(Student s : studentList)
                {
                    s.showInfo();
                }

            }
            else if(menu.equals("4"))
            {
                System.out.println("종료합니다");
                break;
            }
            else
            {
                System.out.println("메뉴에 있는 항목이 아닙니다.");
            }

        }

    }

}

class Student{

    static int nextId = 1;

    private int id;
    private String name;
    private int age;
    private String gender;
    private String contact;
    private double[] grade;

    Student(String name){
        id = 260500 + nextId;
        nextId++;
        this.name = name;
        this.age = 0;
        this.gender = "미입력";
        this.contact = "미입력";
        this.grade = new double[4];
    }
    void setAge(int age)
    {

        this.age = age;
    }
    void setGender(String gender)
    {
        this.gender = gender;
    }
    void setContact(String contact)
    {
        this.contact = contact;
    }
    void setGrade(int semester, double grade)
    {
        if(semester > 0 && semester <= 4)
        {
            this.grade[semester-1] = grade;
        }
    }

    public int getId()
    {
        return this.id;
    }
    public void showInfo()
    {
        System.out.println("----------------------------");
        System.out.println("학번 : "+this.id);
        System.out.println("성명 : "+this.name);
        System.out.println("나이 : "+this.age);
        System.out.println("성별 : "+this.gender);
        System.out.println("TEL : "+this.contact);
        System.out.println("=학기별 성적=");
        for(int i = 0; i <= 3; i++)
        {
            System.out.println( (i+1)+ "학기 성적: "+ this.grade[i]);
        }
        System.out.println("----------------------------");
    }
}
