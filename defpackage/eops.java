package defpackage;

/* compiled from: PG */
/* loaded from: classes5.dex */
public final class eops {
    public final eopm a = new eopm();
    public final ekgb b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Multi-variable search result rejected for r0v3, resolved type: E */
    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ eops(Iterable iterable) {
        this.b = ekgb.j(iterable);
        ekqh it = ((ekgb) iterable).iterator();
        while (it.hasNext()) {
            eopy eopyVar = (eopy) it.next();
            eopm eopmVar = this.a;
            eorz eorzVar = eopy.a;
            eopyVar.i(eopmVar);
        }
    }
}
