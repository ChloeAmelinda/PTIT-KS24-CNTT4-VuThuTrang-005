package presentation;

import Entity.Document;
import Business.documentBusiness;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class DocumentManagement {

    static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int choice = 0;
        documentBusiness documentBusinessList = (documentBusiness) documentBusiness.getInstance();
        do {
            System.out.println("1.hien thi danh sach ");
            System.out.println("2.Them moi tai lieu ");
            System.out.println("3.Cap nhap thong tin tai lieu");
            System.out.println("4.Xoa tai lieu");
            System.out.println("5.Tim kiem tai lieu");
            System.out.println("6.Loc tai lieu");
            System.out.println("7.Sap xep giam dan theo luot tai");
            System.out.println("8.Thoat");

            System.out.println("Lua chon cua ban:");
            choice = scanner.nextInt();
            scanner.nextLine();

            switch (choice){
                case 1:
                    documentBusinessList.displayInfo();
                    break;
                case 2:
                    documentBusinessList.addDocument(scanner);
                    break;
                case 3:
                    break;
                case 4:break;
                case 5:break;
                case 6:break;
                case 7:break;
                case 8:
                    System.out.println("Thoat");
                    break;
                default:
                    System.out.println("Nhap lai");
                    break;
            }
        }while (choice != 8);
    }


}
