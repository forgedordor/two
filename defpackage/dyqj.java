package defpackage;

import android.os.Looper;

/* compiled from: PG */
/* loaded from: classes4.dex */
public final class dyqj {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static void a(lvy lvyVar, Object obj) {
        if (Looper.myLooper() == Looper.getMainLooper()) {
            lvyVar.m(obj);
        } else {
            lvyVar.j(obj);
        }
    }
}
