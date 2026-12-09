package z3;

import C3.l;
import K3.o;
import e1.AbstractC0672c;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.InputStreamReader;
import java.io.StringWriter;
import java.nio.ByteBuffer;
import java.nio.CharBuffer;
import java.nio.charset.Charset;
import java.nio.charset.CharsetEncoder;
import java.nio.charset.CodingErrorAction;

/* loaded from: classes.dex */
public abstract class h extends AbstractC0672c {
    public static String D(File file) {
        Charset charset = K3.a.f4666a;
        l.f(file, "<this>");
        l.f(charset, "charset");
        InputStreamReader inputStreamReader = new InputStreamReader(new FileInputStream(file), charset);
        try {
            StringWriter stringWriter = new StringWriter();
            char[] cArr = new char[8192];
            for (int read = inputStreamReader.read(cArr); read >= 0; read = inputStreamReader.read(cArr)) {
                stringWriter.write(cArr, 0, read);
            }
            String stringWriter2 = stringWriter.toString();
            l.e(stringWriter2, "toString(...)");
            e4.l.s(inputStreamReader, null);
            return stringWriter2;
        } finally {
        }
    }

    public static File E(File file) {
        int length;
        File file2;
        int r02;
        File file3 = new File("image_cache");
        String path = file3.getPath();
        l.e(path, "getPath(...)");
        char c5 = File.separatorChar;
        int r03 = o.r0(path, c5, 0, false, 4);
        if (r03 != 0) {
            length = (r03 <= 0 || path.charAt(r03 + (-1)) != ':') ? (r03 == -1 && o.o0(path, ':')) ? path.length() : 0 : r03 + 1;
        } else if (path.length() <= 1 || path.charAt(1) != c5 || (r02 = o.r0(path, c5, 2, false, 4)) < 0) {
            length = 1;
        } else {
            int r04 = o.r0(path, c5, r02 + 1, false, 4);
            length = r04 >= 0 ? r04 + 1 : path.length();
        }
        if (length > 0) {
            return file3;
        }
        String file4 = file.toString();
        l.e(file4, "toString(...)");
        if ((file4.length() == 0) || o.o0(file4, c5)) {
            file2 = new File(file4 + file3);
        } else {
            file2 = new File(file4 + c5 + file3);
        }
        return file2;
    }

    public static void F(File file, String str) {
        Charset charset = K3.a.f4666a;
        l.f(file, "<this>");
        l.f(charset, "charset");
        FileOutputStream fileOutputStream = new FileOutputStream(file);
        try {
            G(fileOutputStream, str, charset);
            e4.l.s(fileOutputStream, null);
        } finally {
        }
    }

    public static final void G(FileOutputStream fileOutputStream, String str, Charset charset) {
        if (str.length() < 16384) {
            byte[] bytes = str.getBytes(charset);
            l.e(bytes, "getBytes(...)");
            fileOutputStream.write(bytes);
            return;
        }
        CharsetEncoder newEncoder = charset.newEncoder();
        CodingErrorAction codingErrorAction = CodingErrorAction.REPLACE;
        CharsetEncoder onUnmappableCharacter = newEncoder.onMalformedInput(codingErrorAction).onUnmappableCharacter(codingErrorAction);
        CharBuffer allocate = CharBuffer.allocate(8192);
        l.c(onUnmappableCharacter);
        ByteBuffer allocate2 = ByteBuffer.allocate(8192 * ((int) Math.ceil(onUnmappableCharacter.maxBytesPerChar())));
        l.e(allocate2, "allocate(...)");
        int i5 = 0;
        int i6 = 0;
        while (i5 < str.length()) {
            int min = Math.min(8192 - i6, str.length() - i5);
            int i7 = i5 + min;
            char[] array = allocate.array();
            l.e(array, "array(...)");
            str.getChars(i5, i7, array, i6);
            allocate.limit(min + i6);
            i6 = 1;
            if (!onUnmappableCharacter.encode(allocate, allocate2, i7 == str.length()).isUnderflow()) {
                throw new IllegalStateException("Check failed.".toString());
            }
            fileOutputStream.write(allocate2.array(), 0, allocate2.position());
            if (allocate.position() != allocate.limit()) {
                allocate.put(0, allocate.get());
            } else {
                i6 = 0;
            }
            allocate.clear();
            allocate2.clear();
            i5 = i7;
        }
    }
}
