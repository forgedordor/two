package defpackage;

/* compiled from: PG */
/* loaded from: classes3.dex */
final class czxu implements eora {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.eora
    public final /* bridge */ /* synthetic */ void b(Object obj) {
        if (((Boolean) obj).booleanValue()) {
            return;
        }
        czxv.a.r("The reminder was not updated successfully by reminder snackbar");
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.eora
    public final void hi(Throwable th) {
        czxv.a.o("Failed to update reminder by reminder snackbar", th);
    }
}
