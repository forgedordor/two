package defpackage;

import android.content.Context;
import android.os.Looper;
import android.os.NetworkOnMainThreadException;
import android.util.Log;

/* compiled from: PG */
/* loaded from: classes4.dex */
public final class dqnz implements dbzz {
    private final dqnl a;
    private final dqnq b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    protected dqnz(Context context, dqnq dqnqVar) {
        Context context2;
        context.getClass();
        Context applicationContext = context.getApplicationContext();
        dqoa dqoaVar = new dqoa();
        dqnh dqnhVar = new dqnh();
        dqnhVar.a();
        if (applicationContext == null) {
            throw new NullPointerException("Null context");
        }
        dqnhVar.a = applicationContext;
        dqnhVar.c = ejwi.j(dqoaVar);
        dqnhVar.a();
        if (dqnhVar.e == 1 && (context2 = dqnhVar.a) != null) {
            this.a = new dqni(context2, dqnhVar.b, dqnhVar.c, dqnhVar.d);
            this.b = dqnqVar;
            return;
        }
        StringBuilder sb = new StringBuilder();
        if (dqnhVar.a == null) {
            sb.append(" context");
        }
        if (dqnhVar.e == 0) {
            sb.append(" googlerOverridesCheckbox");
        }
        throw new IllegalStateException("Missing required properties:".concat(sb.toString()));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static dbzz b(Context context, dqnj dqnjVar) {
        return new dqnz(context, new dqnq(dqnjVar));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0061 A[Catch: all -> 0x0063, DONT_GENERATE, TryCatch #0 {, blocks: (B:8:0x0023, B:10:0x0027, B:12:0x0036, B:14:0x0042, B:16:0x0055, B:17:0x005c, B:19:0x005e, B:20:0x0061), top: B:44:0x0023 }] */
    @Override // defpackage.dbzz
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(evqs evqsVar) {
        evqsVar.I();
        dqny dqnyVar = dqno.a;
        if (Looper.getMainLooper().equals(Looper.myLooper())) {
            throw new NetworkOnMainThreadException();
        }
        dqnl dqnlVar = this.a;
        dqny dqnyVar2 = dqno.a;
        boolean z = dqnx.a;
        Context context = ((dqni) dqnlVar).a;
        if (!z) {
            synchronized (dqnx.b) {
                if (!dqnx.a) {
                    dqnx.a = true;
                    dzyn.f(context);
                    dzzh.f(context);
                    if (!dqnn.a(context)) {
                        if (fbag.a.get().b()) {
                            dcel dcelVarA = dcer.c(context).a(context.getPackageName());
                            dcelVarA.b();
                            if (!dcelVarA.b) {
                                Log.w("CBVerifier", "Phenotype flags were not sycned because package was not Google Signed.");
                            }
                        }
                        dqnx.a(dqnlVar, dqnyVar2);
                    }
                }
            }
        }
        if (fbag.a.get().a()) {
            if (dqnp.a == null) {
                synchronized (dqnp.class) {
                    if (dqnp.a == null) {
                        dqnp.a = new dqnp();
                    }
                }
            }
            dqnq dqnqVar = this.b;
            dqnp dqnpVar = dqnp.a;
            dqnqVar.a.a();
        }
        fbaj.a.get();
        fbag.a.get().c();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final String toString() {
        return "CollectionBasisLogVerifier{collectionBasisContext=" + this.a + ", basis=" + this.b + "}";
    }
}
