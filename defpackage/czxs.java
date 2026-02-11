package defpackage;

/* compiled from: PG */
/* loaded from: classes3.dex */
final class czxs implements eora {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.eora
    public final /* bridge */ /* synthetic */ void b(Object obj) {
        if (((Boolean) obj).booleanValue()) {
            return;
        }
        czxv.a.r("The reminder was not removed successfully by reminder snackbar");
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.eora
    public final void hi(Throwable th) {
        czxv.a.o("Failed to remove reminder by reminder snackbar", th);
    }
}
