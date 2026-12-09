package B1;

import android.content.ContentValues;
import android.database.Cursor;
import android.database.DatabaseUtils;
import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteException;
import android.util.SparseArray;
import f1.AbstractC0703a;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import java.util.HashMap;
import java.util.Iterator;
import x1.y;
import z1.InterfaceC1858a;

/* loaded from: classes.dex */
public final class m implements o {

    /* renamed from: e, reason: collision with root package name */
    public static final String[] f401e = {"id", "key", "metadata"};

    /* renamed from: a, reason: collision with root package name */
    public final InterfaceC1858a f402a;

    /* renamed from: b, reason: collision with root package name */
    public final SparseArray f403b = new SparseArray();

    /* renamed from: c, reason: collision with root package name */
    public String f404c;

    /* renamed from: d, reason: collision with root package name */
    public String f405d;

    public m(z1.b bVar) {
        this.f402a = bVar;
    }

    @Override // B1.o
    public final void a(l lVar) {
        this.f403b.put(lVar.f396a, lVar);
    }

    @Override // B1.o
    public final boolean b() {
        try {
            SQLiteDatabase readableDatabase = this.f402a.getReadableDatabase();
            String str = this.f404c;
            str.getClass();
            return z1.c.a(readableDatabase, 1, str) != -1;
        } catch (SQLException e5) {
            throw new IOException(e5);
        }
    }

    @Override // B1.o
    public final void c(HashMap hashMap) {
        SparseArray sparseArray = this.f403b;
        if (sparseArray.size() == 0) {
            return;
        }
        try {
            SQLiteDatabase writableDatabase = this.f402a.getWritableDatabase();
            writableDatabase.beginTransactionNonExclusive();
            for (int i5 = 0; i5 < sparseArray.size(); i5++) {
                try {
                    l lVar = (l) sparseArray.valueAt(i5);
                    if (lVar == null) {
                        int keyAt = sparseArray.keyAt(i5);
                        String str = this.f405d;
                        str.getClass();
                        writableDatabase.delete(str, "id = ?", new String[]{Integer.toString(keyAt)});
                    } else {
                        i(writableDatabase, lVar);
                    }
                } catch (Throwable th) {
                    writableDatabase.endTransaction();
                    throw th;
                }
            }
            writableDatabase.setTransactionSuccessful();
            sparseArray.clear();
            writableDatabase.endTransaction();
        } catch (SQLException e5) {
            throw new IOException(e5);
        }
    }

    @Override // B1.o
    public final void d(HashMap hashMap) {
        try {
            SQLiteDatabase writableDatabase = this.f402a.getWritableDatabase();
            writableDatabase.beginTransactionNonExclusive();
            try {
                j(writableDatabase);
                Iterator it = hashMap.values().iterator();
                while (it.hasNext()) {
                    i(writableDatabase, (l) it.next());
                }
                writableDatabase.setTransactionSuccessful();
                this.f403b.clear();
                writableDatabase.endTransaction();
            } catch (Throwable th) {
                writableDatabase.endTransaction();
                throw th;
            }
        } catch (SQLException e5) {
            throw new IOException(e5);
        }
    }

    @Override // B1.o
    public final void e(long j5) {
        String hexString = Long.toHexString(j5);
        this.f404c = hexString;
        this.f405d = AbstractC0703a.h("ExoPlayerCacheIndex", hexString);
    }

    @Override // B1.o
    public final void f(l lVar, boolean z4) {
        SparseArray sparseArray = this.f403b;
        int i5 = lVar.f396a;
        if (z4) {
            sparseArray.delete(i5);
        } else {
            sparseArray.put(i5, null);
        }
    }

    @Override // B1.o
    public final void g(HashMap hashMap, SparseArray sparseArray) {
        InterfaceC1858a interfaceC1858a = this.f402a;
        x1.c.i(this.f403b.size() == 0);
        try {
            SQLiteDatabase readableDatabase = interfaceC1858a.getReadableDatabase();
            String str = this.f404c;
            str.getClass();
            if (z1.c.a(readableDatabase, 1, str) != 1) {
                SQLiteDatabase writableDatabase = interfaceC1858a.getWritableDatabase();
                writableDatabase.beginTransactionNonExclusive();
                try {
                    j(writableDatabase);
                    writableDatabase.setTransactionSuccessful();
                    writableDatabase.endTransaction();
                } catch (Throwable th) {
                    writableDatabase.endTransaction();
                    throw th;
                }
            }
            SQLiteDatabase readableDatabase2 = interfaceC1858a.getReadableDatabase();
            String str2 = this.f405d;
            str2.getClass();
            Cursor query = readableDatabase2.query(str2, f401e, null, null, null, null, null);
            while (query.moveToNext()) {
                try {
                    int i5 = query.getInt(0);
                    String string = query.getString(1);
                    string.getClass();
                    hashMap.put(string, new l(i5, string, B0.b.a(new DataInputStream(new ByteArrayInputStream(query.getBlob(2))))));
                    sparseArray.put(i5, string);
                } finally {
                }
            }
            query.close();
        } catch (SQLiteException e5) {
            hashMap.clear();
            sparseArray.clear();
            throw new IOException(e5);
        }
    }

    @Override // B1.o
    public final void h() {
        InterfaceC1858a interfaceC1858a = this.f402a;
        String str = this.f404c;
        str.getClass();
        try {
            String concat = "ExoPlayerCacheIndex".concat(str);
            SQLiteDatabase writableDatabase = interfaceC1858a.getWritableDatabase();
            writableDatabase.beginTransactionNonExclusive();
            try {
                int i5 = z1.c.f17733a;
                try {
                    int i6 = y.f16720a;
                    if (DatabaseUtils.queryNumEntries(writableDatabase, "sqlite_master", "tbl_name = ?", new String[]{"ExoPlayerVersions"}) > 0) {
                        writableDatabase.delete("ExoPlayerVersions", "feature = ? AND instance_uid = ?", new String[]{Integer.toString(1), str});
                    }
                    writableDatabase.execSQL("DROP TABLE IF EXISTS " + concat);
                    writableDatabase.setTransactionSuccessful();
                } catch (SQLException e5) {
                    throw new IOException(e5);
                }
            } finally {
                writableDatabase.endTransaction();
            }
        } catch (SQLException e6) {
            throw new IOException(e6);
        }
    }

    public final void i(SQLiteDatabase sQLiteDatabase, l lVar) {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        B0.b.b(lVar.f400e, new DataOutputStream(byteArrayOutputStream));
        byte[] byteArray = byteArrayOutputStream.toByteArray();
        ContentValues contentValues = new ContentValues();
        contentValues.put("id", Integer.valueOf(lVar.f396a));
        contentValues.put("key", lVar.f397b);
        contentValues.put("metadata", byteArray);
        String str = this.f405d;
        str.getClass();
        sQLiteDatabase.replaceOrThrow(str, null, contentValues);
    }

    public final void j(SQLiteDatabase sQLiteDatabase) {
        String str = this.f404c;
        str.getClass();
        z1.c.b(sQLiteDatabase, 1, str);
        String str2 = this.f405d;
        str2.getClass();
        sQLiteDatabase.execSQL("DROP TABLE IF EXISTS ".concat(str2));
        sQLiteDatabase.execSQL("CREATE TABLE " + this.f405d + " (id INTEGER PRIMARY KEY NOT NULL,key TEXT NOT NULL,metadata BLOB NOT NULL)");
    }
}
