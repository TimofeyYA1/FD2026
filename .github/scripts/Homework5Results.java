import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardOpenOption;
import javax.xml.XMLConstants;
import javax.xml.parsers.DocumentBuilderFactory;
import org.w3c.dom.Element;

class Homework5Results {
    public static void main(String[] args) throws Exception {
        var reports = Path.of(args[0]);
        var gradleOk = args[1].equals("success");
        var summary = Path.of(args[2]);
        var factory = DocumentBuilderFactory.newInstance();
        factory.setFeature(XMLConstants.FEATURE_SECURE_PROCESSING, true);
        factory.setFeature("http://apache.org/xml/features/disallow-doctype-decl", true);
        factory.setAttribute(XMLConstants.ACCESS_EXTERNAL_DTD, "");
        factory.setAttribute(XMLConstants.ACCESS_EXTERNAL_SCHEMA, "");
        var parser = factory.newDocumentBuilder();
        int total = 0, failed = 0, skipped = 0;
        var details = new StringBuilder();
        if (Files.isDirectory(reports)) {
            try (var files = Files.list(reports)) {
                for (var file : files.filter(p -> p.getFileName().toString().matches("TEST-.*\\.xml")).sorted().toList()) {
                    var cases = parser.parse(file.toFile()).getElementsByTagName("testcase");
                    for (int i = 0; i < cases.getLength(); i++) {
                        total++;
                        var test = (Element) cases.item(i);
                        if (test.getElementsByTagName("skipped").getLength() > 0) skipped++;
                        var issue = (Element) test.getElementsByTagName("failure").item(0);
                        if (issue == null) issue = (Element) test.getElementsByTagName("error").item(0);
                        if (issue == null) continue;
                        failed++;
                        var className = test.getAttribute("classname").replaceFirst("^homework5\\.", "");
                        var message = issue.getAttribute("message").replaceFirst("^org\\.opentest4j\\.AssertionFailedError: ", "");
                        if (message.isBlank()) message = "Тест завершился ошибкой.";
                        details.append("\n\n").append(className).append(": ").append(test.getAttribute("name"));
                        details.append('\n').append(message, 0, Math.min(message.length(), 1000));
                    }
                }
            }
        }
        var text = "Прошли: %d из %d. Не прошли: %d. Пропущены: %d.".formatted(total - failed - skipped, total, failed, skipped);
        if (total == 0) text += "\nТесты не запустились. Первая ошибка показана в шаге «Прогнать основные тесты».";
        else if (!gradleOk && failed == 0) text += "\nGradle завершился с ошибкой. Открой шаг «Прогнать основные тесты».";
        text += details;
        System.out.println(text);
        var escaped = text.replace("&", "&amp;").replace("<", "&lt;").replace(">", "&gt;");
        Files.writeString(summary, "## Результаты проверки кружков\n\n<pre>" + escaped + "</pre>\n", StandardOpenOption.CREATE, StandardOpenOption.APPEND);
        if (!gradleOk || total == 0 || failed > 0 || skipped > 0) System.exit(1);
    }
}
