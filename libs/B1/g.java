package B1;

import android.content.ContentValues;
import android.database.Cursor;
import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;
import java.io.IOException;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Set;
import z1.InterfaceC1858a;

/* loaded from: classes.dex */
public final class g {

    /* renamed from: c, reason: collision with root package name */
    public static final String[] f377c = {"name", "length", "last_touch_timestamp"};

    /* renamed from: a, reason: collision with root package name */
    public final Object f378a;

    /* renamed from: b, reason: collision with root package name */
    public Serializable f379b;

    public g() {
        this.f378a = new HashMap();
        this.f379b = new ArrayList();
    }

    public void a(Object obj, String str) {
        HashMap hashMap = (HashMap) this.f378a;
        obj.getClass();
        hashMap.put(str, obj);
        ((ArrayList) this.f379b).remove(str);
    }

    public HashMap b() {
        try {
            ((String) this.f379b).getClass();
            Cursor query = ((InterfaceC1858a) this.f378a).getReadableDatabase().query((String) this.f379b, f377c, null, null, null, null, null);
            try {
                HashMap hashMap = new HashMap(query.getCount());
                while (query.moveToNext()) {
                    String string = query.getString(0);
                    string.getClass();
                    hashMap.put(string, new f(query.getLong(1), query.getLong(2)));
                }
                query.close();
                return hashMap;
            } finally {
            }
        } catch (SQLException e5) {
            throw new IOException(e5);
        }
    }

    public void c(long j5) {
        InterfaceC1858a interfaceC1858a = (InterfaceC1858a) this.f378a;
        try {
            String hexString = Long.toHexString(j5);
            this.f379b = "ExoPlayerCacheFileMetadata" + hexString;
            if (z1.c.a(interfaceC1858a.getReadableDatabase(), 2, hexString) != 1) {
                SQLiteDatabase writableDatabase = interfaceC1858a.getWritableDatabase();
                writableDatabase.beginTransactionNonExclusive();
                try {
                    z1.c.b(writableDatabase, 2, hexString);
                    writableDatabase.execSQL("DROP TABLE IF EXISTS " + ((String) this.f379b));
                    writableDatabase.execSQL("CREATE TABLE " + ((String) this.f379b) + " (name TEXT PRIMARY KEY NOT NULL,length INTEGER NOT NULL,last_touch_timestamp INTEGER NOT NULL)");
                    writableDatabase.setTransactionSuccessful();
                    writableDatabase.endTransaction();
                } catch (Throwable th) {
                    writableDatabase.endTransaction();
                    throw th;
                }
            }
        } catch (SQLException e5) {
            throw new IOException(e5);
        }
    }

    public void d(Set set) {
        ((String) this.f379b).getClass();
        try {
            SQLiteDatabase writableDatabase = ((InterfaceC1858a) this.f378a).getWritableDatabase();
            writableDatabase.beginTransactionNonExclusive();
            try {
                Iterator it = set.iterator();
                while (it.hasNext()) {
                    writableDatabase.delete((String) this.f379b, "name = ?", new String[]{(String) it.next()});
                }
                writableDatabase.setTransactionSuccessful();
                writableDatabase.endTransaction();
            } catch (Throwable th) {
                writableDatabase.endTransaction();
                throw th;
            }
        } catch (SQLException e5) {
            throw new IOException(e5);
        }
    }

    public void e(long j5, long j6, String str) {
        ((String) this.f379b).getClass();
        try {
            SQLiteDatabase writableDatabase = ((InterfaceC1858a) this.f378a).getWritableDatabase();
            ContentValues contentValues = new ContentValues();
            contentValues.put("name", str);
            contentValues.put("length", Long.valueOf(j5));
            contentValues.put("last_touch_timestamp", Long.valueOf(j6));
            writableDatabase.replaceOrThrow((String) this.f379b, null, contentValues);
        } catch (SQLException e5) {
            throw new IOException(e5);
        }
    }

    public g(z1.b bVar) {
        this.f378a = bVar;
    }
}
