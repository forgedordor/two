package defpackage;

import com.google.android.rcs.client.messaging.data.ContentType;

/* compiled from: PG */
/* loaded from: classes5.dex */
public final class efog extends efoc {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public efog(ContentType contentType, String str) {
        super("Unexpected Content-type: '" + contentType.toString() + "'. " + str);
    }
}
