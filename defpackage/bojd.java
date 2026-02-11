package defpackage;

import java.util.function.Supplier;

/* compiled from: PG */
/* loaded from: classes7.dex */
final class bojd implements Supplier {
    final /* synthetic */ bojh a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public bojd(bojh bojhVar) {
        this.a = bojhVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // java.util.function.Supplier
    public final Object get() {
        bojh bojhVar = this.a;
        axcm axcmVar = bojhVar.B;
        if (axcmVar == null || axcmVar.equals(null)) {
            return null;
        }
        return axcn.b(bojhVar.B);
    }
}
