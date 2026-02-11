package defpackage;

/* compiled from: PG */
/* loaded from: classes7.dex */
public final class azyf implements azvp {
    public static final azyf a = new azyf();

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private azyf() {
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.azvp
    public final long a() {
        String[] strArr = bqmc.a;
        return new bqlw(bqmc.a).b().j(bqmc.c.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.azvp
    public final azwc b() {
        return azvt.j;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.azvp
    public final dqtq c() {
        if (!arjb.a()) {
            String[] strArr = bqmc.a;
            return new dqtq("message_replies", "$primary");
        }
        String[] strArr2 = bqmc.a;
        dqtq dqtqVar = new dqtq("message_replies", "$primary");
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
