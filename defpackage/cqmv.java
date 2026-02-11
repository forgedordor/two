package defpackage;

import android.database.Cursor;

/* compiled from: PG */
/* loaded from: classes3.dex */
public final /* synthetic */ class cqmv implements cqmy {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.cqmy
    public final Object a(Cursor cursor, int i) {
        return Long.valueOf(cursor.getLong(i));
    }
}
