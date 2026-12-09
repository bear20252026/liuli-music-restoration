package A1;

import android.content.ContentResolver;
import android.content.Context;
import android.content.res.AssetFileDescriptor;
import android.net.Uri;
import android.os.Bundle;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.nio.channels.FileChannel;

/* renamed from: A1.e, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0004e extends AbstractC0002c {

    /* renamed from: r, reason: collision with root package name */
    public final ContentResolver f48r;

    /* renamed from: s, reason: collision with root package name */
    public Uri f49s;

    /* renamed from: t, reason: collision with root package name */
    public AssetFileDescriptor f50t;

    /* renamed from: u, reason: collision with root package name */
    public FileInputStream f51u;

    /* renamed from: v, reason: collision with root package name */
    public long f52v;

    /* renamed from: w, reason: collision with root package name */
    public boolean f53w;

    public C0004e(Context context) {
        super(false);
        this.f48r = context.getContentResolver();
    }

    @Override // A1.InterfaceC0007h
    public final void close() {
        this.f49s = null;
        try {
            try {
                FileInputStream fileInputStream = this.f51u;
                if (fileInputStream != null) {
                    fileInputStream.close();
                }
                this.f51u = null;
                try {
                    try {
                        AssetFileDescriptor assetFileDescriptor = this.f50t;
                        if (assetFileDescriptor != null) {
                            assetFileDescriptor.close();
                        }
                    } catch (IOException e5) {
                        throw new C0011l(e5, 2000);
                    }
                } finally {
                    this.f50t = null;
                    if (this.f53w) {
                        this.f53w = false;
                        p();
                    }
                }
            } catch (IOException e6) {
                throw new C0011l(e6, 2000);
            }
        } catch (Throwable th) {
            this.f51u = null;
            try {
                try {
                    AssetFileDescriptor assetFileDescriptor2 = this.f50t;
                    if (assetFileDescriptor2 != null) {
                        assetFileDescriptor2.close();
                    }
                    this.f50t = null;
                    if (this.f53w) {
                        this.f53w = false;
                        p();
                    }
                    throw th;
                } catch (IOException e7) {
                    throw new C0011l(e7, 2000);
                }
            } finally {
                this.f50t = null;
                if (this.f53w) {
                    this.f53w = false;
                    p();
                }
            }
        }
    }

    @Override // A1.InterfaceC0007h
    public final long g(o oVar) {
        AssetFileDescriptor openAssetFileDescriptor;
        try {
            Uri normalizeScheme = oVar.f83a.normalizeScheme();
            this.f49s = normalizeScheme;
            q();
            boolean equals = "content".equals(normalizeScheme.getScheme());
            ContentResolver contentResolver = this.f48r;
            if (equals) {
                Bundle bundle = new Bundle();
                bundle.putBoolean("android.provider.extra.ACCEPT_ORIGINAL_MEDIA_FORMAT", true);
                openAssetFileDescriptor = contentResolver.openTypedAssetFileDescriptor(normalizeScheme, "*/*", bundle);
            } else {
                openAssetFileDescriptor = contentResolver.openAssetFileDescriptor(normalizeScheme, "r");
            }
            this.f50t = openAssetFileDescriptor;
            if (openAssetFileDescriptor == null) {
                throw new C0011l(new IOException("Could not open file descriptor for: " + normalizeScheme), 2000);
            }
            long length = openAssetFileDescriptor.getLength();
            FileInputStream fileInputStream = new FileInputStream(openAssetFileDescriptor.getFileDescriptor());
            this.f51u = fileInputStream;
            long j5 = oVar.f88f;
            if (length != -1 && j5 > length) {
                throw new C0011l((Throwable) null, 2008);
            }
            long startOffset = openAssetFileDescriptor.getStartOffset();
            long skip = fileInputStream.skip(startOffset + j5) - startOffset;
            if (skip != j5) {
                throw new C0011l((Throwable) null, 2008);
            }
            if (length == -1) {
                FileChannel channel = fileInputStream.getChannel();
                long size = channel.size();
                if (size == 0) {
                    this.f52v = -1L;
                } else {
                    long position = size - channel.position();
                    this.f52v = position;
                    if (position < 0) {
                        throw new C0011l((Throwable) null, 2008);
                    }
                }
            } else {
                long j6 = length - skip;
                this.f52v = j6;
                if (j6 < 0) {
                    throw new C0011l((Throwable) null, 2008);
                }
            }
            long j7 = oVar.f89g;
            if (j7 != -1) {
                long j8 = this.f52v;
                this.f52v = j8 == -1 ? j7 : Math.min(j8, j7);
            }
            this.f53w = true;
            r(oVar);
            return j7 != -1 ? j7 : this.f52v;
        } catch (C0003d e5) {
            throw e5;
        } catch (IOException e6) {
            throw new C0011l(e6, e6 instanceof FileNotFoundException ? 2005 : 2000);
        }
    }

    @Override // A1.InterfaceC0007h
    public final Uri h() {
        return this.f49s;
    }

    @Override // u1.InterfaceC1523j
    public final int n(byte[] bArr, int i5, int i6) {
        if (i6 == 0) {
            return 0;
        }
        long j5 = this.f52v;
        if (j5 == 0) {
            return -1;
        }
        if (j5 != -1) {
            try {
                i6 = (int) Math.min(j5, i6);
            } catch (IOException e5) {
                throw new C0011l(e5, 2000);
            }
        }
        FileInputStream fileInputStream = this.f51u;
        int i7 = x1.y.f16720a;
        int read = fileInputStream.read(bArr, i5, i6);
        if (read == -1) {
            return -1;
        }
        long j6 = this.f52v;
        if (j6 != -1) {
            this.f52v = j6 - read;
        }
        k(read);
        return read;
    }
}
