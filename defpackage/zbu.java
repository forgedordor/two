package defpackage;

import android.content.Context;
import j$.util.Optional;
import java.util.Iterator;

/* compiled from: PG */
/* loaded from: classes2.dex */
public final class zbu implements ywx {
    static final /* synthetic */ fdeh[] a;
    public static final /* synthetic */ int i = 0;
    public final Context b;
    public final fcsu c;
    public final fcsu d;
    public final fcsu e;
    public final fcsu f;
    public final fduf g;
    public final fdcz h;
    private final fcsu j;
    private final fctc k;
    private final fctc l;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    static {
        fdbv fdbvVar = new fdbv(zbu.class, "promoSeenForMessage", "getPromoSeenForMessage()Lcom/google/android/apps/messaging/shared/api/messaging/MessageId;", 0);
        int i2 = fdcj.a;
        a = new fdeh[]{fdbvVar};
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public zbu(Context context, fdjx fdjxVar, fcsu fcsuVar, fcsu fcsuVar2, fcsu fcsuVar3, fcsu fcsuVar4, fcsu fcsuVar5) {
        context.getClass();
        fdjxVar.getClass();
        fcsuVar.getClass();
        fcsuVar2.getClass();
        fcsuVar3.getClass();
        fcsuVar5.getClass();
        this.b = context;
        this.c = fcsuVar;
        this.d = fcsuVar2;
        this.e = fcsuVar3;
        this.j = fcsuVar4;
        this.f = fcsuVar5;
        this.k = fctd.a(new fdae() { // from class: zbj
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.fdae
            public final Object invoke() {
                return (String) ((Optional) this.a.c.b()).get();
            }
        });
        this.g = fdvf.a(null);
        this.h = new zbt(this);
        this.l = fctd.a(new fdae() { // from class: zbk
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.fdae
            public final Object invoke() {
                zbu zbuVar = this.a;
                Object objB = zbuVar.d.b();
                objB.getClass();
                return new fdqz(new zbo(null), new fdua(new fdua(new zbr((fdpl) objB), new zaz(((zbe) zbuVar.e.b()).a().e()), new zbl(null)), zbuVar.g, new zbn(zbuVar, null)));
            }
        });
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.ywx
    public final auyl a(ymx ymxVar) {
        Object objC;
        if (!b(ymxVar)) {
            return new auxq(new fdae() { // from class: zbi
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // defpackage.fdae
                public final Object invoke() {
                    int i2 = zbu.i;
                    return fcvo.a;
                }
            });
        }
        fduf fdufVar = this.g;
        do {
            objC = fdufVar.c();
        } while (!fdufVar.g(objC, ymxVar.a().b()));
        return auyp.b(new fdua(((zvz) this.j.b()).a(ymxVar.a(), ckmx.a()), (fdpl) this.l.a(), new zbs(null)), fcvo.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:19:0x004c  */
    @Override // defpackage.ywx
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean b(ymx ymxVar) {
        boolean z;
        boolean z2 = ykm.q(ymxVar.a()) && ymxVar.e();
        angr angrVarI = ymxVar.a().i();
        if (angrVarI != null) {
            ekgb ekgbVarD = angrVarI.d();
            if (ekgbVarD.isEmpty()) {
                z = false;
            } else {
                Iterator<E> it = ekgbVarD.iterator();
                while (it.hasNext()) {
                    if (fdbq.f(((ango) it.next()).a, anhp.a(c()))) {
                        z = true;
                        break;
                    }
                }
                z = false;
            }
        }
        return z2 && !z;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final String c() {
        return (String) this.k.a();
    }
}
