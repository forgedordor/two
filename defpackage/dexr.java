package defpackage;

import java.util.function.Function;

/* compiled from: PG */
/* loaded from: classes4.dex */
final class dexr implements eora {
    final /* synthetic */ Function a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public dexr(Function function) {
        this.a = function;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.eora
    public final void hi(Throwable th) {
        this.a.apply(th);
    }

    @Override // defpackage.eora
    public final void b(Object obj) {
    }
}
