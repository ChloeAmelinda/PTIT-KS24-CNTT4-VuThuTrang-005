package Business;

import Entity.Document;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class documentBusiness extends Document {
    List<Document> DocumentBusiness = new ArrayList<>();

    public static documentBusiness createDocument;
     public  static Document getInstance(){
         final Document instance = new documentBusiness();
         return instance;
     }

    // hien thi
    public void displayInfo(){

        if (DocumentBusiness.isEmpty()){
            System.out.printf("List Document empty");

        }else {
            for (Document d : DocumentBusiness){
                System.out.printf("id: %-8s\t,name: %-15s\t, fileSize: %-8f\t, download: %d\t \n",
                        d.getDocumentId(), d.getDocumnetName() , d.getFileSize() , d.getDownloads());
            }
        }
    }

    // them tai lieu
    public void addDocument(Scanner scanner){
        Document document = new Document();
        document.inputData(scanner,DocumentBusiness);
        DocumentBusiness.add(document);
        System.out.println("da them thanh cong");
    }

}
