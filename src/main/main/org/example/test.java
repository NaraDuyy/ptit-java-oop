package org.example;

import java.util.*;
import java.io.*;

public class test{
    public void main(String args[]){
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        HashMap<String, ArrayList<SubjectID>> list = null;
        for(int i = 0 ; i < n; i++){
            String subjectID = sc.nextLine().trim();
            String subjectName = sc.nextLine().trim();
            String groupClass = sc.nextLine().trim();
            String teacherName = sc.nextLine().trim();
            SubjectID s = new SubjectID(subjectID,subjectName,groupClass,teacherName);
            list.get(teacherName).add(s);
        }

        int m = sc.nextInt();
        for(int i = 0; i < m; i++){
            String teacherName = sc.nextLine().trim();
            for(SubjectID s : list.get(teacherName)){

            }
        }
    }
}
class SubjectID{
    String subjectID;
    String subjectName;
    String groupClass;
    String teacherName;

    public SubjectID(String subjectID, String subjectName, String groupClass, String teacherName) {
        this.subjectID = subjectID;
        this.subjectName = subjectName;
        this.groupClass = groupClass;
        this.teacherName = teacherName;
    }
}