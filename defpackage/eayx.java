package defpackage;

import android.content.ContentValues;

/* compiled from: PG */
/* loaded from: classes5.dex */
final class eayx {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    static ContentValues a(ebba ebbaVar) {
        ContentValues contentValues = new ContentValues();
        contentValues.put("observation_batch", ebbaVar.toByteArray());
        return contentValues;
    }
}
