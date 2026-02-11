package defpackage;

/* compiled from: PG */
/* loaded from: classes7.dex */
public final class azyc implements azvp {
    public static final azyc a = new azyc();

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private azyc() {
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.azvp
    public final long a() {
        bpxe bpxeVarB = bpxj.b();
        bpxeVarB.A("queryTableMaxId");
        return bpxeVarB.b().j(bpxj.c.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.azvp
    public final azwc b() {
        return azvt.m;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.azvp
    public final dqtq c() {
        if (!arjb.a()) {
            String[] strArr = bpxj.a;
            return new dqtq("link_preview", "$primary");
        }
        String[] strArr2 = bpxj.a;
        dqtq dqtqVar = new dqtq("link_preview", "$primary");
        dqtqVar.d = 4;
        return dqtqVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.azvp
    public final /* synthetic */ String d() {
        return azvo.a(this);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.azvp
    public final /* synthetic */ int e() {
        return azvo.b(this);
    }
}
