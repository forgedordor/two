package defpackage;

/* compiled from: PG */
/* loaded from: classes7.dex */
public final class azye implements azvp {
    public static final azye a = new azye();

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private azye() {
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.azvp
    public final long a() {
        bqkg bqkgVarA = bqkl.a();
        bqkgVarA.A("queryTableMaxId");
        return bqkgVarA.b().j(bqkl.c.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.azvp
    public final azwc b() {
        return azvt.i;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.azvp
    public final dqtq c() {
        if (!arjb.a()) {
            String[] strArr = bqkl.a;
            return new dqtq("message_reactions", "$primary");
        }
        String[] strArr2 = bqkl.a;
        dqtq dqtqVar = new dqtq("message_reactions", "$primary");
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
