package inventario;

import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class TicketPdfWriter {
    private static final Charset PDF_CHARSET = Charset.forName("windows-1252");
    private static final int MAX_LINE_LENGTH = 82;
    private static final int LINES_PER_PAGE = 50;

    private TicketPdfWriter() {
    }

    public static void write(File file, List<String> lines) throws IOException {
        List<String> printableLines = wrapLines(lines);
        List<byte[]> objects = new ArrayList<byte[]>();
        objects.add(null);
        objects.add(ascii("<< /Type /Catalog /Pages 2 0 R >>"));

        int pageCount = Math.max(1, (printableLines.size() + LINES_PER_PAGE - 1) / LINES_PER_PAGE);
        int fontObject = 3 + pageCount * 2;
        StringBuilder pageReferences = new StringBuilder();
        for (int page = 0; page < pageCount; page++) {
            pageReferences.append(3 + page * 2).append(" 0 R ");
        }
        objects.add(ascii(
            "<< /Type /Pages /Kids [" + pageReferences + "] /Count " + pageCount + " >>"
        ));

        for (int page = 0; page < pageCount; page++) {
            int pageObject = 3 + page * 2;
            int contentObject = pageObject + 1;
            objects.add(ascii(
                "<< /Type /Page /Parent 2 0 R /MediaBox [0 0 595 842] "
                    + "/Resources << /Font << /F1 " + fontObject + " 0 R >> >> "
                    + "/Contents " + contentObject + " 0 R >>"
            ));

            byte[] content = pageContent(printableLines, page);
            ByteArrayOutputStream stream = new ByteArrayOutputStream();
            writeAscii(stream, "<< /Length " + content.length + " >>\nstream\n");
            stream.write(content);
            writeAscii(stream, "\nendstream");
            objects.add(stream.toByteArray());
        }
        objects.add(ascii(
            "<< /Type /Font /Subtype /Type1 /BaseFont /Courier /Encoding /WinAnsiEncoding >>"
        ));

        writePdf(file, objects);
    }

    private static List<String> wrapLines(List<String> lines) {
        List<String> wrapped = new ArrayList<String>();
        for (String value : lines) {
            String line = value == null ? "" : value.replace('\r', ' ').replace('\n', ' ').trim();
            if (line.isEmpty()) {
                wrapped.add("");
                continue;
            }
            while (line.length() > MAX_LINE_LENGTH) {
                int split = line.lastIndexOf(' ', MAX_LINE_LENGTH);
                if (split <= 0) {
                    split = MAX_LINE_LENGTH;
                }
                wrapped.add(line.substring(0, split));
                line = line.substring(split).trim();
            }
            wrapped.add(line);
        }
        return wrapped;
    }

    private static byte[] pageContent(List<String> lines, int page) {
        StringBuilder content = new StringBuilder();
        content.append("BT\n/F1 10 Tf\n50 790 Td\n14 TL\n");
        int start = page * LINES_PER_PAGE;
        int end = Math.min(start + LINES_PER_PAGE, lines.size());
        for (int index = start; index < end; index++) {
            content.append('(').append(escape(lines.get(index))).append(") Tj\nT*\n");
        }
        content.append("ET");
        return ascii(content.toString());
    }

    private static String escape(String text) {
        byte[] bytes = text.getBytes(PDF_CHARSET);
        StringBuilder escaped = new StringBuilder(bytes.length);
        for (byte value : bytes) {
            int character = value & 0xFF;
            if (character == '(' || character == ')' || character == '\\') {
                escaped.append('\\').append((char) character);
            } else if (character >= 32 && character <= 126) {
                escaped.append((char) character);
            } else {
                escaped.append('\\')
                    .append((char) ('0' + ((character >> 6) & 7)))
                    .append((char) ('0' + ((character >> 3) & 7)))
                    .append((char) ('0' + (character & 7)));
            }
        }
        return escaped.toString();
    }

    private static void writePdf(File file, List<byte[]> objects) throws IOException {
        ByteArrayOutputStream output = new ByteArrayOutputStream();
        writeAscii(output, "%PDF-1.4\n");
        long[] offsets = new long[objects.size()];

        for (int index = 1; index < objects.size(); index++) {
            offsets[index] = output.size();
            writeAscii(output, index + " 0 obj\n");
            output.write(objects.get(index));
            writeAscii(output, "\nendobj\n");
        }

        long crossReferenceOffset = output.size();
        writeAscii(output, "xref\n0 " + objects.size() + "\n");
        writeAscii(output, "0000000000 65535 f \n");
        for (int index = 1; index < objects.size(); index++) {
            writeAscii(output, String.format(Locale.US, "%010d 00000 n \n", offsets[index]));
        }
        writeAscii(
            output,
            "trailer\n<< /Size " + objects.size() + " /Root 1 0 R >>\n"
                + "startxref\n" + crossReferenceOffset + "\n%%EOF\n"
        );

        try (FileOutputStream fileOutput = new FileOutputStream(file)) {
            output.writeTo(fileOutput);
        }
    }

    private static byte[] ascii(String value) {
        return value.getBytes(Charset.forName("US-ASCII"));
    }

    private static void writeAscii(ByteArrayOutputStream output, String value) throws IOException {
        output.write(ascii(value));
    }
}
