package defpackage;

import java.util.UUID;

/* compiled from: PG */
/* loaded from: classes3.dex */
public final class aitd implements cqad {
    private final aite a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public aitd(aite aiteVar) {
        aiteVar.getClass();
        this.a = aiteVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.cqad
    public final void c() {
        aite aiteVar = this.a;
        ((eksl) aiteVar.a.e()).q("Generating new sequence ID");
        String string = UUID.randomUUID().toString();
        string.getClass();
        aiteVar.b = string;
    }

    @Override // defpackage.cqad
    public final /* synthetic */ void a() {
    }

    @Override // defpackage.cqad
    public final /* synthetic */ void b() {
    }

    @Override // defpackage.cqad
    public final /* synthetic */ void d() {
    }

    @Override // defpackage.cqad
    public final /* synthetic */ void e() {
    }

    @Override // defpackage.cqad
    public final /* synthetic */ void f() {
    }
}
