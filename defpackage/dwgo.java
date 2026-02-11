package defpackage;

import com.google.common.util.concurrent.ListenableFuture;

/* compiled from: PG */
/* loaded from: classes4.dex */
public final class dwgo implements dwdz {
    private static final String a = "dwgo";

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dwdz
    public final dwdy a() {
        return new dwgz();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dwdz
    public final String b() {
        return "link_preview";
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dwdz
    public final void c(dwje dwjeVar, dwqw dwqwVar, dwhr dwhrVar) {
        dvhv.c(a, "Error, received a link preview type message which is unexpected.");
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dwdz
    public final void d(dwje dwjeVar, dwqw dwqwVar, dwhr dwhrVar) {
        dvhv.c(a, "attempt to send a message of type link preview");
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dwdz
    public final void e() {
        eork.i(true);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dwdz
    public final ListenableFuture f(dwqw dwqwVar) {
        return eork.i(dwqwVar);
    }
}
