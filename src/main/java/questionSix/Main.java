package questionSix;

public class Main {
    public static void main(String[] args) {
        Document documentPDF = DocumentFactory.create("PDF");
        Document documentHTML = DocumentFactory.create("HTML");
        //Document documentUnknown = DocumentFactory.create("Invalido");

        documentPDF.print();
        documentHTML.print();

    }
}
