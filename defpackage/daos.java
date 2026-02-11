package defpackage;

import android.content.ContentUris;
import android.net.Uri;

/* compiled from: PG */
/* loaded from: classes3.dex */
public final /* synthetic */ class daos {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static Uri a(Uri uri, Uri uri2) {
        if (uri == null || uri2 == null) {
            return null;
        }
        return ContentUris.withAppendedId(uri2, ContentUris.parseId(uri));
    }
}
