package A1;

import android.content.Context;
import android.content.pm.PackageManager;
import android.content.res.AssetFileDescriptor;
import android.content.res.Resources;
import android.net.Uri;
import android.text.TextUtils;
import java.io.EOFException;
import java.io.FileInputStream;
import java.io.IOException;
import java.nio.channels.FileChannel;
import java.util.List;

/* loaded from: classes.dex */
public final class F extends AbstractC0002c {

    /* renamed from: r, reason: collision with root package name */
    public final Context f14r;

    /* renamed from: s, reason: collision with root package name */
    public o f15s;

    /* renamed from: t, reason: collision with root package name */
    public AssetFileDescriptor f16t;

    /* renamed from: u, reason: collision with root package name */
    public FileInputStream f17u;

    /* renamed from: v, reason: collision with root package name */
    public long f18v;

    /* renamed from: w, reason: collision with root package name */
    public boolean f19w;

    public F(Context context) {
        super(false);
        this.f14r = context.getApplicationContext();
    }

    @Deprecated
    public static Uri buildRawResourceUri(int i5) {
        return Uri.parse("rawresource:///" + i5);
    }

    @Override // A1.InterfaceC0007h
    public final void close() {
        this.f15s = null;
        try {
            try {
                FileInputStream fileInputStream = this.f17u;
                if (fileInputStream != null) {
                    fileInputStream.close();
                }
                this.f17u = null;
                try {
                    try {
                        AssetFileDescriptor assetFileDescriptor = this.f16t;
                        if (assetFileDescriptor != null) {
                            assetFileDescriptor.close();
                        }
                    } catch (IOException e5) {
                        throw new C0011l(2000, null, e5);
                    }
                } finally {
                    this.f16t = null;
                    if (this.f19w) {
                        this.f19w = false;
                        p();
                    }
                }
            } catch (IOException e6) {
                throw new C0011l(2000, null, e6);
            }
        } catch (Throwable th) {
            this.f17u = null;
            try {
                try {
                    AssetFileDescriptor assetFileDescriptor2 = this.f16t;
                    if (assetFileDescriptor2 != null) {
                        assetFileDescriptor2.close();
                    }
                    this.f16t = null;
                    if (this.f19w) {
                        this.f19w = false;
                        p();
                    }
                    throw th;
                } catch (IOException e7) {
                    throw new C0011l(2000, null, e7);
                }
            } finally {
                this.f16t = null;
                if (this.f19w) {
                    this.f19w = false;
                    p();
                }
            }
        }
    }

    @Override // A1.InterfaceC0007h
    public final long g(o oVar) {
        Resources resourcesForApplication;
        int parseInt;
        int i5;
        Resources resources;
        this.f15s = oVar;
        q();
        Uri normalizeScheme = oVar.f83a.normalizeScheme();
        boolean equals = TextUtils.equals("rawresource", normalizeScheme.getScheme());
        Context context = this.f14r;
        if (equals) {
            resources = context.getResources();
            List<String> pathSegments = normalizeScheme.getPathSegments();
            if (pathSegments.size() != 1) {
                throw new C0011l(2000, "rawresource:// URI must have exactly one path element, found " + pathSegments.size(), null);
            }
            try {
                i5 = Integer.parseInt(pathSegments.get(0));
            } catch (NumberFormatException unused) {
                throw new C0011l(1004, "Resource identifier must be an integer.", null);
            }
        } else {
            if (!TextUtils.equals("android.resource", normalizeScheme.getScheme())) {
                throw new C0011l(1004, "Unsupported URI scheme (" + normalizeScheme.getScheme() + "). Only android.resource is supported.", null);
            }
            String path = normalizeScheme.getPath();
            path.getClass();
            if (path.startsWith("/")) {
                path = path.substring(1);
            }
            String packageName = TextUtils.isEmpty(normalizeScheme.getHost()) ? context.getPackageName() : normalizeScheme.getHost();
            if (packageName.equals(context.getPackageName())) {
                resourcesForApplication = context.getResources();
            } else {
                try {
                    resourcesForApplication = context.getPackageManager().getResourcesForApplication(packageName);
                } catch (PackageManager.NameNotFoundException e5) {
                    throw new C0011l(2005, "Package in android.resource:// URI not found. Check http://g.co/dev/packagevisibility.", e5);
                }
            }
            if (path.matches("\\d+")) {
                try {
                    parseInt = Integer.parseInt(path);
                } catch (NumberFormatException unused2) {
                    throw new C0011l(1004, "Resource identifier must be an integer.", null);
                }
            } else {
                parseInt = resourcesForApplication.getIdentifier(B1.s.t(packageName, ":", path), "raw", null);
                if (parseInt == 0) {
                    throw new C0011l(2005, "Resource not found.", null);
                }
            }
            i5 = parseInt;
            resources = resourcesForApplication;
        }
        try {
            AssetFileDescriptor openRawResourceFd = resources.openRawResourceFd(i5);
            if (openRawResourceFd == null) {
                throw new C0011l(2000, "Resource is compressed: " + normalizeScheme, null);
            }
            this.f16t = openRawResourceFd;
            long length = openRawResourceFd.getLength();
            FileInputStream fileInputStream = new FileInputStream(this.f16t.getFileDescriptor());
            this.f17u = fileInputStream;
            long j5 = oVar.f88f;
            try {
                if (length != -1 && j5 > length) {
                    throw new C0011l(2008, null, null);
                }
                long startOffset = this.f16t.getStartOffset();
                long skip = fileInputStream.skip(startOffset + j5) - startOffset;
                if (skip != j5) {
                    throw new C0011l(2008, null, null);
                }
                if (length == -1) {
                    FileChannel channel = fileInputStream.getChannel();
                    if (channel.size() == 0) {
                        this.f18v = -1L;
                    } else {
                        long size = channel.size() - channel.position();
                        this.f18v = size;
                        if (size < 0) {
                            throw new C0011l(2008, null, null);
                        }
                    }
                } else {
                    long j6 = length - skip;
                    this.f18v = j6;
                    if (j6 < 0) {
                        throw new C0011l(2008);
                    }
                }
                long j7 = oVar.f89g;
                if (j7 != -1) {
                    long j8 = this.f18v;
                    this.f18v = j8 == -1 ? j7 : Math.min(j8, j7);
                }
                this.f19w = true;
                r(oVar);
                return j7 != -1 ? j7 : this.f18v;
            } catch (E e6) {
                throw e6;
            } catch (IOException e7) {
                throw new C0011l(2000, null, e7);
            }
        } catch (Resources.NotFoundException e8) {
            throw new C0011l(2005, null, e8);
        }
    }

    @Override // A1.InterfaceC0007h
    public final Uri h() {
        o oVar = this.f15s;
        if (oVar != null) {
            return oVar.f83a;
        }
        return null;
    }

    @Override // u1.InterfaceC1523j
    public final int n(byte[] bArr, int i5, int i6) {
        if (i6 == 0) {
            return 0;
        }
        long j5 = this.f18v;
        if (j5 == 0) {
            return -1;
        }
        if (j5 != -1) {
            try {
                i6 = (int) Math.min(j5, i6);
            } catch (IOException e5) {
                throw new C0011l(2000, null, e5);
            }
        }
        FileInputStream fileInputStream = this.f17u;
        int i7 = x1.y.f16720a;
        int read = fileInputStream.read(bArr, i5, i6);
        if (read == -1) {
            if (this.f18v == -1) {
                return -1;
            }
            throw new C0011l(2000, "End of stream reached having not read sufficient data.", new EOFException());
        }
        long j6 = this.f18v;
        if (j6 != -1) {
            this.f18v = j6 - read;
        }
        k(read);
        return read;
    }
}
