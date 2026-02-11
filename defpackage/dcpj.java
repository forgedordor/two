package defpackage;

import android.database.Cursor;

/* compiled from: PG */
/* loaded from: classes3.dex */
public final class dcpj {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static final String a(Cursor cursor) {
        try {
            return cursor.getString(cursor.getColumnIndexOrThrow("data1"));
        } catch (IllegalArgumentException unused) {
            return null;
        }
    }
}
