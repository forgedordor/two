package defpackage;

/* compiled from: PG */
/* loaded from: classes4.dex */
public final class dlek implements dlen {
    public final fdat a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public dlek() {
        this(null, 15);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dlen
    public final int a() {
        return 20;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dlen
    public final boolean b() {
        return false;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    /* JADX DEBUG: Marked for inline */
    /* JADX DEBUG: Method not inlined, still used in: [dlek.<init>():void] */
    public /* synthetic */ dlek(fdat fdatVar, int i) {
        this.a = (i & 2) != 0 ? null : fdatVar;
    }
}
