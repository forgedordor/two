package defpackage;

import android.os.Trace;

/* compiled from: PG */
/* loaded from: classes5.dex */
final class eifj {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static void a(eifn eifnVar) {
        Trace.beginSection(eidc.n(eifnVar.d()));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    static void b(eifn eifnVar) {
        if (d(eifnVar) || eifnVar.a() == null) {
            Trace.beginSection(eifnVar.e());
            a(eifnVar);
        } else {
            b(eifnVar.a());
            a(eifnVar);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    static void c(eifn eifnVar) {
        if (d(eifnVar) || eifnVar.a() == null) {
            Trace.endSection();
            Trace.endSection();
        } else {
            Trace.endSection();
            c(eifnVar.a());
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static boolean d(eifn eifnVar) {
        return eifnVar.f() != Thread.currentThread();
    }
}
