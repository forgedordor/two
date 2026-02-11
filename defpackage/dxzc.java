package defpackage;

/* compiled from: PG */
/* loaded from: classes4.dex */
public abstract class dxzc implements Comparable {
    public abstract ejwi a();

    public abstract ejwi b();

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Method merged with bridge method: compareTo(Ljava/lang/Object;)I */
    @Override // java.lang.Comparable
    /* renamed from: c, reason: merged with bridge method [inline-methods] */
    public final int compareTo(dxzc dxzcVar) {
        return ekno.a.a().compare((Comparable) a().f(), (Comparable) dxzcVar.a().f());
    }
}
