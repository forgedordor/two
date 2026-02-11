package defpackage;

import android.content.Context;
import android.provider.ContactsContract;

/* compiled from: PG */
/* loaded from: classes3.dex */
public final class cqjf extends bacf {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public cqjf(Context context, String[] strArr, String str, boolean z) {
        super(context, z ? ContactsContract.Contacts.CONTENT_STREQUENT_URI.buildUpon().appendQueryParameter("strequent_phone_only", "true").build() : ContactsContract.Contacts.CONTENT_STREQUENT_URI, strArr, str, null, null);
    }
}
