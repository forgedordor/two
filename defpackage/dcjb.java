package defpackage;

import com.google.android.gms.common.api.Status;

/* compiled from: PG */
/* loaded from: classes3.dex */
public final class dcjb {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static void a(Status status, defr defrVar) {
        b(status, null, defrVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static void b(Status status, Object obj, defr defrVar) {
        if (status.d()) {
            defrVar.b(obj);
        } else {
            defrVar.a(dcjq.a(status));
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static void c(Status status, Object obj, defr defrVar) {
        if (status.d()) {
            defrVar.d(obj);
        } else {
            defrVar.c(dcjq.a(status));
        }
    }
}
