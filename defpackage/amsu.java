package defpackage;

import android.net.Uri;
import j$.util.Objects;

/* compiled from: PG */
/* loaded from: classes6.dex */
public final /* synthetic */ class amsu {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static boolean a(amsv amsvVar) {
        return !amsvVar.e().equals(Uri.EMPTY) && Objects.equals(amsvVar.e().getAuthority(), "mms");
    }
}
