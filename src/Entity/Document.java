package Entity;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Document {
    String documentId;
    String documnetName;
    double fileSize;
    int downloads;
    //constructor
    public Document(String documentId, String documnetName, double fileSize,int downloads) {
        this.documentId = documentId;
        this.documnetName = documnetName;
        this.fileSize = fileSize;
        this.downloads = downloads;
    }

    public Document() {
    }

    //getter/setter
    public String getDocumentId() {
        return documentId;
    }

    public void setDocumentId(String documentId) {
        this.documentId = documentId;
    }

    public String getDocumnetName() {
        return documnetName;
    }

    public void setDocumnetName(String documnetName) {
        this.documnetName = documnetName;
    }

    public double getFileSize() {
        return fileSize;
    }

    public void setFileSize(double fileSize) {
        this.fileSize = fileSize;
    }

    public int getDownloads() {
        return downloads;
    }

    public void setDownloads(int downloads) {
        this.downloads = downloads;
    }
    //nhap du lieu

    public Scanner inputData(Scanner scanner,List<Document> documentList) {
        while (true) {

                System.out.println("Nhap document id:");
                documentId = scanner.nextLine().trim();

                System.out.println("Nhap document name:");
                documnetName = scanner.nextLine();

                System.out.println("Nhap dung luong file:");
                fileSize = scanner.nextDouble();
                if (fileSize <= 0) {
                    System.out.println("dung luong > 0.Nhap lai");
                    break;
                }
                System.out.println("Nhap luot tai xuong:");
                downloads = scanner.nextInt();
                if (downloads < 0) {
                    System.out.println("phai lon hon 0.Nhap lai");
                    break;
                }

        }
        return scanner;

    }

    public void displayData(){
        System.out.printf("id: %-8s\t,name: %-15s\t, fileSize: %-8f\t, download: %d\t \n",documentId , documnetName , fileSize , downloads);
        }

}
