package defpackage;

/* compiled from: PG */
/* loaded from: classes4.dex */
public final class dnmm extends ThreadLocal {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Method merged with bridge method: get()Ljava/lang/Object; */
    @Override // java.lang.ThreadLocal
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public final StringBuilder get() {
        Object obj = super.get();
        obj.getClass();
        StringBuilder sb = (StringBuilder) obj;
        sb.setLength(0);
        return sb;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // java.lang.ThreadLocal
    public final /* synthetic */ Object initialValue() {
        return new StringBuilder();
    }
}
