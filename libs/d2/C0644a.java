package d2;

import b3.AbstractC0545d;
import java.nio.ByteBuffer;
import java.nio.charset.CharacterCodingException;
import java.nio.charset.CharsetDecoder;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import u1.L;

/* renamed from: d2.a, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0644a extends E3.a {

    /* renamed from: l, reason: collision with root package name */
    public static final Pattern f9163l = Pattern.compile("(.+?)='(.*?)';", 32);

    /* renamed from: j, reason: collision with root package name */
    public final CharsetDecoder f9164j = AbstractC0545d.f8670c.newDecoder();

    /* renamed from: k, reason: collision with root package name */
    public final CharsetDecoder f9165k = AbstractC0545d.f8669b.newDecoder();

    @Override // E3.a
    public final L L(Z1.a aVar, ByteBuffer byteBuffer) {
        String str;
        CharsetDecoder charsetDecoder = this.f9165k;
        CharsetDecoder charsetDecoder2 = this.f9164j;
        String str2 = null;
        try {
            str = charsetDecoder2.decode(byteBuffer).toString();
        } catch (CharacterCodingException unused) {
            try {
                String charBuffer = charsetDecoder.decode(byteBuffer).toString();
                charsetDecoder.reset();
                byteBuffer.rewind();
                str = charBuffer;
            } catch (CharacterCodingException unused2) {
                charsetDecoder.reset();
                byteBuffer.rewind();
                str = null;
            } catch (Throwable th) {
                charsetDecoder.reset();
                byteBuffer.rewind();
                throw th;
            }
        } finally {
            charsetDecoder2.reset();
            byteBuffer.rewind();
        }
        byte[] bArr = new byte[byteBuffer.limit()];
        byteBuffer.get(bArr);
        if (str == null) {
            return new L(new c(null, null, bArr));
        }
        Matcher matcher = f9163l.matcher(str);
        String str3 = null;
        for (int i5 = 0; matcher.find(i5); i5 = matcher.end()) {
            String group = matcher.group(1);
            String group2 = matcher.group(2);
            if (group != null) {
                String D4 = android.support.v4.media.session.b.D(group);
                D4.getClass();
                if (D4.equals("streamurl")) {
                    str3 = group2;
                } else if (D4.equals("streamtitle")) {
                    str2 = group2;
                }
            }
        }
        return new L(new c(str2, str3, bArr));
    }
}
