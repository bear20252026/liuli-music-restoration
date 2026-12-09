package o1;

import B1.s;
import android.util.Log;
import java.io.ByteArrayInputStream;
import java.io.DataInput;
import java.io.DataInputStream;
import java.io.EOFException;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteOrder;

/* renamed from: o1.b, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public class C1216b extends InputStream implements DataInput {

    /* renamed from: n, reason: collision with root package name */
    public final DataInputStream f12990n;

    /* renamed from: o, reason: collision with root package name */
    public int f12991o;

    /* renamed from: p, reason: collision with root package name */
    public ByteOrder f12992p;

    /* renamed from: q, reason: collision with root package name */
    public byte[] f12993q;

    /* renamed from: r, reason: collision with root package name */
    public final int f12994r;

    public C1216b(byte[] bArr) {
        this(new ByteArrayInputStream(bArr), ByteOrder.BIG_ENDIAN);
        this.f12994r = bArr.length;
    }

    @Override // java.io.InputStream
    public final int available() {
        return this.f12990n.available();
    }

    public final void b(int i5) {
        int i6 = 0;
        while (i6 < i5) {
            DataInputStream dataInputStream = this.f12990n;
            int i7 = i5 - i6;
            int skip = (int) dataInputStream.skip(i7);
            if (skip <= 0) {
                if (this.f12993q == null) {
                    this.f12993q = new byte[8192];
                }
                skip = dataInputStream.read(this.f12993q, 0, Math.min(8192, i7));
                if (skip == -1) {
                    throw new EOFException(s.g("Reached EOF while skipping ", i5, " bytes."));
                }
            }
            i6 += skip;
        }
        this.f12991o += i6;
    }

    @Override // java.io.InputStream
    public final void mark(int i5) {
        throw new UnsupportedOperationException("Mark is currently unsupported");
    }

    @Override // java.io.InputStream
    public final int read() {
        this.f12991o++;
        return this.f12990n.read();
    }

    @Override // java.io.DataInput
    public final boolean readBoolean() {
        this.f12991o++;
        return this.f12990n.readBoolean();
    }

    @Override // java.io.DataInput
    public final byte readByte() {
        this.f12991o++;
        int read = this.f12990n.read();
        if (read >= 0) {
            return (byte) read;
        }
        throw new EOFException();
    }

    @Override // java.io.DataInput
    public final char readChar() {
        this.f12991o += 2;
        return this.f12990n.readChar();
    }

    @Override // java.io.DataInput
    public final double readDouble() {
        return Double.longBitsToDouble(readLong());
    }

    @Override // java.io.DataInput
    public final float readFloat() {
        return Float.intBitsToFloat(readInt());
    }

    @Override // java.io.DataInput
    public final void readFully(byte[] bArr, int i5, int i6) {
        this.f12991o += i6;
        this.f12990n.readFully(bArr, i5, i6);
    }

    @Override // java.io.DataInput
    public final int readInt() {
        this.f12991o += 4;
        DataInputStream dataInputStream = this.f12990n;
        int read = dataInputStream.read();
        int read2 = dataInputStream.read();
        int read3 = dataInputStream.read();
        int read4 = dataInputStream.read();
        if ((read | read2 | read3 | read4) < 0) {
            throw new EOFException();
        }
        ByteOrder byteOrder = this.f12992p;
        if (byteOrder == ByteOrder.LITTLE_ENDIAN) {
            return (read4 << 24) + (read3 << 16) + (read2 << 8) + read;
        }
        if (byteOrder == ByteOrder.BIG_ENDIAN) {
            return (read << 24) + (read2 << 16) + (read3 << 8) + read4;
        }
        throw new IOException("Invalid byte order: " + this.f12992p);
    }

    @Override // java.io.DataInput
    public final String readLine() {
        Log.d("ExifInterface", "Currently unsupported");
        return null;
    }

    @Override // java.io.DataInput
    public final long readLong() {
        this.f12991o += 8;
        DataInputStream dataInputStream = this.f12990n;
        int read = dataInputStream.read();
        int read2 = dataInputStream.read();
        int read3 = dataInputStream.read();
        int read4 = dataInputStream.read();
        int read5 = dataInputStream.read();
        int read6 = dataInputStream.read();
        int read7 = dataInputStream.read();
        int read8 = dataInputStream.read();
        if ((read | read2 | read3 | read4 | read5 | read6 | read7 | read8) < 0) {
            throw new EOFException();
        }
        ByteOrder byteOrder = this.f12992p;
        if (byteOrder == ByteOrder.LITTLE_ENDIAN) {
            return (read8 << 56) + (read7 << 48) + (read6 << 40) + (read5 << 32) + (read4 << 24) + (read3 << 16) + (read2 << 8) + read;
        }
        if (byteOrder == ByteOrder.BIG_ENDIAN) {
            return (read << 56) + (read2 << 48) + (read3 << 40) + (read4 << 32) + (read5 << 24) + (read6 << 16) + (read7 << 8) + read8;
        }
        throw new IOException("Invalid byte order: " + this.f12992p);
    }

    @Override // java.io.DataInput
    public final short readShort() {
        this.f12991o += 2;
        DataInputStream dataInputStream = this.f12990n;
        int read = dataInputStream.read();
        int read2 = dataInputStream.read();
        if ((read | read2) < 0) {
            throw new EOFException();
        }
        ByteOrder byteOrder = this.f12992p;
        if (byteOrder == ByteOrder.LITTLE_ENDIAN) {
            return (short) ((read2 << 8) + read);
        }
        if (byteOrder == ByteOrder.BIG_ENDIAN) {
            return (short) ((read << 8) + read2);
        }
        throw new IOException("Invalid byte order: " + this.f12992p);
    }

    @Override // java.io.DataInput
    public final String readUTF() {
        this.f12991o += 2;
        return this.f12990n.readUTF();
    }

    @Override // java.io.DataInput
    public final int readUnsignedByte() {
        this.f12991o++;
        return this.f12990n.readUnsignedByte();
    }

    @Override // java.io.DataInput
    public final int readUnsignedShort() {
        this.f12991o += 2;
        DataInputStream dataInputStream = this.f12990n;
        int read = dataInputStream.read();
        int read2 = dataInputStream.read();
        if ((read | read2) < 0) {
            throw new EOFException();
        }
        ByteOrder byteOrder = this.f12992p;
        if (byteOrder == ByteOrder.LITTLE_ENDIAN) {
            return (read2 << 8) + read;
        }
        if (byteOrder == ByteOrder.BIG_ENDIAN) {
            return (read << 8) + read2;
        }
        throw new IOException("Invalid byte order: " + this.f12992p);
    }

    @Override // java.io.InputStream
    public final void reset() {
        throw new UnsupportedOperationException("Reset is currently unsupported");
    }

    @Override // java.io.DataInput
    public final int skipBytes(int i5) {
        throw new UnsupportedOperationException("skipBytes is currently unsupported");
    }

    public C1216b(InputStream inputStream) {
        this(inputStream, ByteOrder.BIG_ENDIAN);
    }

    @Override // java.io.InputStream
    public final int read(byte[] bArr, int i5, int i6) {
        int read = this.f12990n.read(bArr, i5, i6);
        this.f12991o += read;
        return read;
    }

    @Override // java.io.DataInput
    public final void readFully(byte[] bArr) {
        this.f12991o += bArr.length;
        this.f12990n.readFully(bArr);
    }

    public C1216b(InputStream inputStream, ByteOrder byteOrder) {
        DataInputStream dataInputStream = new DataInputStream(inputStream);
        this.f12990n = dataInputStream;
        dataInputStream.mark(0);
        this.f12991o = 0;
        this.f12992p = byteOrder;
        this.f12994r = inputStream instanceof C1216b ? ((C1216b) inputStream).f12994r : -1;
    }
}
