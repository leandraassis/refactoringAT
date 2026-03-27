package questionSix;

public class DocumentFactory {
    public static Document create(String type) {
        return switch (type) {
            case "PDF"  -> new PdfDocument();
            case "HTML" -> new HtmlDocument();
            default -> throw new IllegalArgumentException("Unknown format: " + type);
        };
    }
}
